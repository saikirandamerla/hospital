import { User } from './user.model';

export interface Patient {
  id?: number;
  user: User;
  dateOfBirth?: string;
  gender?: string;
  address?: string;
  bloodGroup?: string;
  medicalHistory?: string;
}
