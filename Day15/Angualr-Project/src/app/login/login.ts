import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { Router } from '@angular/router';
import { AuthService } from '../auth.service';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './login.html',
  styleUrl: './login.css',
})
export class Login {
  username = '';
  password = '';
  message = '';

  constructor(
    private router: Router,
    private authService: AuthService
  ) {}

  login(): void {
    if (!this.username || !this.password) {
      this.message = 'Please enter username and password.';
      return;
    }

    const isValid = this.authService.validateUser(this.username, this.password);

    if (isValid) {
      sessionStorage.setItem('isLoggedIn', 'true');
      this.authService.setCurrentUser(this.username);
      this.message = `Welcome ${this.username}!`;
      this.router.navigate(['/dashboard']);
    } else {
      this.message = 'Invalid credentials. Please create an account first.';
    }
  }
}
