import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class StudentRegistrationExample {

    public static void main(String[] args) {
        List<StudentDTO> studentList = readStudentInput();

        if (studentList.isEmpty()) {
            System.out.println("No students were registered. Exiting...");
            return;
        }

        Path file = Paths.get("students.csv");
        CsvWriter.writeCsv(file, studentList);
        System.out.println("Goodbye!");
    }

    private static List<StudentDTO> readStudentInput() {
        List<StudentDTO> students = new ArrayList<>();
        try (Scanner sc = new Scanner(System.in)) {

            System.out.println("\n********** STUDENT REGISTRATION **********");
            System.out.println("(type 'exit' to quit)");
            System.out.println("******************************************\n");

            while (true) {
                System.out.print("Enter Student ID: ");
                String id = sc.nextLine().trim();
                if (id.equalsIgnoreCase("exit")) break;
                if (id.isEmpty()) {
                    System.out.println("ID cannot be empty.");
                    continue;
                }

                System.out.print("Enter Student Name: ");
                String name = sc.nextLine().trim();
                if (name.equalsIgnoreCase("exit")) break;
                if (name.isEmpty()) {
                    System.out.println("Name cannot be empty.");
                    continue;
                }

                students.add(new StudentDTO(id, name));
            }
        }
        return students;
    }
}
