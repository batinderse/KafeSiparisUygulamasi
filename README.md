# Kafe Sipariş ve İndirim Uygulaması

![Java](https://img.shields.io/badge/Java-ED8B00?style=flat&logo=openjdk&logoColor=white)
![CLI](https://img.shields.io/badge/Interface-CLI-blue?style=flat)

Java ile hazırlanmış, terminal üzerinden çalışan; müşteri türüne göre indirim, kupon doğrulama ve KDV hesaplaması yapan kafe sipariş uygulaması.

## Özellikler

- Ürün kodu ile sepete kahve ve içecek ekleme
- Müşteri tipine göre otomatik indirim oranları (Bireysel, Öğrenci, Kurumsal)
- Yüzdelik veya sabit tutarlı kupon uygulama (örnek kuponlar: `INDIRIM20`, `YAZ10`, `KAHVE5`)
- Sepet özeti görüntüleme ve KDV dahil net toplam hesaplama

## Gereksinimler

- JDK (Java Development Kit)

## Derleme ve Çalıştırma

Kaynak kodu depoda `KafeSiparisUygulamasi.java.txt` olarak yer alır (veya `src/KafeSiparisUygulamasi.java` üzerinden derlenebilir). Proje klasöründe:

```bash
javac -d out src/KafeSiparisUygulamasi.java
java -cp out KafeSiparisUygulamasi
```
