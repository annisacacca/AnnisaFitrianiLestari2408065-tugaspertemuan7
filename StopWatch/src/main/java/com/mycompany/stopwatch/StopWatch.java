/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.stopwatch;

/**
 *
 * @author ANNISA F L
 */
class StopWatch {
    // atribut private (enkapsulasi)
    private long startTime;
    private long endTime;

    // konstruktor tanpa argumen
    public StopWatch() {
        startTime = System.currentTimeMillis();
    }

    // getter
    public long getStartTime() {
        return startTime;
    }

    public long getEndTime() {
        return endTime;
    }

    // method start
    public void start() {
        startTime = System.currentTimeMillis();
    }

    // method stop
    public void stop() {
        endTime = System.currentTimeMillis();
    }

    // menghitung waktu yang berlalu
    public long getElapsedTime() {
        return endTime - startTime;
    }
}