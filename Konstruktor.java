/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Abdurrahman
 */
public class Konstruktor {
    public static void main(String[] args) {

        int[] nilai = {80, 90, 75, 85};
        int total = 0;

        for (int n : nilai) {
            total += n;
        }

        double rata = (double) total / nilai.length;

        System.out.println("Rata-rata = " + rata);
    }
    
}
