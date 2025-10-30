package org.example;

public class StringCalculator {

    public int add(String numbers) {
        if (numbers == null || numbers.isEmpty()) {
            return 0;
        }

        String delimeter = ",|\n";

        if (numbers.startsWith("//")) {
            int delimiterIndex = numbers.indexOf("\n");
            delimeter = numbers.substring(2, delimiterIndex);
            numbers = numbers.substring(delimiterIndex + 1);
        }

        String[] tokens = numbers.split(delimeter);
        int sum = 0;
        StringBuilder negative = new StringBuilder();

        for (String token : tokens) {
            if (!token.trim().isEmpty()) {
                int num = Integer.parseInt(token.trim());
                if (num < 0) {
                    if (negative.length() > 0) negative.append(",");
                    negative.append(num);
                }
                sum += num;
            }
        }

        if (negative.length() > 0) {
            throw new IllegalArgumentException("negative numbers not allowed " + negative);
        }

        return sum;
    }
}

