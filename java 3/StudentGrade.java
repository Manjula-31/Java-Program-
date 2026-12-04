
public class StudentGrade {

    public static void main(String[] args) {

        // Weights of three subjects
        double w1 = 0.4;
        double w2 = 0.3;
        double w3 = 0.3;

        // Four students' marks
        int[][] marks = {
            {95, 90, 85},
            {80, 75, 70},
            {60, 55, 65},
            {100, 20, 30}
        };

        for (int i = 0; i < marks.length; i++) {

            int m1 = marks[i][0];
            int m2 = marks[i][1];
            int m3 = marks[i][2];

            // Weighted average
            double average =
                (m1 * w1) + (m2 * w2) + (m3 * w3);

            // Grade using ternary operator only
            String grade = average >= 90 ? "A" :
                           average >= 75 ? "B" :
                           average >= 60 ? "C" : "F";

            // Count subjects with marks >= 35
            int passedSubjects =
                (m1 >= 35 ? 1 : 0) +
                (m2 >= 35 ? 1 : 0) +
                (m3 >= 35 ? 1 : 0);

            // Pass check using && and ||
            boolean pass = (average >= 40) &&
                           ((m1 >= 35 && m2 >= 35) ||
                            (m1 >= 35 && m3 >= 35) ||
                            (m2 >= 35 && m3 >= 35));

            System.out.println("Student " + (i + 1));
            System.out.printf("Average: %.2f%n", average);
            System.out.println("Grade: " + grade);
            System.out.println("Passed Subjects: " + passedSubjects);
            System.out.println("Result: " + (pass ? "PASS" : "FAIL"));
            System.out.println();
        }
    }
}
