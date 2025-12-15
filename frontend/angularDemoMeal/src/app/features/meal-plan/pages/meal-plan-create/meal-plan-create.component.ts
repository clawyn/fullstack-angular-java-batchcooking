import {Component, inject} from '@angular/core';
import {Button} from 'primeng/button';
import {Select} from 'primeng/select';
import {FormBuilder, FormGroup, ReactiveFormsModule, Validators} from '@angular/forms';
import {FormErrorComponent} from '../../../../shared/form-error/form-error.component';
import {FloatLabel} from 'primeng/floatlabel';
import {DatePicker} from 'primeng/datepicker';
import {MealPlanService} from '../../services/mealPlan.service';
import {Router} from '@angular/router';
import {MealPlanDtoModel} from '../../models/mealPlan-dto.model';
import {RecipeService} from '../../../recipe/services/recipe.service';
import {RecipeResponse} from '../../../recipe/models/recipe-response';
import {RecipeDetailsDtoModel} from '../../../recipe/models/recipe-details-dto.model';
import {InputText} from 'primeng/inputtext';

@Component({
  selector: 'app-meal-plan-create',
  imports: [
    ReactiveFormsModule,
    FormErrorComponent,
    Button,
    Select,
    FloatLabel,
    DatePicker,
    InputText,
  ],
  templateUrl: './meal-plan-create.component.html',
  styleUrls: ['./meal-plan-create.component.scss']
})
export class MealPlanCreateComponent {
  mealPlanForm: FormGroup;
  recipes: RecipeDetailsDtoModel[] = [] as RecipeDetailsDtoModel[];

  private readonly _router: Router = inject(Router);
  private readonly _mealPlanService: MealPlanService = inject(MealPlanService);
  private readonly _recipeService = new RecipeService();

  currentPage: number = 1;
  totalPages: number = 1;
  pageSize: number = 25;

  typeOfMeal = [
    { label: 'breakfast', value: 'BREAKFAST' },
    { label: 'Lunch', value: 'LUNCH' },
    { label: 'Dinner', value: 'DINNER' },
    { label: 'break', value: 'BREAK' },
  ];

  constructor(
    private fb: FormBuilder,
  ) {
    this.mealPlanForm = this.fb.group({
      title: [null, [Validators.required, Validators.minLength(3), Validators.maxLength(50)]],
      date: [null, Validators.required],
      typeOfMeal: [null, Validators.required],
      recipeId: [null, Validators.required],
      isOpen: [true]
    });
    this.loadRecipes();
  }

  submit() {
    this.mealPlanForm.markAllAsTouched();

    if (this.mealPlanForm.invalid) {
      console.log(this.mealPlanForm.value);
      return;
    }

    const formValue = this.mealPlanForm.value;

    const payload = {
      ...formValue,
      date: this.formatDateForBackend(formValue.date)
    };

    this._mealPlanService.create(payload).subscribe({
      next: () => {
        console.log('Meal plan successfully created');
        this._router.navigate(['/home']);
      },
      error: (err) => {
        console.error('Error creating meal plan:', err);
      }
    });
  }

  loadRecipes(): void {
    this._recipeService.getPaginatedRecipes(this.currentPage, this.pageSize).subscribe({
      next: (response) => {
        this.recipes = response.results;
        this.totalPages = response.totalPages;
      },
      error: (err) => console.log(err),
    });
  }


  private formatDateForBackend(date: Date): string {
    const pad = (num: number, size = 2) => num.toString().padStart(size, '0');
    return `${date.getUTCFullYear()}-${pad(date.getUTCMonth() + 1)}-${pad(date.getUTCDate())}T${pad(date.getUTCHours())}:${pad(date.getUTCMinutes())}:${pad(date.getUTCSeconds())}.${pad(date.getUTCMilliseconds(), 3)}Z`;
  }
}
