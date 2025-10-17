// AffineCipher.java
import java.util.*;

public class AffineCipher {
    // Sanitize: keep only A-Z, uppercase
    public static String sanitize(String s) {
        if (s == null) return "";
        StringBuilder sb = new StringBuilder();
        for (char c : s.toCharArray()) {
            if (Character.isLetter(c)) sb.append(Character.toUpperCase(c));
        }
        return sb.toString();
    }

    public static int gcd(int a, int b) {
        a = Math.abs(a);
        b = Math.abs(b);
        while (b != 0) {
            int t = a % b;
            a = b;
            b = t;
        }
        return a;
    }

    // Extended Euclidean algorithm to compute modular inverse of a mod m
    // Returns inverse in [0, m-1] or -1 if none
    public static int modInverse(int a, int m) {
        a = ((a % m) + m) % m;
        if (gcd(a, m) != 1) return -1;
        int m0 = m;
        int x0 = 0, x1 = 1;
        int aa = a, mm = m;
        while (aa > 1) {
            int q = aa / mm;
            int t = mm;
            mm = aa % mm;
            aa = t;
            t = x0;
            x0 = x1 - q * x0;
            x1 = t;
            if (mm == 0) break;
        }
        int inv = x1;
        inv %= m0;
        if (inv < 0) inv += m0;
        return inv;
    }

    public static String encrypt(String plain, int a, int b) {
        String s = sanitize(plain);
        StringBuilder out = new StringBuilder();
        a = ((a % 26) + 26) % 26;
        b = ((b % 26) + 26) % 26;
        for (char ch : s.toCharArray()) {
            int x = ch - 'A';
            int y = (a * x + b) % 26;
            if (y < 0) y += 26;
            out.append((char)('A' + y));
        }
        return out.toString();
    }

    public static String decrypt(String cipher, int a, int b) {
        String s = sanitize(cipher);
        int inv = modInverse(a, 26);
        if (inv == -1) return null;
        StringBuilder out = new StringBuilder();
        b = ((b % 26) + 26) % 26;
        for (char ch : s.toCharArray()) {
            int y = ch - 'A';
            int x = (inv * (y - b)) % 26;
            if (x < 0) x += 26;
            out.append((char)('A' + x));
        }
        return out.toString();
    }

    // Helper to validate "a,b" key string and return normalized a,b or null
    public static int[] parseKey(String key) {
        if (key == null) return null;
        String t = key.trim();
        if (t.isEmpty()) return null;
        String[] parts = t.split(",");
        if (parts.length != 2) return null;
        try {
            int a = Integer.parseInt(parts[0].trim());
            int b = Integer.parseInt(parts[1].trim());
            a = ((a % 26) + 26) % 26;
            b = ((b % 26) + 26) % 26;
            return new int[]{a, b};
        } catch (NumberFormatException ex) {
            return null;
        }
    }
}
