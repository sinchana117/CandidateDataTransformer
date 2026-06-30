package com.transformer.normalizer;

public class PhoneNormalizer {

    public static String normalize(String phone) {

        if (phone == null || phone.isBlank()) {
            return null;
        }

        phone = phone.replaceAll("[^0-9]", "");

        if (phone.length() == 10) {
            return "+91" + phone;
        }

        if (phone.length() == 12 && phone.startsWith("91")) {
            return "+" + phone;
        }

        if (phone.startsWith("+")) {
            return phone;
        }

        return phone;
    }
}
