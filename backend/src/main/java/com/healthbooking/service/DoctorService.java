package com.healthbooking.service;

import com.healthbooking.model.Doctor;
import com.healthbooking.repository.DoctorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class DoctorService {

    private final DoctorRepository doctorRepository;

    public DoctorService(DoctorRepository doctorRepository) {
        this.doctorRepository = doctorRepository;
    }

    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }

    public List<Doctor> getAvailableDoctors() {
        return doctorRepository.findByIsAvailable(true);
    }

    public Doctor getDoctorById(Long id) {
        return doctorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));
    }

    public Doctor getDoctorByUserId(Long userId) {
        return doctorRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Doctor profile not found"));
    }

    public List<Doctor> getDoctorsBySpecialization(String specialization) {
        return doctorRepository.findBySpecialization(specialization);
    }

    @Transactional
    public Doctor updateDoctorProfile(Long id, Doctor doctorDetails) {
        Doctor doctor = getDoctorById(id);
        
        if (doctorDetails.getSpecialization() != null) {
            doctor.setSpecialization(doctorDetails.getSpecialization());
        }
        if (doctorDetails.getQualification() != null) {
            doctor.setQualification(doctorDetails.getQualification());
        }
        if (doctorDetails.getExperienceYears() != null) {
            doctor.setExperienceYears(doctorDetails.getExperienceYears());
        }
        if (doctorDetails.getConsultationFee() != null) {
            doctor.setConsultationFee(doctorDetails.getConsultationFee());
        }
        if (doctorDetails.getAvailableDays() != null) {
            doctor.setAvailableDays(doctorDetails.getAvailableDays());
        }
        if (doctorDetails.getAvailableTimeStart() != null) {
            doctor.setAvailableTimeStart(doctorDetails.getAvailableTimeStart());
        }
        if (doctorDetails.getAvailableTimeEnd() != null) {
            doctor.setAvailableTimeEnd(doctorDetails.getAvailableTimeEnd());
        }
        if (doctorDetails.getIsAvailable() != null) {
            doctor.setIsAvailable(doctorDetails.getIsAvailable());
        }
        
        return doctorRepository.save(doctor);
    }
}
