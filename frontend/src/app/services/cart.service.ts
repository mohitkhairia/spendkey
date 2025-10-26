import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../environments/environment';

export interface CartItem {
  productName: string;
  quantity: number;
  unitPrice: number;
  totalPrice: number;
}

@Injectable({ providedIn: 'root' })
export class CartService {
  private baseUrl = `${environment.baseUrl}/cart`; 

  constructor(private http: HttpClient) {}

  addToCart(productId: number, quantity: number): Observable<any> {
    return this.http.post(`${this.baseUrl}/add`, { productId, quantity, userId: 1 });
  }

  getCart(): Observable<CartItem[]> {
    return this.http.get<CartItem[]>(this.baseUrl);
  }
}
