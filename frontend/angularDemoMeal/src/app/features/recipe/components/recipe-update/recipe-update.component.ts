import {Component, inject, Input, OnInit} from '@angular/core';
import {RecipeDetailsDtoModel} from '../../models/recipe-details-dto.model';
import {
  AbstractControl,
  FormArray,
  FormBuilder,
  FormGroup,
  FormsModule,
  ReactiveFormsModule,
  Validators
} from '@angular/forms';
import {ActivatedRoute, Router} from '@angular/router';
import {InputNumber} from 'primeng/inputnumber';
import {Button, ButtonDirective} from 'primeng/button';
import {InputText} from 'primeng/inputtext';
import {FloatLabel} from 'primeng/floatlabel';
import {FieldsetModule} from 'primeng/fieldset';
import {DropdownModule} from 'primeng/dropdown';
import {FormErrorComponent} from '../../../../shared/form-error/form-error.component';
import {RecipeService} from '../../services/recipe.service';
import {NgForOf, NgIf} from '@angular/common';
import {IngredientService} from '../../services/ingredient.service';


@Component({
  selector: 'app-recipe-update',
  imports: [
    Button,
    ReactiveFormsModule,
    InputText,
    FloatLabel,
    InputNumber,
    FieldsetModule,
    DropdownModule,
    FormsModule,
    NgForOf,
    Button,
    FormErrorComponent,
    NgIf,
  ],
  templateUrl: './recipe-update.component.html',
  styleUrl: './recipe-update.component.scss'
})
export class RecipeUpdateComponent {
  recipeId!: number;
  recipeForm: FormGroup;


  @Input({required: true})
  recipe!: RecipeDetailsDtoModel;

  currentPage: number = 1;
  totalPages: number = 1;
  pageSize: number = 10;

  constructor(
    private readonly _fb: FormBuilder = inject(FormBuilder),
    private readonly _ar: ActivatedRoute,
    private readonly _recipeService: RecipeService = inject(RecipeService),
    private readonly _router: Router = inject(Router),
    private readonly _route: ActivatedRoute,
    private readonly _ingredientService: IngredientService = inject(IngredientService)
  ) {
    this.recipeForm = this._fb.group({
      recipeId: [null, Validators.required],
      name: [null, [Validators.minLength(3), Validators.maxLength(50)]],
      description: [null, [Validators.maxLength(255)]],
      nbrPeople: [null, [Validators.required, Validators.min(1)]],
      isOpen: [false],

      ingredients: this._fb.array([
        this._fb.group({
          name: [null, Validators.required],
          quantity: [null, [Validators.required, Validators.min(1)]],
          unit: [null],
          isOpen: [false],
        })
      ]),
    });
    this.recipeForm.setValidators(this.duplicateIngredientsValidator());
  }

  trackByIngredientId(index: number, item: AbstractControl): string {
    return item.get('id')?.value;
  }

  ngOnInit(): void {
    this._route.paramMap.subscribe(params => {
      const id = params.get('id');
      if (id) {
        this.recipeId = +id;
        console.log('Recipe ID:', this.recipeId);

        this._recipeService.getRecipeById(this.recipeId).subscribe({
          next: (recipeData: RecipeDetailsDtoModel) => {

            this.recipeForm.patchValue(recipeData);

            console.log('Ingredients:', recipeData.ingredients);

            this.ingredients.clear();

            recipeData.ingredients.forEach(ingredient => {
              this.ingredients.push(this._fb.group({
                id: ingredient.id ?? crypto.randomUUID(),
                name: [ingredient.name, Validators.required],
                quantity: [ingredient.quantity, [Validators.required, Validators.min(1)]],
                unit: [ingredient.unit ?? null],
                isOpen: [ingredient.isOpen]
              }));
            });

            this.recipeForm.get('recipeId')?.setValue(this.recipeId);
          },
          error: (err) => {
            console.error('Error fetching recipe data:', err);
          }
        });
        this.loadIngredients(this.currentPage)
      } else {
        console.error('Recipe ID is missing!');
      }
    });
  }

  loadIngredients(page: number): void {
    console.log("Loading ingredients...");
    this._ingredientService.getPaginatedIngredients(page, this.pageSize).subscribe({
      next: () => {
      },
      error: (err) => {
        console.error('Error loading ingredients', err);
      }
    });
  }

  get ingredients(): FormArray {
    return this.recipeForm.get('ingredients') as FormArray;
  }

  updateRecipe(): void {
    if (this.recipeForm.invalid) {
      console.log('Invalid form', this.recipeForm.value);
      return;
    }

    const recipeId = this.recipeForm.value.recipeId;


    const ingredients = this.recipeForm.value.ingredients.map((ingredient: any) => ({
      name: ingredient.name,
      quantity: ingredient.quantity,
      unit: ingredient.unit ?? 'unit',
      isOpen: ingredient.isOpen
    }));

    const recipeData = {
      ...this.recipeForm.value,
      ingredients: ingredients
    };

    console.log('Data sent to the backend:', recipeData);

    this._recipeService.update(recipeId, recipeData).subscribe({
      next: (updatedRecipe) => {
        console.log('sucecessfully:', updatedRecipe);
        this._router.navigate(['/recipe']);
      },
      error: (err) => {
        console.error('Error updating recipe:', err);
      }
    });
  }

  addIngredient() {
    const currentIngredient = this.ingredients.at(this.ingredients.length - 1);

    if (currentIngredient.valid) {
      this.ingredients.push(
        this._fb.group({
          id: crypto.randomUUID(),
          name: [null, Validators.required],
          quantity: [null, [Validators.required, Validators.min(1)]],
          unit:[null],
          isOpen: [false],
        })
      );
    } else {
      console.log('Ingredient not compiled');
    }
  }

  removeIngredient(ingredientId: number): void {
    if (this.ingredients.length > 1) {
      this.ingredients.removeAt(ingredientId);
    } else {
      console.warn('At least one ingredient is required');
    }
  }

  private duplicateIngredientsValidator(): () => { [key: string]: any } | null {
    return () => {
      const ingredientNames = this.ingredients.controls.map(ctrl => ctrl.get('name')?.value?.trim().toLowerCase());
      const nameSet = new Set(ingredientNames);
      if (nameSet.size !== ingredientNames.length) {
        return { duplicateIngredients: true };
      }
      return null;
    };
  }

}

