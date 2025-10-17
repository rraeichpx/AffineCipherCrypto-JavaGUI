// EncryptPanel.java
import javax.swing.*;
import java.awt.*;

public class EncryptPanel extends JPanel {
    private JTextArea inputArea;
    private JTextField keyField;
    private JTextArea outputArea;

    public EncryptPanel() {
        setLayout(new BorderLayout(8,8));
        JPanel top = new JPanel(new BorderLayout(4,4));
        top.setBorder(BorderFactory.createEmptyBorder(8,8,0,8));

        inputArea = new JTextArea(6, 50);
        inputArea.setLineWrap(true);
        inputArea.setWrapStyleWord(true);
        top.add(new JLabel("Düz metin (İngilizce harfler):"), BorderLayout.NORTH);
        top.add(new JScrollPane(inputArea), BorderLayout.CENTER);

        JPanel keyRow = new JPanel(new FlowLayout(FlowLayout.LEFT));
        keyRow.add(new JLabel("Anahtar (a,b) örn: 5,8  -> a ve b tam sayı:"));
        keyField = new JTextField(10);
        keyRow.add(keyField);
        JButton encryptBtn = new JButton("Şifrele");
        keyRow.add(encryptBtn);

        top.add(keyRow, BorderLayout.SOUTH);
        add(top, BorderLayout.NORTH);

        outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setLineWrap(true);
        outputArea.setWrapStyleWord(true);
        add(new JScrollPane(outputArea), BorderLayout.CENTER);

        encryptBtn.addActionListener(e -> onEncrypt());
    }

    private void onEncrypt() {
        String plain = inputArea.getText();
        int[] ab = AffineCipher.parseKey(keyField.getText());
        if (ab == null) {
            JOptionPane.showMessageDialog(this, "Anahtar hatalı! Lütfen 'a,b' formatında iki tam sayı gir (örn: 5,8).", "Hata", JOptionPane.ERROR_MESSAGE);
            return;
        }
        int a = ab[0], b = ab[1];
        if (AffineCipher.gcd(a, 26) != 1) {
            JOptionPane.showMessageDialog(this, "Anahtar 'a' 26 ile aralarında asal olmalı (gcd(a,26)=1). Uygun bir 'a' seç.", "Anahtar Uygun Değil", JOptionPane.ERROR_MESSAGE);
            return;
        }
        String cipher = AffineCipher.encrypt(plain, a, b);
        outputArea.setText(cipher);
    }
}

