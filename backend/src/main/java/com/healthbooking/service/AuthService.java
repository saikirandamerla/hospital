package com.healthbooking.service;

import com.healthbooking.dto.AuthResponse;
import com.healthbooking.dto.LoginRequest;
import com.healthbooking.dto.RegisterRequest;
import com.healthbooking.model.User;
import com.healthbooking.model.Patient;
import com.healthbooking.model.Doctor;
import com.healthbooking.model.UserRole;
import com.healthbooking.repository.UserRepository;
import com.healthbooking.repository.PatientRepository;
import com.healthbooking.repository.DoctorRepository;
import com.healthbooking.security.JwtUtil;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthService(UserRepository userRepository, PatientRepository patientRepository,
                      DoctorRepository doctorRepository, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.patientRepository = patientRepository;
        this.doctorRepository = doctorRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    @Transactional
    public AuthResponse register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        User user = new User();
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setFullName(request.getFullName());
        user.setPhoneNumber(request.getPhoneNumber());
        user.setRole(request.getRole() != null ? request.getRole() : UserRole.PATIENT);
        
        User savedUser = userRepository.save(user);

        // Create patient or doctor profile based on role
        if (savedUser.getRole() == UserRole.PATIENT) {
            Patient patient = new Patient();
            patient.setUser(savedUser);
            patientRepository.save(patient);
        } else if (savedUser.getRole() == UserRole.DOCTOR) {
            Doctor doctor = new Doctor();
            doctor.setUser(savedUser);
            doctor.setIsAvailable(true);
            doctorRepository.save(doctor);
        }

        String token = jwtUtil.generateToken(savedUser.getEmail(), savedUser.getRole().name(), savedUser.getId());
        
        return new AuthResponse(token, savedUser.getEmail(), savedUser.getFullName(), 
                               savedUser.getRole().name(), savedUser.getId());
    }

    public AuthResponse login(LoginRequest request) {
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid credentials"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        String token = jwtUtil.generateToken(user.getEmail(), user.getRole().name(), user.getId());
        
        return new AuthResponse(token, user.getEmail(), user.getFullName(), 
                               user.getRole().name(), user.getId());
    }
}
