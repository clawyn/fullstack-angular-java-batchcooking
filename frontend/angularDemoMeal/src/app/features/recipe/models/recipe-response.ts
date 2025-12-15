import {RecipeDetailsDtoModel} from './recipe-details-dto.model';

export interface RecipeResponse {
  results: RecipeDetailsDtoModel[];
  totalPages: number;
  currentPage: number;
}
