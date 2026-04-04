package org.example;

import java.util.*;
import java.io.FileWriter;
import java.io.IOException;

public class CodeSmellGenerator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter code smell type:");
        System.out.println("Options: long_method, long_parameter, feature_envy, refuse_bequest");
        String smellType = scanner.nextLine();

        System.out.print("Enter starting number of smells: ");
        int startCount = scanner.nextInt();
        scanner.nextLine(); // consume newline

        int maxLimit = 3000;

        if (startCount > maxLimit) {
            System.out.println("Starting count cannot be greater than 3000.");
            return;
        }

        // Loop from starting count to 3000, increasing by 50
        for (int current = startCount; current <= maxLimit; current += 50) {

            String generatedCode = generateClass(smellType, current);

            String fileName = smellType + "_" + current + ".java";

            saveToFile(fileName, generatedCode);

            System.out.println("Generated file: " + fileName);
        }

        System.out.println("\nAll files generated successfully up to 3000.");
    }

    // ---------------- CLASS GENERATION ----------------

    public static String generateClass(String smellType, int count) {
        StringBuilder sb = new StringBuilder();

        sb.append("public class GeneratedSmellyClass {\n\n");

        for (int i = 1; i <= count; i++) {
            switch (smellType.toLowerCase()) {
                case "long_method":
                    sb.append(generateLongMethod(i));
                    break;
                case "long_parameter":
                    sb.append(generateLongParameterMethod(i));
                    break;
                case "feature_envy":
                    sb.append(generateFeatureEnvyMethod(i));
                    break;
                case "refuse_bequest":
                    sb.append(generateRefuseBequest(i));
                    break;
                default:
                    sb.append("    // Unknown smell type\n");
            }
        }

        sb.append("}\n");

        // Helper class for Feature Envy
        if (smellType.equalsIgnoreCase("feature_envy")) {
            sb.append("\nclass Helper {\n");
            sb.append("    public int a = 5;\n");
            sb.append("    public int b = 10;\n");
            sb.append("    public int c = 15;\n");
            sb.append("}\n");
        }

        // Parent class for Refused Bequest
        if (smellType.equalsIgnoreCase("refuse_bequest")) {
            sb.append("\nclass Parent {\n");
            sb.append("    public void inheritedMethod() {\n");
            sb.append("        System.out.println(\"Parent method\");\n");
            sb.append("    }\n");
            sb.append("}\n");
        }

        return sb.toString();
    }

    // ---------------- SMELL GENERATORS ----------------

    // Long Method (>=40 lines, simple logic)
    private static String generateLongMethod(int index) {
        StringBuilder sb = new StringBuilder();

        sb.append("    public void longMethod").append(index).append("() {\n");

        for (int i = 1; i <= 40; i++) {
            sb.append("        int x").append(i).append(" = ").append(i).append(" + ").append(i + 1).append(";\n");
            sb.append("        System.out.println(x").append(i).append(");\n");
        }

        sb.append("    }\n\n");

        return sb.toString();
    }

    // Long Parameter List
    private static String generateLongParameterMethod(int index) {
        return "    public void longParameterMethod" + index +
                "(int a, char sex, char lm, short ff, String aa, String ab, String cd, int b1, int c1, int d1, int e1, int b, int c, int d, int e, int f, int g, int h) {\n" +
                "        System.out.println(\"Too many parameters\");\n" +
                "    }\n\n";
    }

    // Feature Envy
    private static String generateFeatureEnvyMethod(int index) {
        return "    public int featureEnvyMethod" + index + "(Helper helper) {\n" +
                "        int result = helper.a + helper.b + helper.c;\n" +
                "        result -= helper.a + helper.b + helper.c;\n" +
                "        result += helper.a + helper.b + helper.c;\n" +
                "        return result;\n" +
                "    }\n\n";
    }

    // Refused Bequest
    private static String generateRefuseBequest(int index) {
        return "    static class Child" + index + " extends Parent {\n" +
                "        @Override\n" +
                "        public void inheritedMethod() {\n" +
                "            System.out.println(\"Child ignores parent behavior\");\n" +
                "        }\n" +
                "    }\n\n";
    }

    // ---------------- FILE SAVE ----------------

    private static void saveToFile(String fileName, String content) {
        try (FileWriter writer = new FileWriter(fileName)) {
            writer.write(content);
        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }
}