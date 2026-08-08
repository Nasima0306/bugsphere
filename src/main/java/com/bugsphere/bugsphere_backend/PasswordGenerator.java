package com.bugsphere.bugsphere_backend;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class PasswordGenerator {

    public static void main(String[] args) {

        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

        System.out.println("admin123 -> " + encoder.encode("admin123"));
        System.out.println("tester123 -> " + encoder.encode("tester123"));
        System.out.println("developer123 -> " + encoder.encode("developer123"));
    }
}