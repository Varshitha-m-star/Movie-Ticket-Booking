package com.jsp.book.util;

import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class EmailHelper {

	private static final String FROM_EMAIL = "bookmy-ticket.com";
	private static final String FROM_NAME = "Book-My-Ticket";
	private static final String SUBJECT = "Otp for Creating Account with BookMyTicket";
	private static final String TEMPLATE = "email-template.html";

	private final JavaMailSender mailSender;
	private final TemplateEngine templateEngine;

	@Async
	public void sendOtp(int otp, String name, String email) {

		try {
			// Print OTP to console for local testing without real SMTP credentials
			System.out.println("=========================================");
			System.out.println("OTP for " + email + " is: " + otp);
			System.out.println("=========================================");

			try {
				java.nio.file.Files.writeString(java.nio.file.Path.of("otp.txt"), "Your OTP for " + email + " is: " + otp);
			} catch (Exception e) {}

			MimeMessage message = mailSender.createMimeMessage();
			MimeMessageHelper helper = new MimeMessageHelper(message, true);

			helper.setFrom(FROM_EMAIL, FROM_NAME);
			helper.setTo(email);
			helper.setSubject(SUBJECT);

			Context context = new Context();
			context.setVariable("name", name);
			context.setVariable("otp", otp);

			String body = templateEngine.process(TEMPLATE, context);
			helper.setText(body, true);

			mailSender.send(message);

		} catch (Exception ex) {
			System.err.println("Failed to send OTP mail for email: " + email);
		}
	}
}
