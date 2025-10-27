import { Doctor } from './doctor.model';
import { Patient } from './patient.model';

export interface Appointment {
  id?: number;
  patient: Patient;
  doctor: Doctor;
  appointmentDateTime: string;
  status: string;
  reasonForVisit?: string;
  doctorNotes?: string;
  createdAt?: string;
  updatedAt?: string;
}

export interface AppointmentRequest {
  patientId: number;
  doctorId: number;
  appointmentDateTime: string;
  reasonForVisit: string;
}
