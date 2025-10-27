import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { AppointmentService } from '../../services/appointment.service';
import { DoctorService } from '../../services/doctor.service';
import { AuthService } from '../../services/auth.service';
import { Doctor } from '../../models/doctor.model';
import { AppointmentRequest } from '../../models/appointment.model';

@Component({
  selector: 'app-book-appointment',
  templateUrl: './book-appointment.component.html',
  styleUrls: ['./book-appointment.component.css']
})
export class BookAppointmentComponent implements OnInit {
  doctorId: number = 0;
  doctor: Doctor | null = null;
  appointment: AppointmentRequest = {
    patientId: 0,
    doctorId: 0,
    appointmentDateTime: '',
    reasonForVisit: ''
  };
  loading = false;
  errorMessage = '';
  minDate: string = '';

  constructor(
    private route: ActivatedRoute,
    public router: Router,
    private appointmentService: AppointmentService,
    private doctorService: DoctorService,
    private authService: AuthService
  ) {
    const today = new Date();
    this.minDate = today.toISOString().slice(0, 16);
  }

  ngOnInit(): void {
    this.doctorId = Number(this.route.snapshot.paramMap.get('doctorId'));
    this.loadDoctorDetails();
    
    const currentUser = this.authService.getCurrentUser();
    if (currentUser) {
      this.appointment.patientId = currentUser.userId;
    }
  }

  loadDoctorDetails(): void {
    this.doctorService.getDoctorById(this.doctorId).subscribe({
      next: (data) => {
        this.doctor = data;
        this.appointment.doctorId = this.doctorId;
      },
      error: (error) => {
        this.errorMessage = 'Failed to load doctor details';
        console.error('Error:', error);
      }
    });
  }

  onSubmit(): void {
    this.loading = true;
    this.errorMessage = '';

    this.appointmentService.createAppointment(this.appointment).subscribe({
      next: (response) => {
        this.loading = false;
        alert('Appointment booked successfully!');
        this.router.navigate(['/appointments']);
      },
      error: (error) => {
        this.loading = false;
        this.errorMessage = 'Failed to book appointment. Time slot may not be available.';
        console.error('Error:', error);
      }
    });
  }
}
