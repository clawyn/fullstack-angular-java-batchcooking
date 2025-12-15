import {Component, computed, inject, Input, Signal, WritableSignal} from '@angular/core';

import {Button} from 'primeng/button';
import {RouterLink} from '@angular/router';
import {TableModule} from 'primeng/table';

import {Paginator, PaginatorState} from 'primeng/paginator';
import {AuthService} from '../../../auth/services/auth.service';
import {RecipeDetailsDtoModel} from '../../models/recipe-details-dto.model';
import {UserTokenDto} from '../../../auth/models/user-token-dto';
import {RecipeService} from '../../services/recipe.service';
import {RecipeCardComponent} from '../../components/recipe-card/recipe-card.component';

@Component({
  selector: 'app-recipe-index',
  imports: [
    Button,
    RouterLink,
    TableModule,
    RecipeCardComponent,
    Paginator,
  ],
  templateUrl: './recipe-index.component.html',
  styleUrl: './recipe-index.component.scss'
})
export class RecipeIndexComponent {

  private readonly _recipeService: RecipeService = inject(RecipeService);
  private readonly _authService: AuthService = inject(AuthService);

  @Input()
  recipes: RecipeDetailsDtoModel[] = [] as RecipeDetailsDtoModel[];

  currentPage: number = 1;
  totalPages: number = 1;
  pageSize: number = 6;

  currentUser: WritableSignal<UserTokenDto | undefined>;
  isConnected: Signal<boolean>;

  constructor() {
    this.currentUser = this._authService.currentUser
    this.isConnected = computed(() => {
      return !!this.currentUser();
    });


    this.loadRecipes();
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

  onPageChange(recipe: PaginatorState): void {
    if (recipe && recipe.first !== undefined && recipe.rows !== undefined) {
      this.currentPage = Math.floor(recipe.first / recipe.rows) + 1;
      this.loadRecipes();
    }
  }
}
