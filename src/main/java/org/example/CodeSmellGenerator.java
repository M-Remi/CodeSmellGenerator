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

        System.out.print("Enter number of smells to generate: ");
        int count = scanner.nextInt();
        scanner.nextLine(); // consume newline

        String generatedCode = generateClass(smellType, count);

        System.out.println("\n===== Generated Code =====\n");
        System.out.println(generatedCode);

        // Save option
        System.out.print("\nDo you want to save to a file? (yes/no): ");
        String saveOption = scanner.nextLine();

        if (saveOption.equalsIgnoreCase("yes")) {
            System.out.print("Enter file name (e.g., Output.java or output.txt): ");
            String fileName = scanner.nextLine();

            saveToFile(fileName, generatedCode);
        }

        System.out.println("\nDone.");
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

        // Helper classes (simple, no complexity)
        if (smellType.equalsIgnoreCase("feature_envy")) {
            sb.append("\nclass Helper {\n");
            sb.append("    public int a = 5;\n");
            sb.append("    public int b = 10;\n");
            sb.append("    public int c = 15;\n");
            sb.append("}\n");
        }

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

    // Long Method (>=35 lines, LOW complexity)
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

    // Long Parameter List (simple logic only)
    private static String generateLongParameterMethod(int index) {
        return "    public void longParameterMethod" + index +
                "(int a, char sex, char lm, short ff, String aa, String ab, String cd,  int b1, int c1, int d1, int e1, int b, int c, int d, int e, int f, int g, int h) {";
    }

    // Feature Envy (simple field access only)
    private static String generateFeatureEnvyMethod(int index) {
        return "    public int featureEnvyMethod" + index + "(Helper helper) {\n" +
                "        int result = helper.a + helper.b + helper.c;\n" +
                "         result -= helper.a + helper.b + helper.c;\n" +
                "         result += helper.a + helper.b + helper.c;\n" +
                "        return result;\n" +
                "    }\n\n";
    }

    // Refuse Bequest (override but not using parent behavior)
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
            System.out.println("File saved successfully to " + fileName);
        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }
}