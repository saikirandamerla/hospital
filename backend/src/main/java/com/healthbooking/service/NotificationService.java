package com.healthbooking.service;

import com.healthbooking.model.Appointment;
import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.time.format.DateTimeFormatter;

@Service
public class NotificationService {

    private final JavaMailSender mailSender;

    @Value("${twilio.account.sid}")
    private String twilioAccountSid;

    @Value("${twilio.auth.token}")
    private String twilioAuthToken;

    @Value("${twilio.phone.number}")
    private String twilioPhoneNumber;

    @Value("${spring.mail.username}")
    private String fromEmail;

    public NotificationService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendAppointmentConfirmation(Appointment appointment) {
        String patientEmail = appointment.getPatient().getUser().getEmail();
        String patientPhone = appointment.getPatient().getUser().getPhoneNumber();
        String doctorName = appointment.getDoctor().getUser().getFullName();
        String appointmentTime = appointment.getAppointmentDateTime()
                .format(DateTimeFormatter.ofPattern("dd MMM yyyy HH:mm"));

        // Send Email
        try {
            sendEmail(patientEmail, 
                     "Appointment Confirmed",
                     "Your appointment with Dr. " + doctorName + 
                     " has been confirmed for " + appointmentTime + ".");
        } catch (Exception e) {
            System.err.println("Failed to send email: " + e.getMessage());
        }

        // Send SMS
        try {
            if (patientPhone != null && !patientPhone.isEmpty()) {
                sendSMS(patientPhone,
                       "Your appointment with Dr. " + doctorName + 
                       " is confirmed for " + appointmentTime + ".");
            }
        } catch (Exception e) {
            System.err.println("Failed to send SMS: " + e.getMessage());
        }
    }

    public void sendStatusUpdateNotification(Appointment appointment) {
        String patientEmail = appointment.getPatient().getUser().getEmail();
        String status = appointment.getStatus().name();

        try {
            sendEmail(patientEmail,
                     "Appointment Status Update",
                     "Your appointment status has been updated to: " + status);
        } catch (Exception e) {
            System.err.println("Failed to send status update: " + e.getMessage());
        }
    }

    public void sendCancellationNotification(Appointment appointment) {
        String patientEmail = appointment.getPatient().getUser().getEmail();
        String doctorName = appointment.getDoctor().getUser().getFullName();

        try {
            sendEmail(patientEmail,
                     "Appointment Cancelled",
                     "Your appointment with Dr. " + doctorName + " has been cancelled.");
        } catch (Exception e) {
            System.err.println("Failed to send cancellation notification: " + e.getMessage());
        }
    }

    private void sendEmail(String to, String subject, String text) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(fromEmail);
        message.setTo(to);
        message.setSubject(subject);
        message.setText(text);
        mailSender.send(message);
    }

    private void sendSMS(String toPhoneNumber, String messageBody) {
        try {
            Twilio.init(twilioAccountSid, twilioAuthToken);
            Message.creator(
                    new PhoneNumber(toPhoneNumber),
                    new PhoneNumber(twilioPhoneNumber),
                    messageBody
            ).create();
        } catch (Exception e) {
            System.err.println("Twilio SMS error: " + e.getMessage());
        }
    }
}
