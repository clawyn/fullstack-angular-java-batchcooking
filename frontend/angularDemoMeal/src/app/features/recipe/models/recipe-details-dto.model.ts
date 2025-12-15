import {IngredientDtoModel} from './ingredient-dto.model';

export interface RecipeDetailsDtoModel {
  id:number;
  name: string;
  description: string;
  nbrPeople: number;
  isOpen: boolean;
  ingredients: IngredientDtoModel[];

}
