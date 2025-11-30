import java.util.Scanner;

public class GradeCalculator {
    Scanner sc;
    int totalSubject;
    int[] subjectMarks;
    String[] subjectName;
    int sumTotalMarks;
    double averagePercent;
    String grade;

    public GradeCalculator() {
        sc = new Scanner(System.in);
    }

    public void userInput() {
        System.out.println("Enter How many subject are Calculate:");
        totalSubject = sc.nextInt();
        subjectMarks = new int[totalSubject];
        subjectName = new String[totalSubject];

        for (int i = 0; i < totalSubject; i++) {
            System.out.println((i + 1) + "] Enter the subject name:");
            subjectName[i] = sc.next();
            System.out.println("Enter the Marks:");
            subjectMarks[i] = sc.nextInt();
        }
    }

    public void calculateTotalMarks() {
        sumTotalMarks = 0;
        for (int i = 0; i < totalSubject; i++) {
            sumTotalMarks += subjectMarks[i];
        }
    }

    public void avgPercentage() {
        averagePercent = (double) sumTotalMarks / (totalSubject);
    }

    public void gradeCalculation() {
        if (averagePercent > 90 && averagePercent <= 100)
            grade = "O";
        else if (averagePercent > 80)
            grade = "A+";
        else if (averagePercent > 70)
            grade = "A";
        else if (averagePercent > 60)
            grade = "B+";
        else if (averagePercent > 55)
            grade = "B";
        else if (averagePercent > 50)
            grade = "C";
        else if (averagePercent >= 40)
            grade = "P";
        else
            grade = "F";
    }

    public void displayResult() {
        for (int i = 0; i < totalSubject; i++) {
            System.out.println("Subject: " + subjectName[i] + "            Marks: " + subjectMarks[i]);
        }

        System.out.println("Total Marks: " + sumTotalMarks);
        System.out.println("Average Percentage: " + averagePercent);
        System.out.println("Grade: " + grade);
    }

    public static void main(String[] args) {
        GradeCalculator gc = new GradeCalculator();
        gc.userInput();
        gc.calculateTotalMarks();
        gc.avgPercentage();
        gc.gradeCalculation();
        gc.displayResult();
    }
}
