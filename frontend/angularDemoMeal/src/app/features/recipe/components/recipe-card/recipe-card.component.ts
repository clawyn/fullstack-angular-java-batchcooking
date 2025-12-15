import {Component, inject, Input, EventEmitter, Output} from '@angular/core';
import {ButtonDirective} from 'primeng/button';
import {Card} from 'primeng/card';
import {ActivatedRoute, Router} from '@angular/router';
import {RecipeDetailsDtoModel} from '../../models/recipe-details-dto.model';
import {RecipeService} from '../../services/recipe.service';
import {RecipeResponse} from '../../models/recipe-response';
import {NgForOf} from '@angular/common';


@Component({
  selector: 'app-recipe-card',
  imports: [
    Card,
    ButtonDirective,
  ],
  templateUrl: './recipe-card.component.html',
  styleUrl: './recipe-card.component.scss'
})
export class RecipeCardComponent {
  @Input({required: true})
  recipe!: RecipeDetailsDtoModel;
  recipes!: RecipeResponse;

  constructor(
    private readonly _recipeService: RecipeService = inject(RecipeService),
    private readonly _router: Router = inject(Router),
    private readonly _route: ActivatedRoute = inject(ActivatedRoute),
  ) {
  }

  @Output() recipeDeleted = new EventEmitter<void>();


  deleteRecipe(recipeId: number): void {
    if (confirm('Are you sure you want to delete this recipe ?')) {
      this._recipeService.delete(recipeId).subscribe({
        next: () => {
          console.log('Recipe deleted successfully');

          this.recipeDeleted.emit();
        },
        error: (err) => {
          console.error('Error deleting recipe', err);
        }
      });
    }
  }

  update(recipeId: number): void {
    console.log('Updating recipe with ID:', recipeId);
    this._router.navigate([`/recipe/update/${recipeId}`]);
  }

  open(recipeId: number): void {
    console.log('Accepted recipe with ID:', recipeId);

    this._recipeService.openRecipe(recipeId).subscribe({
      next: (updatedRecipe) => {
        console.log('Recipe successfully open :', updatedRecipe);

        this.recipe.isOpen = updatedRecipe.isOpen;

        alert('The recipe has been accepted.');
      },
      error: (err) => {
        console.error('Error accepting recipe', err);
      }
    });
  }

  notOpen(recipeId: number): void {
    console.log('is no open recipe with ID:', recipeId);

    this._recipeService.notOpenRecipe(recipeId).subscribe({
      next: (updatedRecipe) => {
        console.log('Recipe successfully not open:', updatedRecipe);

        this.recipe.isOpen = updatedRecipe.isOpen;

        alert('The recipe has been not open.');
      },
      error: (err) => {
        console.error('Error refusing the recipe', err);
      }
    });
  }

  ngOnInit() {
    if (!this.recipe) {
      const id = Number(this._route.snapshot.paramMap.get('id'));
      if (id) {
        this._recipeService.getRecipeById(id).subscribe({
          next: (data) => (this.recipe = data),
          error: (err) => console.error('Erreur lors du chargement de la recette', err),
        });
      }
    }
  }
}
