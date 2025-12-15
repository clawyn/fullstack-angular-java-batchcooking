import {Component, inject} from '@angular/core';
import {AbstractControl, FormArray, FormBuilder, FormGroup, ReactiveFormsModule, Validators} from '@angular/forms';
import {ActivatedRoute, Router} from '@angular/router';
import {FloatLabel} from 'primeng/floatlabel';
import {InputText} from 'primeng/inputtext';
import {Button} from 'primeng/button';
import {InputNumber} from 'primeng/inputnumber';
import {RecipeService} from '../../services/recipe.service';
import {IngredientDtoModel} from '../../models/ingredient-dto.model';
import {RecipeDetailsDtoModel} from '../../models/recipe-details-dto.model';
import {FormErrorComponent} from '../../../../shared/form-error/form-error.component';
import {CommonModule, NgForOf, NgIf} from '@angular/common';


@Component({
  selector: 'app-recipe-create',
  imports: [
    FloatLabel,
    ReactiveFormsModule,
    InputText,
    Button,
    InputNumber,
    FormErrorComponent,
    NgForOf,
    NgIf
  ],
  templateUrl: './recipe-create.component.html',
  styleUrl: './recipe-create.component.scss'
})
export class RecipeCreateComponent {
  recipeForm: FormGroup;
  errorMessages: string[] = [];

  private readonly _fb: FormBuilder = inject(FormBuilder);
  private readonly _router: Router = inject(Router);
  private readonly _recipeService: RecipeService = inject(RecipeService);


  constructor() {
    this.recipeForm = this._fb.group({
      name: [null, [Validators.required, Validators.minLength(3), Validators.maxLength(50)]],
      description: [null, [Validators.maxLength(255)]],
      nbrPeople: [null, [Validators.required, Validators.min(1)]],
      isOpen: [false],
      ingredients: this._fb.array([this.createIngredientGroup()])
    });
    this.recipeForm.get('ingredients')?.valueChanges.subscribe(() => {
      this.checkDuplicateIngredients();
    });
  }

  private createIngredientGroup(): FormGroup {
    return this._fb.group({
      id: crypto.randomUUID(),
      name: [null, Validators.required],
      quantity: [null, [Validators.required, Validators.min(1)]],
      unit: [null],
      isOpen: [false],
    });
  }

  get ingredients(): FormArray {
    return this.recipeForm.get('ingredients') as FormArray;
  }

  addIngredient(): void {
    const lastIngredient = this.ingredients.at(this.ingredients.length - 1);
    if (lastIngredient?.valid) {
      this.ingredients.push(this.createIngredientGroup());
      this.checkDuplicateIngredients();
    } else {
      console.warn('Last ingredient is not valid');
    }
  }

  trackByIngredientId(index: number, item: AbstractControl): string {
    return item.get('id')?.value;
  }

  removeIngredient(ingredientId: number): void {
    if (this.ingredients.length > 1) {
      this.ingredients.removeAt(ingredientId);
    } else {
      console.warn('At least one ingredient is required');
    }
  }

  checkDuplicateIngredients(): void {
    const ingredients = this.recipeForm.get('ingredients') as FormArray;

    const names = ingredients.controls.map(control => control.get('name')?.value?.toLowerCase().trim());
    const duplicates = names.filter((name, index) => name && names.indexOf(name) !== index);

    if (duplicates.length > 0) {
      this.recipeForm.setErrors({ duplicateIngredients: true });
    } else {
      this.recipeForm.setErrors(null);
    }
  }

  submit(): void {
    this.recipeForm.markAllAsTouched();

    if (this.recipeForm.invalid) {
      console.log('Invalid form:', this.recipeForm.value);
      return;
    }

    const recipeData = {
      ...this.recipeForm.value,
      ingredients: this.recipeForm.value.ingredients.map((ingredient: IngredientDtoModel) => ({
        name: ingredient.name,
        quantity: ingredient.quantity,
        unit: ingredient.unit,
        isOpen: ingredient.isOpen
      }))
    };

    this._recipeService.create(recipeData).subscribe({
      next: (createdRecipe: RecipeDetailsDtoModel) => {
        console.log('Recipe successfully created:', createdRecipe);
        this._router.navigate(['/recipe']);
      },
      error: err => {
        console.error('Error creating recipe:', err);

        if (err.error && err.error.duplicateNames) {
          const duplicateNames = err.error.duplicateNames;
          this.errorMessages.push(`Les ingrédients suivants sont en doublon : ${duplicateNames.join(', ')}`);
        }
      }
    });
  }
}
