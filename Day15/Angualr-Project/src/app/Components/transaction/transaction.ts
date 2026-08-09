import { Component, OnInit } from '@angular/core';
import { NgFor, NgIf, CurrencyPipe } from '@angular/common';
import { AuthService } from '../../auth.service';

@Component({
  selector: 'app-transaction',
  standalone: true,
  imports: [NgFor, NgIf, CurrencyPipe],
  templateUrl: './transaction.html',
  styleUrl: './transaction.css',
})
export class Transaction implements OnInit {
  transactions: Array<{ date: string; description: string; amount: number }> = [];

  constructor(private authService: AuthService) {}

  ngOnInit(): void {
    const currentUser = this.authService.getCurrentUser();
    this.transactions = currentUser?.transactions ?? [];
  }
}


