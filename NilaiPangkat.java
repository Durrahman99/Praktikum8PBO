/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Abdurrahman
 */
public class NilaiPangkat {
    public static void main(String[] args) {

        int angka = 3;
        int pangkat = 5;
        int hasil = 1;

        for (int i = 1; i <= pangkat; i++) {
            hasil *= angka;
        }

        System.out.println(angka + "^" + pangkat + " = " + hasil);
    }
    
}
