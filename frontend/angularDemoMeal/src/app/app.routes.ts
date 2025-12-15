import {Routes} from '@angular/router';
import {isAdminGuard} from './shared/guards/is-admin.guard';
import {userResolver} from './features/user/resolvers/user.resolver';
import {isConnectedGuard} from './shared/guards/is-connected.guard';

export const routes: Routes = [
  {
    path: '',
    redirectTo: 'home',
    pathMatch: 'full',
  },
  {
    path: 'all-users',
    loadComponent: () =>
      import('./features/user/pages/user-index/user-index.component').then(m => m.UserIndexComponent),
    //canActivate: [isAdminGuard],
    resolve: {users: userResolver}
  },
  {
    path: 'all-users',
    loadComponent: () =>
      import('./features/user/pages/user-index/user-index.component').then(m => m.UserIndexComponent),
  },
  {
    path: 'home',
    loadComponent: () => import('./features/calendar/components/calendar.component').then(m => m.CalendarComponent),
  },
  {
    path: 'login',
    loadComponent: () => import('./features/auth/components/login/login.component').then(m => m.LoginComponent),
  },
  {
    path: 'register',
    loadComponent: () => import('./features/auth/components/register/register.component').then(m => m.RegisterComponent),
  },
  {
    path: 'recipe',
    loadComponent: () => import('./features/recipe/pages/recipe-index/recipe-index.component').then(m => m.RecipeIndexComponent),
  },
  {
    path: 'recipe/create',
    loadComponent: () => import('./features/recipe/pages/recipe-create/recipe-create.component').then(m => m.RecipeCreateComponent),
    //canActivate: [isConnectedGuard]
  },
  {
    path: 'recipe/update/:id',
    loadComponent: () => import('./features/recipe/components/recipe-update/recipe-update.component').then(m => m.RecipeUpdateComponent),
    //canActivate: [isConnectedGuard]
  },
  {
    path: 'recipe/:id',
    loadComponent: () => import('./features/recipe/components/recipe-card/recipe-card.component').then(m => m.RecipeCardComponent),
  },
  {
    path: 'mealPlan/create',
    loadComponent: () => import('./features/meal-plan/pages/meal-plan-create/meal-plan-create.component').then(m => m.MealPlanCreateComponent),
    //canActivate: [isConnectedGuard]
  },

];
