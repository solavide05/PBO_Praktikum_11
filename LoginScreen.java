import java.awt.*;
import javax.swing.*;

public class LoginScreen {

    public static void main(String[] args) {

        // Membuat JFrame
        JFrame frame = new JFrame("Sistem Login Rahasia");
        frame.setSize(350, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Membuat Panel dengan GridLayout
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 2));

        // Komponen Username
        JLabel lblUsername = new JLabel("Username:");
        JTextField txtUsername = new JTextField();

        // Komponen Password
        JLabel lblPassword = new JLabel("Password:");
        JTextField txtPassword = new JTextField();

        // Label kosong
        JLabel kosong = new JLabel("");

        // Tombol Login
        JButton btnLogin = new JButton("Login");

        // Menambahkan komponen ke panel
        panel.add(lblUsername);
        panel.add(txtUsername);

        panel.add(lblPassword);
        panel.add(txtPassword);

        panel.add(kosong);
        panel.add(btnLogin);

        // Event Listener menggunakan Lambda
        btnLogin.addActionListener(e -> {

            // Mengambil input dari TextField
            String username = txtUsername.getText();
            String password = txtPassword.getText();

            // Logika IF-ELSE untuk memeriksa apakah username dan password benar
            if (username.equals("sola vide") && password.equals("050527")) {

                JOptionPane.showMessageDialog(frame,
                        "Login Berhasil! Selamat Datang!");

            } else {

                JOptionPane.showMessageDialog(frame,
                        "Login Gagal! Periksa kembali data Anda!");

            }

        });

        // Menampilkan panel ke frame
        frame.add(panel);

        // Menampilkan frame di tengah layar
        frame.setLocationRelativeTo(null);

        // Menampilkan JFrame
        frame.setVisible(true);
    }
}