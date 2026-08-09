import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { NotificationService } from '../../notification.service';
import { AuthService } from '../../auth.service';

@Component({
  selector: 'app-functransfer',
  standalone: true,
  imports: [FormsModule, CommonModule],
  templateUrl: './fundtransfer.html',
  styleUrls: ['./fundtransfer.css'],
})
export class Fundtransfer {
  fromAccount = '';
  toAccount = '';
  amount = 0;
  transfers: Array<{ date: string; description: string; amount: number }> = [];
  message = '';

  constructor(
    private notificationService: NotificationService,
    private authService: AuthService
  ) {
    const currentUser = this.authService.getCurrentUser();
    this.fromAccount = currentUser?.username ?? '';
    this.transfers = currentUser?.transactions ?? [];
  }

  submitTransfer() {
    if (!this.toAccount || this.amount <= 0) {
      this.message = 'Invalid transfer details.';
      this.notificationService.notifyUser(this.message);
      return;
    }

    const success = this.authService.transferFunds(this.toAccount, this.amount);
    if (!success) {
      this.message = 'Transfer failed. Check the recipient and balance.';
      this.notificationService.notifyUser(this.message);
      return;
    }

    const currentUser = this.authService.getCurrentUser();
    this.transfers = currentUser?.transactions ?? [];
    this.message = 'Transfer completed!';
    this.notificationService.notifyUser(this.message);
    this.toAccount = '';
    this.amount = 0;
  }
}