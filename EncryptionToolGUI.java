import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import javax.swing.*;
import java.awt.*;
import java.util.Base64;

public class EncryptionToolGUI extends JFrame {

    private JTextArea textArea;
    private JTextField keyField;

    public EncryptionToolGUI() {
        setTitle("File Encryption & Decryption Tool - Cyber Security");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // ===== FIXED CYBER BLUE THEME (More Readable) =====
        Color bg = new Color(15, 25, 60);          // lighter navy
        Color panelBg = new Color(20, 35, 70);     // readable contrast
        Color cyberBlue = new Color(0, 170, 255);  // neon blue
        Color textColor = Color.white;

        getContentPane().setBackground(bg);

        textArea = new JTextArea();
        textArea.setBackground(panelBg);
        textArea.setForeground(textColor);
        textArea.setCaretColor(textColor);
        textArea.setBorder(BorderFactory.createLineBorder(cyberBlue, 2));
        add(new JScrollPane(textArea), BorderLayout.CENTER);

        JPanel panel = new JPanel();
        panel.setBackground(bg);
        panel.setLayout(new GridLayout(1, 3, 10, 10));

        keyField = new JTextField();
        keyField.setBackground(panelBg);
        keyField.setForeground(textColor);
        keyField.setCaretColor(textColor);
        keyField.setBorder(
            BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(cyberBlue, 2),
                "Secret Key (16 chars)",
                0, 0,
                new Font("Arial", Font.BOLD, 12),
                cyberBlue
            )
        );
        panel.add(keyField);

        JButton encryptBtn = new JButton("Encrypt");
        JButton decryptBtn = new JButton("Decrypt");

        encryptBtn.setBackground(cyberBlue);
        encryptBtn.setForeground(Color.black);
        decryptBtn.setBackground(cyberBlue);
        decryptBtn.setForeground(Color.black);

        panel.add(encryptBtn);
        panel.add(decryptBtn);

        add(panel, BorderLayout.SOUTH);

        encryptBtn.addActionListener(e -> encryptText());
        decryptBtn.addActionListener(e -> decryptText());
    }

    private void encryptText() {
        try {
            String text = textArea.getText();
            String key = keyField.getText();

            if (key.length() != 16) {
                JOptionPane.showMessageDialog(this, "Key must be 16 characters!");
                return;
            }

            SecretKey secretKey = new SecretKeySpec(key.getBytes(), "AES");
            Cipher cipher = Cipher.getInstance("AES");

            cipher.init(Cipher.ENCRYPT_MODE, secretKey);
            byte[] encrypted = cipher.doFinal(text.getBytes());

            String encryptedText = Base64.getEncoder().encodeToString(encrypted);
            textArea.setText(encryptedText);

            JOptionPane.showMessageDialog(this, "Encryption Successful!");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    private void decryptText() {
        try {
            String encrypted = textArea.getText();
            String key = keyField.getText();

            if (key.length() != 16) {
                JOptionPane.showMessageDialog(this, "Key must be 16 characters!");
                return;
            }

            SecretKey secretKey = new SecretKeySpec(key.getBytes(), "AES");
            Cipher cipher = Cipher.getInstance("AES");

            cipher.init(Cipher.DECRYPT_MODE, secretKey);
            byte[] decodedBytes = Base64.getDecoder().decode(encrypted);
            String decryptedText = new String(cipher.doFinal(decodedBytes));

            textArea.setText(decryptedText);

            JOptionPane.showMessageDialog(this, "Decryption Successful!");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Invalid Key or Encrypted Text!");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new EncryptionToolGUI().setVisible(true));
    }
}
