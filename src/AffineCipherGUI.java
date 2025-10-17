// AffineCipherGUI.java
import javax.swing.*;

public class AffineCipherGUI extends JFrame {
    public AffineCipherGUI() {
        super("BYM468 - Doğrusal (Affine) Şifreleme - OOP Kanka");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 650);
        setLocationRelativeTo(null);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Şifreleme", new EncryptPanel());
        tabs.addTab("De-Şifreleme", new DecryptPanel());
        tabs.addTab("Şifre Kırma", new CrackPanel());

        add(tabs);
    }
}
