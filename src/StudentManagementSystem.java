import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Student class to encapsulate student data and behavior
class Student {
    private String name;
    private List<Double> scores;
    private List<String> subjects;

    public Student(String name, List<String> subjects) {
        this.name = name;
        this.subjects = new ArrayList<>(subjects);
        this.scores = new ArrayList<>();
        // Initialize all scores to 0.0
        for (int i = 0; i < subjects.size(); i++) {
            scores.add(0.0);
        }
    }

    public String getName() {
        return name;
    }

    public void updateScore(String subject, double newScore) {
        int index = subjects.indexOf(subject);
        if (index != -1) {
            scores.set(index, newScore);
        }
    }

    public double getScore(String subject) {
        int index = subjects.indexOf(subject);
        return index != -1 ? scores.get(index) : 0.0;
    }

    public List<String> getSubjects() {
        return new ArrayList<>(subjects);
    }

    public double calculateAverage() {
        if (scores.isEmpty()) return 0.0;

        double sum = 0.0;
        for (double score : scores) {
            sum += score;
        }
        return sum / scores.size();
    }

    public void addSubject(String subject) {
        if (!subjects.contains(subject)) {
            subjects.add(subject);
            scores.add(0.0);
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Name: ").append(name);
        for (int i = 0; i < subjects.size(); i++) {
            sb.append(" ").append(subjects.get(i)).append(": ").append(scores.get(i));
        }
        return sb.toString();
    }
}

// Main application class
public class StudentManagementSystem {
    private List<Student> students;
    private List<String> subjects;
    private Scanner scanner;

    public StudentManagementSystem() {
        scanner = new Scanner(System.in);
        subjects = new ArrayList<>();
        students = new ArrayList<>();

        // Initialize default subjects
        subjects.add("Programming");
        subjects.add("DataBase");
        subjects.add("Language");

        // Initialize default students with their scores
        initializeDefaultData();
    }

    private void initializeDefaultData() {
        // Create default students
        String[] names = {"Gery", "Joel", "Carmen", "Lia", "Phill"};
        double[][] scores = {
                {67.0, 70.0, 69.0},  // Gery
                {80.0, 85.0, 85.0},  // Joel
                {90.5, 65.5, 95.5},  // Carmen
                {75.3, 75.3, 85.3},  // Lia
                {70.0, 80.0, 74.0}   // Phill
        };

        for (int i = 0; i < names.length; i++) {
            Student student = new Student(names[i], subjects);
            for (int j = 0; j < subjects.size(); j++) {
                student.updateScore(subjects.get(j), scores[i][j]);
            }
            students.add(student);
        }
    }

    public void run() {
        int option = 0;

        while (option != 6) {
            displayMenu();
            option = getIntInput("Choose option: ");

            switch (option) {
                case 1:
                    addNewStudent();
                    break;
                case 2:
                    listStudents();
                    break;
                case 3:
                    addSubject();
                    break;
                case 4:
                    editScores();
                    break;
                case 5:
                    viewStudent();
                    break;
                case 6:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }

        scanner.close();
    }

    private void displayMenu() {
        System.out.println("1. New student");
        System.out.println("2. List students");
        System.out.println("3. Add subject");
        System.out.println("4. Edit scores");
        System.out.println("5. View student");
        System.out.println("6. Exit");
    }

    private void addNewStudent() {
        System.out.print("Insert name: ");
        String name = scanner.nextLine();

        Student newStudent = new Student(name, subjects);
        students.add(newStudent);

        System.out.println("Student " + name + " added successfully.");
    }

    private void listStudents() {
        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        for (Student student : students) {
            System.out.println(student);
        }
    }

    private void addSubject() {
        System.out.print("Subject name: ");
        String newSubject = scanner.nextLine();

        if (subjects.contains(newSubject)) {
            System.out.println("Subject already exists.");
            return;
        }

        subjects.add(newSubject);

        // Add the new subject to all existing students with default score 0.0
        for (Student student : students) {
            student.addSubject(newSubject);
        }

        System.out.println("Subject " + newSubject + " added successfully.");
    }

    private void editScores() {
        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        int studentIndex = getStudentIndex();
        Student student = students.get(studentIndex);

        System.out.println(student.getName());

        for (String subject : subjects) {
            double currentScore = student.getScore(subject);
            System.out.println(subject + " Current score: " + currentScore);

            double newScore = getDoubleInput("New score: ");
            student.updateScore(subject, newScore);
        }

        System.out.println("Scores updated successfully.");
    }

    private void viewStudent() {
        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        int studentIndex = getStudentIndex();
        Student student = students.get(studentIndex);

        System.out.println(student.getName());
        for (String subject : subjects) {
            System.out.println(subject + ": " + student.getScore(subject));
        }

        System.out.println("Average: " + student.calculateAverage());
    }

    private int getStudentIndex() {
        int studentIndex = -1;
        while (studentIndex < 0 || studentIndex >= students.size()) {
            studentIndex = getIntInput("Select student index: ");
            if (studentIndex < 0 || studentIndex >= students.size()) {
                System.out.println("Invalid student index. Please try again.");
            }
        }
        return studentIndex;
    }

    private int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }

    private double getDoubleInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }

    public static void main(String[] args) {
        StudentManagementSystem system = new StudentManagementSystem();
        system.run();
    }
}