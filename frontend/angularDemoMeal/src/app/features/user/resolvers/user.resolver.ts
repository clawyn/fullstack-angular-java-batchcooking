import {ResolveFn} from '@angular/router';
import {UserService} from '../services/user.service';
import {inject} from '@angular/core';

export const userResolver: ResolveFn<any> = (route, state) => {
  const userService: UserService = inject(UserService);
  return userService.getAll(1, 20);
}
