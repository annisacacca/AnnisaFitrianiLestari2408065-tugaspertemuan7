/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.stopwatch;

/**
 *
 * @author ANNISA F L
 */
import java.util.Random;

public class Main {
    public static void main(String[] args) {

        int n = 100000;
        int[] data = new int[n];
        Random rand = new Random();

        // isi array dengan angka random
        for (int i = 0; i < n; i++) {
            data[i] = rand.nextInt(100000);
        }

        // buat object stopwatch
        StopWatch sw = new StopWatch();

        // mulai waktu
        sw.start();

        // selection sort
        for (int i = 0; i < data.length - 1; i++) {
            int minIndex = i;

            for (int j = i + 1; j < data.length; j++) {
                if (data[j] < data[minIndex]) {
                    minIndex = j;
                }
            }

            // tukar
            int temp = data[i];
            data[i] = data[minIndex];
            data[minIndex] = temp;
        }

        // stop waktu
        sw.stop();

        // tampilkan hasil
        System.out.println("Waktu eksekusi selection sort: " 
                           + sw.getElapsedTime() + " milidetik");
    }
}