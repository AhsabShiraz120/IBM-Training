import { Routes } from '@angular/router';
import { Dashboard } from './Components/dashboard/dashboard'
import { Transaction } from './Components/transaction/transaction'
import { Fundtransfer } from './Components/fundtransfer/fundtransfer';
import { Loginform } from './Components/loginform/loginform';
export const routes: Routes = [
    { path: 'dashboard', component: Dashboard },
    { path: 'transactions', component: Transaction },
    { path: 'fundtransfer', component: Fundtransfer },
    { path: 'loginform', component: Loginform },
    { path: '', redirectTo: '/dashboard', pathMatch: 'full' },
];

