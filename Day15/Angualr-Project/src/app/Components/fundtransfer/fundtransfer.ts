import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { NotificationService } from '../../notification.service';
@Component({
  selector: 'app-functransfer',
  standalone: true,
  imports: [FormsModule,CommonModule],
  templateUrl: './fundtransfer.html',
  styleUrls: ['./fundtransfer.css'],
})

export class Fundtransfer {
  constructor(private notificationService: NotificationService) {}


  fromAccount = 'Checking';
  toAccount = '';
  amount = 0;
  transfers = [
    { date: '2026-08-05', to: 'Savings', amount: 120.0 },
  ];
  message = '';

  submitTransfer() {
    if (!this.toAccount || this.amount <= 0) {
      this.message = 'Invalid transfer details.';
      this.notificationService.notifyUser(this.message);
      return;
    }

    this.transfers.unshift({
      date: new Date().toISOString().slice(0, 10),
      to: this.toAccount,
      amount: this.amount,
    });

    this.message = 'Transfer completed!';
    this.notificationService.notifyUser(this.message);
    this.toAccount = '';
    this.amount = 0;
  }
}