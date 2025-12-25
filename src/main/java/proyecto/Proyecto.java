/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package proyecto;

import proyecto.singleresponsibility.StudentCsvExporter;
import proyecto.singleresponsibility.StudentRepository;

/**
 *
 * @author Acer
 */
public class Proyecto {

    public static void main(String[] args) {

      
        StudentRepository repository = new StudentRepository();

        
        StudentCsvExporter exporter = new StudentCsvExporter();

        
        exporter.export(repository.getAll());

        System.out.println("Archivo Students.csv generado correctamente");
    }
}
