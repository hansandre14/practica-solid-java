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

/**
 *
 * @author Acer
 */
public class StudentRepository {

    private FakeStorage<Student> storage;

    public StudentRepository() {
        storage = new FakeStorage<>();
        initData();
    }

    private void initData() {
        storage.add(new Student(1, "Julio Gonzales", List.of(3.0, 4.5)));
        storage.add(new Student(2, "Mariana Lopera", List.of(4.0, 5.0)));
        storage.add(new Student(3, "José Molina", List.of(2.0, 3.0)));
    }

    public List<Student> getAll() {
        return storage.getAll();
    }
}
