import { Routes } from '@angular/router';
import { CategoryTreeComponent } from './components/category-tree/category-tree.component';
import { ProductListComponent } from './components/product-list/product-list.component';
import { CartComponent } from './components/cart/cart.component';

export const routes: Routes = [
  { path: '', component: CategoryTreeComponent },
  { path: 'products/:id', component: ProductListComponent },
  { path: 'cart', component: CartComponent }
];
