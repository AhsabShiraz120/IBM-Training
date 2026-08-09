import { Injectable } from '@angular/core';

export interface TransactionItem {
  id: number;
  date: string;
  description: string;
  amount: number;
}

export interface UserAccount {
  accountHolder: string;
  username: string;
  password: string;
  balance: number;
  accountNumber: string;
  transactions: TransactionItem[];
}

@Injectable({
  providedIn: 'root',
})
export class AuthService {
  private readonly storageKey = 'banking-users';

  saveUser(user: UserAccount): boolean {
    const existingUsers = this.getUsers();
    const alreadyExists = existingUsers.some((item) => item.username === user.username);

    if (alreadyExists) {
      return false;
    }

    const users = [...existingUsers, user];
    localStorage.setItem(this.storageKey, JSON.stringify(users));
    return true;
  }

  getUsers(): UserAccount[] {
    const stored = localStorage.getItem(this.storageKey);
    return stored ? JSON.parse(stored) : [];
  }

  validateUser(username: string, password: string): boolean {
    const users = this.getUsers();
    return users.some((user) => user.username === username && user.password === password);
  }

  isAuthenticated(): boolean {
    return !!this.getCurrentUser() || sessionStorage.getItem('isLoggedIn') === 'true';
  }

  getCurrentUser(): UserAccount | null {
    const username = sessionStorage.getItem('loggedInUser');
    if (!username) {
      return null;
    }

    return this.getUsers().find((user) => user.username === username) ?? null;
  }

  setCurrentUser(username: string): void {
    sessionStorage.setItem('loggedInUser', username);
  }

  updateCurrentUser(updatedUser: UserAccount): void {
    const users = this.getUsers().map((user) => (user.username === updatedUser.username ? updatedUser : user));
    localStorage.setItem(this.storageKey, JSON.stringify(users));
  }

  transferFunds(toUsername: string, amount: number): boolean {
    const currentUser = this.getCurrentUser();
    if (!currentUser || currentUser.balance < amount) {
      return false;
    }

    const users = this.getUsers();
    const recipient = users.find((user) => user.username === toUsername);
    if (!recipient) {
      return false;
    }

    const updatedCurrentUser = {
      ...currentUser,
      balance: currentUser.balance - amount,
      transactions: [
        ...currentUser.transactions,
        { id: Date.now(), date: new Date().toISOString().slice(0, 10), description: `Transfer to ${toUsername}`, amount: -amount },
      ],
    };

    const updatedRecipient = {
      ...recipient,
      balance: recipient.balance + amount,
      transactions: [
        ...recipient.transactions,
        { id: Date.now() + 1, date: new Date().toISOString().slice(0, 10), description: `Transfer from ${currentUser.username}`, amount },
      ],
    };

    const nextUsers = users.map((user) => {
      if (user.username === currentUser.username) {
        return updatedCurrentUser;
      }
      if (user.username === toUsername) {
        return updatedRecipient;
      }
      return user;
    });

    localStorage.setItem(this.storageKey, JSON.stringify(nextUsers));
    this.setCurrentUser(updatedCurrentUser.username);
    return true;
  }
}
