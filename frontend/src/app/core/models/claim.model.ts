export interface Claim {
  id: number;
  claimNumber: string;
  claimantId: number;
  assigneeId: number | null;
  claimType: string;
  status: string;
  description: string;
  incidentDate: string;
  incidentLocation: string;
  policyNumber: string;
  estimatedLoss: number;
  settledAmount: number | null;
  market: string;
  createdAt: string;
  updatedAt: string;
}

export interface ClaimNote {
  id: number;
  claimId: number;
  authorId: number;
  content: string;
  createdAt: string;
  isInfoRequest: boolean;
}

export interface ClaimEvent {
  id: number;
  claimId: number;
  eventType: string;
  oldStatus: string;
  newStatus: string;
  triggeredBy: string;
  timestamp: string;
  payload: string;
}
