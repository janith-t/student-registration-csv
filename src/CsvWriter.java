import java.io.BufferedWriter;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;
import java.util.Objects;

public final class CsvWriter {

    private CsvWriter() {
    }

    public static void writeCsv(Path file, List<StudentDTO> students) {
        Objects.requireNonNull(file, "file must not be null");
        Objects.requireNonNull(students, "students list must not be null");

        if (students.isEmpty()) {
            System.out.println("No student data to write.");
            return;
        }

        try {
            // Ensure parent directories exist
            if (file.getParent() != null) {
                Files.createDirectories(file.getParent());
            }

            boolean newFile = Files.notExists(file) || Files.size(file) == 0;

            try (BufferedWriter writer = Files.newBufferedWriter(
                    file,
                    StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND)) {

                if (newFile) {
                    writer.write("Student_ID,Student_Name");
                    writer.newLine();
                }

                for (StudentDTO s : students) {
                    writer.write(formatCsvRow(s));
                    writer.newLine();
                }
            }

            System.out.println("Successfully saved " + students.size() + " students to " + file.toAbsolutePath());

        } catch (IOException e) {
            throw new UncheckedIOException("Failed to write CSV to: " + file, e);
        }
    }

    private static String formatCsvRow(StudentDTO s) {
        return escapeCsv(s.getStudentId()) + "," + escapeCsv(s.getStudentName());
    }

    private static String escapeCsv(String value) {
        if (value == null || value.isEmpty()) return "";
        boolean needsQuoting = value.contains(",") || value.contains("\"") || value.contains("\n") || value.contains("\r");
        String escaped = value.replace("\"", "\"\"");
        return needsQuoting ? "\"" + escaped + "\"" : escaped;
    }
}
