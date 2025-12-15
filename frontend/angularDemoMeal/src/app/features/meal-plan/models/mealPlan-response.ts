import {MealPlanDtoModel} from './mealPlan-dto.model';

export interface MealPlanResponse {
  results: MealPlanDtoModel[];
  totalPages: number;
  currentPage: number;
}
