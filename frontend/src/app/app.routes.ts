import { Routes } from '@angular/router';
import { authGuard } from './core/guards/auth.guard';
import { roleGuard } from './core/guards/role.guard';
import { LoginComponent } from './features/auth/login/login.component';
import { RegisterComponent } from './features/auth/register/register.component';
import { SubmitClaimComponent } from './features/claimant/submit-claim/submit-claim.component';
import { MyClaimsComponent } from './features/claimant/my-claims/my-claims.component';
import { ClaimDetailComponent } from './features/claimant/claim-detail/claim-detail.component';
import { ClaimsQueueComponent } from './features/staff/claims-queue/claims-queue.component';
import { ClaimReviewComponent } from './features/staff/claim-review/claim-review.component';
import { DashboardComponent } from './features/staff/dashboard/dashboard.component';

export const routes: Routes = [
  { path: '', redirectTo: '/login', pathMatch: 'full' },
  { path: 'login', component: LoginComponent },
  { path: 'register', component: RegisterComponent },
  {
    path: 'claimant',
    canActivate: [authGuard],
    children: [
      { path: 'submit-claim', component: SubmitClaimComponent },
      { path: 'my-claims', component: MyClaimsComponent },
      { path: 'claim-detail/:id', component: ClaimDetailComponent }
    ]
  },
  {
    path: 'staff',
    canActivate: [authGuard, roleGuard(['CLAIMS_OFFICER', 'MANAGER'])],
    children: [
      { path: 'claims-queue', component: ClaimsQueueComponent },
      { path: 'claim-review/:id', component: ClaimReviewComponent },
      { path: 'dashboard', component: DashboardComponent }
    ]
  }
];
