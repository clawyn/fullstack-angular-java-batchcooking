import {HttpClient} from '@angular/common/http';
import {inject, Injectable} from '@angular/core';
import {environment} from '../../../../environments/environment';
import {MealPlanResponse} from '../models/mealPlan-response';
import {MealPlanDtoModel} from '../models/mealPlan-dto.model';
import {RecipeResponse} from '../../recipe/models/recipe-response';
import {RecipeDetailsDtoModel} from '../../recipe/models/recipe-details-dto.model';

@Injectable({
  providedIn: 'root',
})
export class MealPlanService {

  private readonly _http: HttpClient = inject(HttpClient);


  constructor() {
  }


  create(payload: any) {
    return this._http.post(`${environment.apiUrl}/mealPlan`, payload);
  }

  getAll() {
    return this._http.get<MealPlanDtoModel[]>(`${environment.apiUrl}/mealPlan`);
  }

  delete(id: number) {
    return this._http.delete<void>(environment.apiUrl + `/mealPlan/${id}`);
  }
}
