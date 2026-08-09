import { Component, OnInit } from '@angular/core';
import { CommonModule, CurrencyPipe } from '@angular/common';
import { MaskAccountPipe } from '../../mask.account.pipe';
import { AuthService } from '../../auth.service';

@Component({
  selector: 'app-dashboard',
  standalone: true,
  imports: [CommonModule, CurrencyPipe, MaskAccountPipe],
  templateUrl: './dashboard.html',
  styleUrl: './dashboard.css',
})
export class Dashboard implements OnInit {
  balance = 0;
  currency = 'INR';
  accountNumber = '';
  accountHolder = '';
  transactions: Array<{ date: string; description: string; amount: number }> = [];

  constructor(private authService: AuthService) {}

  ngOnInit(): void {
    const currentUser = this.authService.getCurrentUser();
    if (currentUser) {
      this.balance = currentUser.balance;
      this.accountNumber = currentUser.accountNumber;
      this.accountHolder = currentUser.accountHolder;
      this.transactions = currentUser.transactions;
    }
  }
}
