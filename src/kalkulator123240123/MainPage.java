/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kalkulator123240123;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
/**
 *
 * @author LENOVO
 */
public class MainPage extends JFrame {
    JTextField inPanjang, inLebar, inTinggi;
    JLabel hasilLuasPersegi, hasilKelilingPersegi, hasilVolumeBalok, hasilLuasPermukaanBalok;
    JButton btnHitung, btnReset;
    
    public MainPage(String call, String username) {
        setTitle("Halaman Main");
        setSize(500, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        
        JPanel header = new JPanel(new GridLayout(2, 1));
        header.setBorder(BorderFactory.createEmptyBorder(15, 20, 10, 20));
        JLabel welcome = new JLabel("Welcome, " + call + " " + username);
        welcome.setFont(new Font("Arial", Font.BOLD, 20));
        JLabel instruksi = new JLabel("Tuliskan Panjang, Tinggi, Dan Lebar Balok yang ingin dihitung pada kolom dibawah!!");
        header.add(welcome);
        header.add(instruksi);
        
        JPanel tengah = new JPanel();
        tengah.setLayout(new BoxLayout(tengah, BoxLayout.Y_AXIS));
        tengah.setBorder(BorderFactory.createEmptyBorder(0, 20, 20, 20));
        
        JPanel input = new JPanel(new GridLayout(3, 2, 10, 15));
        input.add(new JLabel("Panjang"));
            inPanjang = new JTextField();
                input.add(inPanjang);
        input.add(new JLabel("Lebar"));
            inLebar = new JTextField();
                input.add(inLebar);
        input.add(new JLabel("Tinggi"));
            inTinggi = new JTextField();
                input.add(inTinggi);
                
        JPanel tombol = new JPanel(new GridLayout(2, 1, 10, 10));
        tombol.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        btnHitung = new JButton("Hitung");
        btnReset = new JButton("Reset");
        tombol.add(btnHitung);
        tombol.add(btnReset);
        
        JPanel PhasilAkhir = new JPanel(new GridLayout(5, 2, 10, 10));
        JLabel Lhasil = new JLabel("Hasil", SwingConstants.CENTER);
        PhasilAkhir.add(new JLabel(""));
        PhasilAkhir.add(Lhasil);
        
        PhasilAkhir.add(new JLabel("Luas Persegi"));
            hasilLuasPersegi = new JLabel("[Hasil Berupa Angka]");
                PhasilAkhir.add(hasilLuasPersegi);
        
        PhasilAkhir.add(new JLabel("Keliling Persegi"));
            hasilKelilingPersegi = new JLabel("[Hasil Berupa Angka]");
                PhasilAkhir.add(hasilKelilingPersegi);
        
        PhasilAkhir.add(new JLabel("Volume Balok"));
            hasilVolumeBalok = new JLabel("[Hasil Berupa Angka]");
                PhasilAkhir.add(hasilVolumeBalok);
        
        PhasilAkhir.add(new JLabel("Luas Permukaan Balok"));
            hasilLuasPermukaanBalok = new JLabel("[Hasil Berupa Angka]");
                PhasilAkhir.add(hasilLuasPermukaanBalok);
                
        tengah.add(input);
        tengah.add(tombol);
        tengah.add(PhasilAkhir);
        
        add(header, BorderLayout.NORTH);
        add(tengah, BorderLayout.CENTER);
        
        btnHitung.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    double panjang = Double.parseDouble(inPanjang.getText());
                    double lebar = Double.parseDouble(inLebar.getText());
                    double tinggi = Double.parseDouble(inTinggi.getText());
                    
                    RumusHitung Kalkulator = new RumusHitung();
                    hasilLuasPersegi.setText(String.valueOf(Kalkulator.luasPersegiPanjang(panjang, lebar)));
                    hasilKelilingPersegi.setText(String.valueOf(Kalkulator.kelilingPersegiPanjang(panjang, lebar)));
                    hasilVolumeBalok.setText(String.valueOf(Kalkulator.volumeBalok(tinggi, panjang, lebar)));
                    hasilLuasPermukaanBalok.setText(String.valueOf(Kalkulator.luasPermukaan(tinggi, panjang, lebar)));
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Masukkan angka yang valid", "ERROR", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        
        btnReset.addActionListener(new ActionListener() {
           @Override
           public void actionPerformed(ActionEvent e) {
               inPanjang.setText("");
               inLebar.setText("");
               inTinggi.setText("");
               
               hasilLuasPersegi.setText("[Hasil berupa angka]");
               hasilKelilingPersegi.setText("[Hasil berupa angka]");
               hasilVolumeBalok.setText("[Hasil berupa angka]");
               hasilLuasPermukaanBalok.setText("[Hasil berupa angka]");
           } 
        });
    }
}
