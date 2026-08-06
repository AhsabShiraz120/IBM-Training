import { Component } from '@angular/core';
import { NgFor, NgIf, CurrencyPipe } from '@angular/common';

@Component({
  selector: 'app-transaction',
  imports: [NgFor, NgIf, CurrencyPipe],
  templateUrl: './transaction.html',
  styleUrl: './transaction.css',
})
export class Transaction { 
  transactions = [
   { date: '2026-07-30', amount: 2000 },
   { date: '2026-07-31', amount: -500 },
 ];
}


