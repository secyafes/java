# 1. Gün

### Öğrenmeniz gereken kelimeler:

| Anahtar Kelime | Ne İşe Yarar? | Örnek |
| :--- | :--- | :--- |
| **public** | Her yerden (tüm paket ve sınıflardan) erişilebilir. | `public String ad = "Yafes";` |
| **private** | Sadece tanımlandığı sınıfın içinden erişilebilir. | `private int sifre = 1234;` |
| **protected** | Aynı paket içinden ve alt sınıflardan erişilebilir. | `protected double bakiye = 500.0;` |
| **static** | Nesneye değil, doğrudan sınıfa aittir; nesne üretmeden erişilir. | `public static int sayac = 0;` |
| **final** | Değişkense değeri değişmez; sınıfsa miras alınamaz; metotsa ezilemez. | `final double PI = 3.14;` |
| **void** | Metodun geriye bir değer döndürmeyeceğini belirtir. | `public void selamVer() { ... }` |
| **new** | Bir sınıftan bellekte yeni bir nesne oluşturur. | `User u = new User();` |
| **this** | İçinde bulunulan mevcut nesneyi (sınıfın kendi alanlarını) gösterir. | `this.ad = ad;` |
| **super** | Üst sınıfın (parent) metotlarına veya yapıcı metoduna erişir. | `super.bilgiYazdir();` |
| **class** | Nesnelerin şablonunu (sınıfı) tanımlar. | `public class Araba { }` |
| **interface** | Sınıfların uyması gereken metot sözleşmesini tanımlar. | `public interface Odeme { void ode(); }` |
| **implements** | Bir sınıfın bir `interface`i uygulamasını sağlar. | `class KrediKarti implements Odeme { }` |
| **extends** | Bir sınıfın başka bir sınıftan miras (kalıtım) almasını sağlar. | `class Kedi extends Hayvan { }` |
| **abstract** | Doğrudan nesnesi üretilemeyen soyut sınıf veya gövdesiz metot tanımlar. | `abstract class Sekil { abstract void ciz(); }` |
| **record** | Sadece veri taşımak için kullanılan, değiştirilemez kısa sınıf tanımlar. | `public record User(String ad, int yas) {}` |
| **enum** | Sabit ve önceden belirlenmiş değerler kümesi oluşturur. | `enum Durum { AKTIF, PASIF, BEKLEMEDE }` |
| **var** | Yerel değişkenin tipini derleyicinin otomatik çıkarmasını sağlar. | `var mesaj = "Hello Java";` |
| **throws** | Bir metodun fırlatabileceği hataları (exception) imzasında bildirir. | `void dosyaOku() throws IOException { }` |
| **throw** | Kod akışı içinde bilerek bir hata fırlatır. | `throw new IllegalArgumentException("Geçersiz yaş");` |
| **instanceof** | Bir nesnenin belirli bir sınıf veya tipten olup olmadığını kontrol eder. | `if (obj instanceof String) { ... }` |
| **synchronized** | Aynı anda yalnızca tek bir thread'in ilgili metot/bloğa girmesini sağlar. | `public synchronized void artir() { sayac++; }` |
| **volatile** | Değişkenin değerinin tüm thread'ler tarafından her zaman güncel okunmasını sağlar. | `private volatile boolean calisiyor = true;` |