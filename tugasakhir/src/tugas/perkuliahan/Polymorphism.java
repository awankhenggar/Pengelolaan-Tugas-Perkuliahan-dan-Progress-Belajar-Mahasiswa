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
public class Polymorphism {
    public static void main(String[] args) {

        BaseEntity obj;

        obj = new CatatanBelajar();
        System.out.println(obj.getInfo());

        obj = new Tugas();
        System.out.println(obj.getInfo());

        obj = new Matakuliah();
        System.out.println(obj.getInfo());
    }
}

