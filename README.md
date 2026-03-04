# 🧾 Java KDV ve Fatura Hesaplayıcı

Bu proje, bir ürünün birim fiyatı ve adedi üzerinden toplam tutarı, uygulanan KDV miktarını ve genel toplamı hesaplayan temel bir faturalandırma simülasyonudur.

## 📋 Özellikler

* **Dinamik Veri Girişi:** `Scanner` sınıfı kullanılarak kullanıcıdan ürün adı, adet ve fiyat bilgisi alınır.
* **Otomatik Hesaplama:** %18 KDV oranı üzerinden ara toplam ve vergi tutarı hesaplanır.
* **Hafıza Yönetimi:** Giriş akışı (`Scanner`) işlem sonunda güvenli bir şekilde kapatılır.
* **Paket Yapısı:** Kod, `com.bilalpolat.javalearning` paketi altında düzenlenmiştir.

## 🚀 Çalıştırma Talimatları

1. Java projenizi oluşturun.
2. `Main.java` dosyasını `src/com/bilalpolat/javalearning/` klasör yapısına uygun şekilde yerleştirin.
3. Terminalden derlemek için:
   ```bash
   javac com/bilalpolat/javalearning/Main.java
   
