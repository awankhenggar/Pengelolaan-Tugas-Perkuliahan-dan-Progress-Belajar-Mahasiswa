/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package tugas.perkuliahan;

/**
 *
 * @author Administrator
 */
import java.util.List;

public interface DAOInterface<T> {
    boolean insert(T data);
    boolean update(T data);
    boolean delete(int id);
    List<T> getAll();
}

