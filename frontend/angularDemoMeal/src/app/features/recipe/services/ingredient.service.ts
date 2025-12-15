import {inject, Injectable} from '@angular/core';
import {HttpClient} from '@angular/common/http';
import {environment} from '../../../../environments/environment';
import {IngredientDtoModel} from '../models/ingredient-dto.model';
import {IngredientResponse} from '../models/ingredient-response';
import {map, Observable} from 'rxjs';
import {CustomPage} from '../../../models/custom-page.model';


@Injectable({
  providedIn: 'root',
})
export class IngredientService {

  private readonly _http: HttpClient = inject(HttpClient);


  constructor() {
  }

  create(ingredient: IngredientDtoModel) {
    return this._http.post<void>(`${environment.apiUrl}/ingredients`, ingredient);
  }

  delete(id: number) {
    return this._http.delete<void>(environment.apiUrl + `/ingredients/${id}`);
  }

  update(id: number, ingredientForm: IngredientDtoModel) {
    return this._http.put<void>(`${environment.apiUrl}/ingredients/${id}`, ingredientForm);
  }

  getPaginatedIngredientToOpen() {
    return this._http.get<IngredientResponse>(`${environment.apiUrl}/ingredients?EQ_isOpen=null`);
  }
  getPaginatedIngredientIsOpen() {
    return this._http.get<IngredientResponse>(`${environment.apiUrl}/ingredients?EQ_isOpen=true`);
  }

  getRecipeById(id: number) {
    return this._http.get<IngredientDtoModel>(`${environment.apiUrl}/ingredients/${id}`);
  }

  openIngredient(id: number) {
    return this._http.put<IngredientDtoModel>(`${environment.apiUrl}/ingredients/${id}/open`, {});
  }

  notOpenIngredient(id: number) {
    return this._http.put<IngredientDtoModel>(`${environment.apiUrl}/ingredients/${id}/notOpen`, {});
  }

  getPaginatedIngredients(page: number, size: number) {
      return this._http.get<IngredientResponse>(`${environment.apiUrl}/ingredients?page=${page}&size=${size}`);
    }
}
