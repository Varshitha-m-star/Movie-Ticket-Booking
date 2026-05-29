package com.jsp.book.util;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

@Component
public class CloudinaryHelper {

	private static final String UPLOAD_DIR = "uploads";
	private static final String FALLBACK_IMAGE = "https://placehold.co/600x400/EEE/31343C";

	public CloudinaryHelper() {
		// Create the uploads directory if it doesn't exist
		try {
			Files.createDirectories(Paths.get(UPLOAD_DIR));
		} catch (IOException e) {
			System.err.println("Failed to create uploads directory");
		}
	}

	public String generateImageLink(MultipartFile file) {
		return uploadLocally(file);
	}

	public String getTheaterImageLink(MultipartFile file) {
		return uploadLocally(file);
	}

	public String saveTicketQr(byte[] qr) {
		try {
			String filename = UUID.randomUUID().toString() + ".png";
			Path filePath = Paths.get(UPLOAD_DIR, filename);
			Files.write(filePath, qr);
			return "/uploads/" + filename;
		} catch (Exception e) {
			return FALLBACK_IMAGE;
		}
	}

	/* ---------- Private helpers ---------- */

	private String uploadLocally(MultipartFile file) {
		try {
			if (file == null || file.isEmpty()) {
				return FALLBACK_IMAGE;
			}
			String originalFilename = file.getOriginalFilename();
			String extension = "";
			if (originalFilename != null && originalFilename.contains(".")) {
				extension = originalFilename.substring(originalFilename.lastIndexOf("."));
			}
			
			String filename = UUID.randomUUID().toString() + extension;
			Path filePath = Paths.get(UPLOAD_DIR, filename);
			Files.write(filePath, file.getBytes());
			
			return "/uploads/" + filename;
		} catch (Exception e) {
			return FALLBACK_IMAGE;
		}
	}
}
