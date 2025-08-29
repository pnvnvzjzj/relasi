/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package percobaanpertama;

/**
 *
 * @author lenov
 */
public class Laptop {
    public String merk;
    public Processor proc; // relasi: Laptop memiliki (has-a) Processor

    public Laptop() {
    }

    public Laptop(String me, Processor pr) {
        this.merk = me;
        this.proc = pr;
    }

    public void tampilData() {
        System.out.println("== Data Laptop ==");
        System.out.println("Merk   : " + merk);
        // delegasi ke objek Processor yang dimiliki
        if (proc != null) {
            proc.tampilData();
        } else {
            System.out.println("(Processor belum di-set)");
        }
        System.out.println();
    }
}