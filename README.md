🎯 BYM468 – Doğrusal (Affine) Şifreleme Uygulaması

Bu proje, Affine Cipher (Doğrusal Şifreleme Algoritması) için Java Swing kullanılarak geliştirilmiş bir masaüstü arayüz uygulamasıdır. Kullanıcılar üç ana işlem gerçekleştirebilir:

✅ Şifreleme (Encryption)
✅ De-Şifreleme (Decryption)
✅ Şifre Kırma (Brute-Force Attack)

Uygulama, BYM468 Kriptografi dersi ödev gereksinimlerine uygun olarak geliştirilmiştir.

🧩 Özellikler

Kullanıcıdan düz metin ve (a,b) formatında anahtar alır

Anahtar doğrulaması (gcd(a,26) = 1) yapılır

Şifreli metni üretir ve gösterir

Deşifre işlemiyle orijinal metni geri getirir

Şifre kırma modunda tüm geçerli (a,b) kombinasyonları denenir

Boşluk ve noktalama işaretleri dikkate alınmaz, yalnızca İngilizce alfabe kullanılır

⚙️ Kullanım
🔹 Derleme
javac *.java

🔹 Çalıştırma
java Main


Tüm .java dosyalarının aynı klasörde bulunması yeterlidir.

👨‍💻 Sınıf Yapısı

Main.java → Uygulamayı başlatır

AffineCipherGUI.java → Ana pencere ve sekmeler

EncryptPanel.java → Şifreleme sekmesi

DecryptPanel.java → De-şifreleme sekmesi

CrackPanel.java → Şifre kırma sekmesi

AffineCipher.java → Tüm kriptografik işlemler

📌 Notlar

a değeri 26 ile aralarında asal olmalıdır

Harfler otomatik olarak büyük harfe çevrilir

b değeri 0–25 arasında normalize edilir

Kullanıcıya hata mesajları GUI üzerinden gösterilir

🇬🇧 Project Description (English)
🎯 BYM468 – Affine Cipher Desktop Application

This is a Java Swing-based desktop application developed for the Affine Cipher. It includes three main functionalities:

✅ Encryption
✅ Decryption
✅ Brute-Force Key Cracking

The application is designed according to the requirements of the BYM468 Cryptography course assignment.

🧩 Features

Accepts plaintext and key in the form (a,b)

Validates the key (gcd(a,26) = 1)

Generates and displays encrypted text

Decrypts ciphertext back to plaintext

Tries all valid (a,b) pairs for cracking

Ignores spaces and punctuation, uses only English alphabet letters

⚙️ Usage
🔹 Compile
javac *.java

🔹 Run
java Main


Make sure all .java files are in the same folder.

👨‍💻 Class Structure

Main.java → Starts the application

AffineCipherGUI.java → Main window & tabbed interface

EncryptPanel.java → Encryption tab

DecryptPanel.java → Decryption tab

CrackPanel.java → Key cracking tab

AffineCipher.java → Core cryptographic methods

📌 Notes

The value of a must be coprime with 26

Input is automatically converted to uppercase

The value of b is normalized to 0–25

Errors and warnings are shown via GUI dialogs
