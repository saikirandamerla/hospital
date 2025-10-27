package com.healthbooking.model;

import jakarta.persistence.*;

@Entity
@Table(name = "doctors")
public class Doctor {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @OneToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    
    @Column(nullable = false)
    private String specialization;
    
    private String qualification;
    
    private Integer experienceYears;
    
    private String consultationFee;
    
    private String availableDays; // e.g., "Monday,Tuesday,Wednesday"
    
    private String availableTimeStart; // e.g., "09:00"
    
    private String availableTimeEnd; // e.g., "17:00"
    
    private Boolean isAvailable = true;
    
    // Constructors
    public Doctor() {}
    
    public Doctor(Long id, User user, String specialization, String qualification, Integer experienceYears, 
                  String consultationFee, String availableDays, String availableTimeStart, String availableTimeEnd, Boolean isAvailable) {
        this.id = id;
        this.user = user;
        this.specialization = specialization;
        this.qualification = qualification;
        this.experienceYears = experienceYears;
        this.consultationFee = consultationFee;
        this.availableDays = availableDays;
        this.availableTimeStart = availableTimeStart;
        this.availableTimeEnd = availableTimeEnd;
        this.isAvailable = isAvailable;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public User getUser() {
        return user;
    }
    
    public void setUser(User user) {
        this.user = user;
    }
    
    public String getSpecialization() {
        return specialization;
    }
    
    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }
    
    public String getQualification() {
        return qualification;
    }
    
    public void setQualification(String qualification) {
        this.qualification = qualification;
    }
    
    public Integer getExperienceYears() {
        return experienceYears;
    }
    
    public void setExperienceYears(Integer experienceYears) {
        this.experienceYears = experienceYears;
    }
    
    public String getConsultationFee() {
        return consultationFee;
    }
    
    public void setConsultationFee(String consultationFee) {
        this.consultationFee = consultationFee;
    }
    
    public String getAvailableDays() {
        return availableDays;
    }
    
    public void setAvailableDays(String availableDays) {
        this.availableDays = availableDays;
    }
    
    public String getAvailableTimeStart() {
        return availableTimeStart;
    }
    
    public void setAvailableTimeStart(String availableTimeStart) {
        this.availableTimeStart = availableTimeStart;
    }
    
    public String getAvailableTimeEnd() {
        return availableTimeEnd;
    }
    
    public void setAvailableTimeEnd(String availableTimeEnd) {
        this.availableTimeEnd = availableTimeEnd;
    }
    
    public Boolean getIsAvailable() {
        return isAvailable;
    }
    
    public void setIsAvailable(Boolean isAvailable) {
        this.isAvailable = isAvailable;
    }
}
