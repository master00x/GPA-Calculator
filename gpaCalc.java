import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

class gpaCalc {

    static class Student {
        String name;
        String collegeId;

        Student(String name, String collegeId) {
            this.name = name;
            this.collegeId = collegeId;
        }
    }

    static class Course {
        String name;
        int creditHours;
        double gradePoint;

        Course(String name, int creditHours, double gradePoint) {
            this.name = name;
            this.creditHours = creditHours;
            this.gradePoint = gradePoint;
        }

        double getPoints() {
            return creditHours * gradePoint;
        }
        
        @Override
        public String toString() {

            return String.format("%-12s  %d  %.1f", name, creditHours, gradePoint);

        }
    }

    static double calculateGPA(ArrayList<Course> courses) {
        if (courses.isEmpty()) return 0;

        double totalPoints = 0;
        int totalCredits = 0;

        System.out.println("\nRegistered Courses:");

        for (Course c : courses) {
            System.out.println(c);
            totalPoints += c.getPoints();
            totalCredits += c.creditHours;}

        return totalPoints / totalCredits;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Welcome!"+ "\n"+ "Enter your name: " );
        String name = input.nextLine();

        System.out.print("Enter your ID: ");
        String collegeId = input.nextLine();

        while (collegeId.length() != 8){
            System.out.print("Invalid ID! ID should contain 8 characters : ");
            collegeId = input.nextLine();
        }


        Student student = new Student(name, collegeId);

        ArrayList<Course> allCourses = new ArrayList<>();

        HashMap<String, Double> gradeMap = new HashMap<>();
        gradeMap.put("A+", 4.0);
        gradeMap.put("A", 3.7);
        gradeMap.put("A-", 3.4);
        gradeMap.put("B+", 3.2);
        gradeMap.put("B", 3.0);
        gradeMap.put("B-", 2.8);
        gradeMap.put("C+", 2.6);
        gradeMap.put("C", 2.4);
        gradeMap.put("C-", 2.2);
        gradeMap.put("D+", 2.0);
        gradeMap.put("D", 1.5);
        gradeMap.put("D-", 1.0);
        gradeMap.put("F", 0.0);

        int choice;

        do {
            System.out.println("\n====== MENU ======");
            System.out.println("1- Add Course");
            System.out.println("2- Exit");
            System.out.print("Choose: ");

            choice = input.nextInt();
            input.nextLine();

            switch(choice) {

                case 1:
                    //Course name
                    System.out.print("Enter course name: ");
                    String courseName = input.nextLine();

                    //Credit hours
                    int creditHours;
                    while (true) {
                        System.out.print("Enter credit hours: ");
                        String inputStr = input.nextLine();

                        try {
                            creditHours = Integer.parseInt(inputStr);

                            if (creditHours < 0 || creditHours > 3) {
                                System.out.println("Credit hours must be between 0 and 3.");
                            } else {
                                break;
                            }

                        } catch (NumberFormatException e) {
                            System.out.println("Invalid input! Please enter a valid integer.");
                        }
                    }

                    //Grade
                    System.out.print("Enter letter grade: ");

                    String letterGrade = input.nextLine().toUpperCase();

                    if (letterGrade.charAt(0) =='+' || letterGrade.charAt(0) == '-') {
                        letterGrade = "" + letterGrade.charAt(1) + letterGrade.charAt(0);
                    }

                    while(!gradeMap.containsKey(letterGrade)) {
                        System.out.println("Invalid grade! Enter again:");
                        letterGrade = input.nextLine().toUpperCase();


                        if (letterGrade.charAt(0) =='+' || letterGrade.charAt(0) == '-') {
                            letterGrade = "" + letterGrade.charAt(1) + letterGrade.charAt(0);
                        }
                    }


                    double gradePoint = gradeMap.get(letterGrade);

                    Course course = new Course(courseName, creditHours, gradePoint);
                    allCourses.add(course);

                    double GPA = calculateGPA(allCourses);

                    System.out.printf("GPA: %.2f\n", GPA);

                    break;

                case 2:
                    System.out.println("Exiting system...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while(choice != 2);

        input.close();
    }
}