export interface User {
  id: number;
  email: string;
  firstName: string;
  lastName: string;
  role: string;
  market: string;
}

export interface AuthResponse {
  token: string;
}

export interface LoginRequest {
  email: string;
  password: string;
}
