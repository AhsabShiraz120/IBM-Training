import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { AuthService } from '../auth.service';

@Component({
  selector: 'app-create-account',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './create-account.html',
  styleUrl: './create-account.css',
})
export class CreateAccount {
  accountHolder = '';
  username = '';
  password = '';
  message = '';

  constructor(private authService: AuthService) {}

  createAccount(): void {
    if (!this.accountHolder || !this.username || !this.password) {
      this.message = 'Please fill all fields.';
      return;
    }

    const saved = this.authService.saveUser({
      accountHolder: this.accountHolder,
      username: this.username,
      password: this.password,
      balance: 1000,
      accountNumber: `100${Math.floor(1000 + Math.random() * 9000)}`,
      transactions: [
        {
          id: Date.now(),
          date: new Date().toISOString().slice(0, 10),
          description: 'Opening balance',
          amount: 1000,
        },
      ],
    });

    if (saved) {
      this.message = `Account created for ${this.accountHolder}. You can now log in.`;
      this.accountHolder = '';
      this.username = '';
      this.password = '';
    } else {
      this.message = 'Username already exists. Please choose another one.';
    }
  }
}
