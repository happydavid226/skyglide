package com.dp.skyglide.email.service;

import com.dp.skyglide.booking.model.Booking;
import com.dp.skyglide.user.model.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private static final Logger logger = LoggerFactory.getLogger(EmailService.class);

    private final JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String fromEmail;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendBookingConfirmation(Booking booking, User customer) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(fromEmail);
            message.setTo(customer.getEmail());
            message.setSubject("Booking Confirmation - SkyGlide");

            String text = String.format("""
                    Dear %s %s,
                    
                    Your booking has been confirmed!
                    
                    Booking Reference: %d
                    Flight Number: %s
                    Departure: %s
                    Arrival: %s
                    Number of Seats: %d
                    Status: %s
                    
                    Thank you for choosing SkyGlide!
                    """,
                    customer.getFirstName(),
                    customer.getLastName(),
                    booking.getId(),
                    booking.getFlight().getFlightNumber(),
                    booking.getFlight().getDepartureCity(),
                    booking.getFlight().getArrivalCity(),
                    booking.getNumberOfSeats(),
                    booking.getStatus().name()
            );

            message.setText(text);
            mailSender.send(message);
            logger.info("Booking confirmation email sent to: {}", customer.getEmail());
        } catch (Exception e) {
            logger.error("Failed to send booking confirmation email: {}", e.getMessage());
        }
    }

    public void sendAgentCredentials(User agent, String plainPassword) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(fromEmail);
            message.setTo(agent.getEmail());
            message.setSubject("Your Agent Account - SkyGlide");

            String text = String.format("""
                    Dear %s %s,
                    
                    An agent account has been created for you on SkyGlide.
                    
                    Email: %s
                    Temporary Password: %s
                    
                    Please login and change your password immediately.
                    
                    Login URL: http://localhost:8093/api/auth/login
                    
                    Best regards,
                    SkyGlide Team
                    """,
                    agent.getFirstName(),
                    agent.getLastName(),
                    agent.getEmail(),
                    plainPassword
            );

            message.setText(text);
            mailSender.send(message);
            logger.info("Agent credentials email sent to: {}", agent.getEmail());
        } catch (Exception e) {
            logger.error("Failed to send agent credentials email: {}", e.getMessage());
        }
    }
}