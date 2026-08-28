package string.class_problems;

import java.util.Random;

public class M3TeamBmiCalculator {
    public static String getBmiStatus(double bmi) {
        if (bmi < 18.5) {
            return "Underweight";
        } else if (bmi < 25) {
            return "Normal";
        } else if (bmi < 30) {
            return "Overweight";
        }
        return "Obese";
    }

    public static void printWellnessReport(double[] heights, double[] weights) {
        if (heights.length != weights.length) {
            throw new IllegalArgumentException("Heights and weights must have the same length");
        }

        System.out.printf("%-8s | %-12s | %-12s | %-8s | %s%n", "Person", "Height (m)", "Weight (kg)", "BMI", "Status");
        for (int index = 0; index < heights.length; index++) {
            double bmi = weights[index] / (heights[index] * heights[index]);
            System.out.printf("%-8d | %-12.2f | %-12.2f | %-8.2f | %s%n",
                    index + 1, heights[index], weights[index], bmi, getBmiStatus(bmi));
        }
    }

    public static void main(String[] args) {
        Random random = new Random();
        double[] heights = new double[10];
        double[] weights = new double[10];

        for (int index = 0; index < heights.length; index++) {
            heights[index] = 1.50 + random.nextDouble() * 0.35;
            weights[index] = 45 + random.nextDouble() * 65;
        }

        printWellnessReport(heights, weights);
    }
}
