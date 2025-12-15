import {IngredientDtoModel} from './ingredient-dto.model';

export interface IngredientResponse {
  results: IngredientDtoModel[];
  totalPages: number;
  currentPage: number;
}
