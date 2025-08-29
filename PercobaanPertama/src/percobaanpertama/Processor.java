/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package percobaanpertama;

/**
 *
 * @author lenov
 */
public class Processor {
    public String merk;
    public double cache;
    public double clock;

    public Processor() {
    }

    public Processor(String me, double ca, double cl) {
        this.merk = me;
        this.cache = ca;
        this.clock = cl;
    }

    public void tampilData() {
        System.out.println("== Data Processor ==");
        System.out.println("Merk   : " + merk);
        System.out.println("Cache  : " + cache + " MB");
        System.out.println("Clock  : " + clock + " GHz");
    }
}