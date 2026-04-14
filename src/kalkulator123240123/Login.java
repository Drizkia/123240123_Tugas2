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
public class Login extends JFrame{
    JTextField inUsername;
    JPasswordField inPassword;
    JRadioButton Laki, Perempuan;
    JButton btnLogin;
    
    public Login() {
        setTitle("Halaman Lgoin");
        setSize(400, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        
        JPanel header = new JPanel();
        header.setLayout(new GridLayout(2, 1));
        header.setBorder(BorderFactory.createEmptyBorder(20, 20, 0, 20));
        
        JLabel title = new JLabel("======= WELCOME =======");
        title.setFont(new Font("Arial", Font.BOLD, 24));
        JLabel subtitle = new JLabel("Silahkan Login terlebih dahulu untuk melanjutkan");
        
        header.add(title);
        header.add(subtitle);
        
        JPanel form = new JPanel();
        form.setLayout(new GridLayout(7, 1, 0, 5));
        form.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        
        form.add(new JLabel("Username"));
            inUsername = new JTextField();
        form.add(inUsername);
        
        form.add(new JLabel("Password"));
            inPassword = new JPasswordField();
        form.add(inPassword);
        
        form.add(new JLabel("Jenis Kelamin"));
            JPanel gender = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
                Laki = new JRadioButton("Laki Laki");
                Perempuan = new JRadioButton("Perempuan");
        
        ButtonGroup groupGender = new ButtonGroup();
        groupGender.add(Laki);
        groupGender.add(Perempuan);
        Laki.setSelected(true);
        
        gender.add(Laki);
        gender.add(Box.createRigidArea(new Dimension(50, 0)));
        gender.add(Perempuan);
        form.add(gender);
        
        JPanel button = new JPanel(new FlowLayout(FlowLayout.CENTER));
        button.setBorder(BorderFactory.createEmptyBorder(0, 20, 20, 20));
        btnLogin = new JButton("Login");
        btnLogin.setPreferredSize(new Dimension(340, 35));
        button.add(btnLogin);
        
        add(header, BorderLayout.NORTH);
        add(form, BorderLayout.CENTER);
        add(button, BorderLayout.SOUTH);
        
        btnLogin.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String usn = inUsername.getText();
                String pw = new String(inPassword.getPassword());
                
                if(pw.isEmpty() || usn.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Username atau Password tidak boleh kosong ", "Error", JOptionPane.ERROR_MESSAGE);
                } else {
                    String call = Laki.isSelected() ? "Mr." : "Mrs.";
                    System.out.println("Login Berhasil " + call + " " + usn);
                    MainPage frame = new MainPage(call, usn);
                    frame.setVisible(true);
                    dispose();
                }
            }
        });
    }
}
