// CrackPanel.java
import javax.swing.*;
import java.awt.*;

public class CrackPanel extends JPanel {
    private JTextArea inputArea;
    private JTextArea outputArea;
    public CrackPanel() {
        setLayout(new BorderLayout(8,8));
        setBorder(BorderFactory.createEmptyBorder(8,8,8,8));

        JPanel top = new JPanel(new BorderLayout(4,4));
        inputArea = new JTextArea(6, 50);
        inputArea.setLineWrap(true);
        inputArea.setWrapStyleWord(true);
        top.add(new JLabel("Şifreli metin (girdi):"), BorderLayout.NORTH);
        top.add(new JScrollPane(inputArea), BorderLayout.CENTER);

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton crackBtn = new JButton("Tüm a,b ikililerini dene");
        actions.add(crackBtn);
        top.add(actions, BorderLayout.SOUTH);

        add(top, BorderLayout.NORTH);

        outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setLineWrap(true);
        outputArea.setWrapStyleWord(true);
        add(new JScrollPane(outputArea), BorderLayout.CENTER);

        crackBtn.addActionListener(e -> onCrack());
    }

    private void onCrack() {
        String cipher = inputArea.getText();
        String s = AffineCipher.sanitize(cipher);
        if (s.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Lütfen geçerli bir şifreli metin gir.", "Hata", JOptionPane.ERROR_MESSAGE);
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Not: Sadece gcd(a,26)=1 olan a değerleri ile b=0..25 denenir.\n\n");
        for (int a = 1; a < 26; a++) {
            if (AffineCipher.gcd(a, 26) != 1) continue;
            for (int b = 0; b < 26; b++) {
                String candidate = AffineCipher.decrypt(s, a, b);
                sb.append(String.format("a=%2d, b=%2d -> %s\n", a, b, candidate));
            }
            sb.append("\n");
        }
        outputArea.setText(sb.toString());
        outputArea.setCaretPosition(0);
    }
}
