/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Abdurrahman
 */
public class BarisAngka {
    public static void tampilkan(int[] deret) {
        for (int d : deret) {
            System.out.print(d + " ");
        }
    }

    public static void main(String[] args) {

        int[] angka = {6, 12, 24, 48, 96};

        tampilkan(angka);
    }
   
}
