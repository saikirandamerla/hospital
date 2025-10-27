package com.healthbooking.service;

import com.healthbooking.dto.AppointmentRequest;
import com.healthbooking.model.Appointment;
import com.healthbooking.model.AppointmentStatus;
import com.healthbooking.model.Patient;
import com.healthbooking.model.Doctor;
import com.healthbooking.repository.AppointmentRepository;
import com.healthbooking.repository.PatientRepository;
import com.healthbooking.repository.DoctorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;
    private final NotificationService notificationService;

    public AppointmentService(AppointmentRepository appointmentRepository,
                            PatientRepository patientRepository,
                            DoctorRepository doctorRepository,
                            NotificationService notificationService) {
        this.appointmentRepository = appointmentRepository;
        this.patientRepository = patientRepository;
        this.doctorRepository = doctorRepository;
        this.notificationService = notificationService;
    }

    @Transactional
    public Appointment createAppointment(AppointmentRequest request) {
        Patient patient = patientRepository.findById(request.getPatientId())
                .orElseThrow(() -> new RuntimeException("Patient not found"));
        
        Doctor doctor = doctorRepository.findById(request.getDoctorId())
                .orElseThrow(() -> new RuntimeException("Doctor not found"));

        // Check if time slot is available
        List<Appointment> existingAppointments = appointmentRepository
                .findDoctorAppointmentsInRange(doctor.getId(), 
                        request.getAppointmentDateTime(), 
                        request.getAppointmentDateTime().plusHours(1));

        if (!existingAppointments.isEmpty()) {
            throw new RuntimeException("Time slot not available");
        }

        Appointment appointment = new Appointment();
        appointment.setPatient(patient);
        appointment.setDoctor(doctor);
        appointment.setAppointmentDateTime(request.getAppointmentDateTime());
        appointment.setReasonForVisit(request.getReasonForVisit());
        appointment.setStatus(AppointmentStatus.SCHEDULED);

        Appointment savedAppointment = appointmentRepository.save(appointment);

        // Send notifications
        notificationService.sendAppointmentConfirmation(savedAppointment);

        return savedAppointment;
    }

    public List<Appointment> getPatientAppointments(Long patientId) {
        return appointmentRepository.findPatientAppointmentsOrderedByDate(patientId);
    }

    public List<Appointment> getDoctorAppointments(Long doctorId) {
        return appointmentRepository.findByDoctorId(doctorId);
    }

    public Appointment getAppointmentById(Long id) {
        return appointmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Appointment not found"));
    }

    @Transactional
    public Appointment updateAppointmentStatus(Long id, AppointmentStatus status) {
        Appointment appointment = getAppointmentById(id);
        appointment.setStatus(status);
        
        Appointment updated = appointmentRepository.save(appointment);
        notificationService.sendStatusUpdateNotification(updated);
        
        return updated;
    }

    @Transactional
    public void cancelAppointment(Long id) {
        Appointment appointment = getAppointmentById(id);
        appointment.setStatus(AppointmentStatus.CANCELLED);
        appointmentRepository.save(appointment);
        notificationService.sendCancellationNotification(appointment);
    }
}
