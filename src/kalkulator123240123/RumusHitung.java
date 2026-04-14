/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kalkulator123240123;

/**
 *
 * @author LENOVO
 */
public class RumusHitung {
    public double luasPersegiPanjang(double panjang, double lebar) {
        double luasPersegi = panjang * lebar;
        return luasPersegi;
    }
    
    public double kelilingPersegiPanjang(double panjang, double lebar) {
        double kelilingPersegi = 2 * (panjang * lebar);
        return kelilingPersegi;
    }
    
    public double volumeBalok(double tinggi, double panjang, double lebar) {
        double volumeBalok = (panjang * lebar) * tinggi;
        return volumeBalok;
    }
    
    public double luasPermukaan(double tinggi, double panjang, double lebar) {
        double luasPermukaan = 2 * ((panjang * lebar) + (panjang * tinggi) + (lebar * tinggi));
        return luasPermukaan;
    }
}
