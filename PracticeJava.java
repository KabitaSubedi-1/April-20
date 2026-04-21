public class PracticeJava {
    public static void main(String[] args) {
        String studentName = "Kabita";
        int[] scores = {85, 92, 78, 88, 95};

        printHeader(studentName);
        printScores(scores);

        int total = calculateTotal(scores);
        double average = calculateAverage(scores);
        char grade = calculateGrade(average);

        System.out.println("Total Score: " + total);
        System.out.println("Average Score: " + average);
        System.out.println("Final Grade: " + grade);

        if (average >= 60) {
            System.out.println(studentName + " passed the class.");
        } else {
            System.out.println(studentName + " needs more practice.");
        }
    }

    public static void printHeader(String studentName) {
        System.out.println("Java Practice Program");
        System.out.println("Student: " + studentName);
        System.out.println("-------------------------");
    }

    public static void printScores(int[] scores) {
        for (int i = 0; i < scores.length; i++) {
            System.out.println("Subject " + (i + 1) + ": " + scores[i]);
        }
        System.out.println("-------------------------");
    }

    public static int calculateTotal(int[] scores) {
        int total = 0;

        for (int score : scores) {
            total += score;
        }

        return total;
    }

    public static double calculateAverage(int[] scores) {
        return (double) calculateTotal(scores) / scores.length;
    }

    public static char calculateGrade(double average) {
        if (average >= 90) {
            return 'A';
        } else if (average >= 80) {
            return 'B';
        } else if (average >= 70) {
            return 'C';
        } else if (average >= 60) {
            return 'D';
        } else {
            return 'F';
        }
    }
}
