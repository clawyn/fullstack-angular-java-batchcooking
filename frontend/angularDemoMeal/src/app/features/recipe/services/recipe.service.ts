import {inject, Injectable} from '@angular/core';
import {HttpClient} from '@angular/common/http';
import {RecipeDetailsDtoModel} from '../models/recipe-details-dto.model';
import {environment} from '../../../../environments/environment';
import {RecipeResponse} from '../models/recipe-response';
import {Observable} from 'rxjs';


@Injectable({
  providedIn: 'root',
})
export class RecipeService {

  private readonly _http: HttpClient = inject(HttpClient);


  constructor() {
  }


  create(recipe: RecipeDetailsDtoModel) {
    return this._http.post<RecipeDetailsDtoModel>(`${environment.apiUrl}/recipes`, recipe);
  }

  delete(id: number) {
    return this._http.delete<void>(environment.apiUrl + `/recipes/${id}`);
  }

  update(id: number, recipeForm: RecipeDetailsDtoModel) {
    return this._http.put<void>(`${environment.apiUrl}/recipes/${id}`, recipeForm);
  }

  getPaginatedRecipes(page: number, size: number) {
    return this._http.get<RecipeResponse>(`${environment.apiUrl}/recipes?page=${page}&size=${size}`);
  }

  getRecipeById(id: number) {
    return this._http.get<RecipeDetailsDtoModel>(`${environment.apiUrl}/recipes/${id}`);
  }

  openRecipe(id: number) {
    return this._http.put<RecipeDetailsDtoModel>(`${environment.apiUrl}/recipes/${id}/open`, {});
  }

  notOpenRecipe(id: number) {
    return this._http.put<RecipeDetailsDtoModel>(`${environment.apiUrl}/recipes/${id}/notOpen`, {});
  }
}
