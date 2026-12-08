package com.in.BankingSystem;

import org.mindrot.jbcrypt.BCrypt;

public class PasswordUtil {

	// Hash password
	public static String hashPassword(String password) {

		return BCrypt.hashpw(password, BCrypt.gensalt(10));
	}

	// Verify password
	public static boolean checkPassword(String enteredPassword, String storedHash) {

		return BCrypt.checkpw(enteredPassword, storedHash);
	}
}
