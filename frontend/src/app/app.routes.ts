import { Routes } from '@angular/router';

export const routes: Routes = [
  { path: '', title: 'Bookshelf | Inicio', loadComponent: () => import('./pages/home/home').then((module) => module.Home) },
  { path: 'biblioteca', title: 'Bookshelf | Mi biblioteca', loadComponent: () => import('./pages/library/library').then((module) => module.Library) },
  { path: 'explorar', title: 'Bookshelf | Explorar', loadComponent: () => import('./pages/explore/explore').then((module) => module.Explore) },
  { path: '**', redirectTo: '' },
];
