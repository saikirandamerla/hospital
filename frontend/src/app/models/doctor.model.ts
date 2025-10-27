import { User } from './user.model';

export interface Doctor {
  id?: number;
  user: User;
  specialization: string;
  qualification?: string;
  experienceYears?: number;
  consultationFee?: string;
  availableDays?: string;
  availableTimeStart?: string;
  availableTimeEnd?: string;
  isAvailable?: boolean;
}
