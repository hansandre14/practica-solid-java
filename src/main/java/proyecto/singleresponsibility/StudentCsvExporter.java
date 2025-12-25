/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto.singleresponsibility;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class StudentCsvExporter {

    public void export(List<Student> students) {

        if (students == null || students.isEmpty()) {
            System.out.println("La lista de estudiantes está vacía");
            return;
        }

        StringBuilder sb = new StringBuilder();
        sb.append("Id;Fullname;Grades\n");

        for (Student student : students) {
            sb.append(student.getId()).append(";")
              .append(student.getFullname()).append(";")
              .append(
                  student.getGrades()
                         .stream()
                         .map(String::valueOf)
                         .reduce((a, b) -> a + "|" + b)
                         .orElse("")
              )
              .append("\n");
        }

        try {
            Path ruta = Path.of("Students22.csv");
            Files.write(ruta, sb.toString().getBytes(StandardCharsets.UTF_8));

            System.out.println("Archivo exportado en: " + ruta.toAbsolutePath());

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
