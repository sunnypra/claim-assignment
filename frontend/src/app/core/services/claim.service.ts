import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Claim, ClaimNote } from '../models/claim.model';

@Injectable({ providedIn: 'root' })
export class ClaimService {
  private http = inject(HttpClient);
  private apiUrl = 'http://localhost:8080/api';

  submitClaim(data: any): Observable<Claim> {
    return this.http.post<Claim>(`${this.apiUrl}/claims`, data);
  }

  getMyClaims(): Observable<Claim[]> {
    return this.http.get<Claim[]>(`${this.apiUrl}/claims/my`);
  }

  getClaim(id: number): Observable<any> {
    return this.http.get<any>(`${this.apiUrl}/claims/${id}`);
  }

  addNote(claimId: number, content: string, isInfoRequest: boolean = false): Observable<ClaimNote> {
    return this.http.post<ClaimNote>(`${this.apiUrl}/claims/${claimId}/notes`, { content, isInfoRequest });
  }

  withdrawClaim(id: number): Observable<any> {
    return this.http.put(`${this.apiUrl}/claims/${id}/withdraw`, {});
  }

  getAllClaims(): Observable<Claim[]> {
    return this.http.get<Claim[]>(`${this.apiUrl}/staff/claims`);
  }

  assignClaim(id: number, assigneeId: number): Observable<any> {
    return this.http.put(`${this.apiUrl}/staff/claims/${id}/assign`, { assigneeId });
  }

  settleClaim(id: number, amount: number): Observable<any> {
    return this.http.put(`${this.apiUrl}/staff/claims/${id}/settle`, { amount });
  }

  rejectClaim(id: number): Observable<any> {
    return this.http.put(`${this.apiUrl}/staff/claims/${id}/reject`, {});
  }

  requestInfo(id: number): Observable<any> {
    return this.http.put(`${this.apiUrl}/staff/claims/${id}/request-info`, {});
  }

  addStaffNote(claimId: number, content: string): Observable<ClaimNote> {
    return this.http.post<ClaimNote>(`${this.apiUrl}/staff/claims/${claimId}/notes`, { content });
  }
}
