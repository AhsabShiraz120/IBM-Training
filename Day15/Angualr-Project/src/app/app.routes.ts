import { Routes } from '@angular/router';
import { Dashboard } from './Components/dashboard/dashboard';
import { Transaction } from './Components/transaction/transaction';
import { Fundtransfer } from './Components/fundtransfer/fundtransfer';
import { Loginform } from './Components/loginform/loginform';
import { Login } from './login/login';
import { CreateAccount } from './create-account/create-account';
import { AuthGuard } from './auth.guard';

export const routes: Routes = [
  { path: 'dashboard', component: Dashboard, canActivate: [AuthGuard] },
  { path: 'transactions', component: Transaction, canActivate: [AuthGuard] },
  { path: 'fundtransfer', component: Fundtransfer, canActivate: [AuthGuard] },
//   { path: 'loginform', component: Loginform, canActivate: [AuthGuard] },
  { path: 'login', component: Login },
  { path: 'create-account', component: CreateAccount },
  { path: '', redirectTo: '/login', pathMatch: 'full' },
];
