/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto.singleresponsibility;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Acer
 */
public class FakeStorage<T> {

    private List<T> collection;

    public FakeStorage() {
        collection = new ArrayList<>();
    }

    public T add(T item) {
        collection.add(item);
        return item;
    }

    public List<T> getAll() {
        return collection;
    }
}
