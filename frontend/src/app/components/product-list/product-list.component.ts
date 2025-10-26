import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { ProductService, Product } from '../../services/product.service';
import { CartService } from '../../services/cart.service';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-product-list',
    standalone: true,
  imports: [CommonModule],
  templateUrl: './product-list.component.html'
})
export class ProductListComponent implements OnInit {
  products: Product[] = [];

  constructor(
    private route: ActivatedRoute,
    private productService: ProductService,
    private cartService: CartService
  ) {}

  ngOnInit(): void {
    this.route.params.subscribe(params => {
      const id = +params['id'];
      console.log('Category ID:', id); 
      this.productService.getProductsByCategory(id).subscribe({
        next: data => {
          console.log('Products from backend:', data);
          this.products = data.filter(p => p.availabilityQty > 0);
        },
        error: err => console.error('Error fetching products', err)
      });
    });
  }


  addToCart(productId: number): void {
    this.cartService.addToCart(productId, 1).subscribe();
  }
}
