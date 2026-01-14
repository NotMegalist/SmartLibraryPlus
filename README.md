# NESNEYE DAYALI PROGRAMLAMA-II FİNAL PROJE ÖDEVİ
# SmartLibraryPlus - ORM Tabanlı Kütüphane Otomasyon Sistemi

Bu proje, Piri Reis Üniversitesi Bilgisayar Programcılığı bölümü Nesneye Dayalı Programlama-II dersi final ödevi kapsamında geliştirilmiştir.

## ÖĞRENCİ BİLGİLERİ
* **Ad Soyad:** Ahmet Sarp Kaya
* **Öğrenci Numarası:** 20249198017
* **Bölüm:** Bilgisayar Programcılığı
* **Ders Yürütücüsü:** Emrah SARIÇİÇEK

## PROJENİN AMACI
Bu projenin temel amacı, Java programlama dili kullanılarak Nesneye Yönelik Programlama (OOP) prensiplerinin, Hibernate ORM (Object Relational Mapping) teknolojisinin ve veritabanı CRUD operasyonlarının uygulamalı olarak gösterilmesidir. Proje, JDBC kodları yazılmadan, tamamen Hibernate altyapısı ve Entity-Relationship yapısı üzerine kurulmuştur.

## TEKNİK GEREKSİNİMLER VE KULLANILAN TEKNOLOJİLER
Proje geliştirme sürecinde aşağıdaki teknoloji ve araçlar kullanılmıştır:

* **Programlama Dili:** Java (JDK 17)
* **ORM Aracı:** Hibernate Core 6.2.7
* **Veritabanı:** SQLite (JDBC Driver 3.42.0.0)
* **Bağımlılık Yönetimi:** Apache Maven
* **IDE:** IntelliJ IDEA

## PROJE MİMARİSİ VE SINIF YAPISI
Proje, katmanlı mimari prensiplerine uygun olarak aşağıdaki paket yapısında geliştirilmiştir:

1. **entity:** Veritabanı tablolarına karşılık gelen kalıcı sınıflar.
    * `Book`: Kitap bilgilerini tutar (OneToOne ilişki).
    * `Student`: Öğrenci bilgilerini tutar (OneToMany ilişki).
    * `Loan`: Ödünç alma işlemlerini takip eder.
2. **dao (Data Access Object):** Veritabanı erişim ve işlem sınıfları.
    * `BookDao`, `StudentDao`, `LoanDao`: İlgili entity'ler için CRUD (Ekleme, Okuma, Güncelleme, Silme) işlemlerini gerçekleştirir.
3. **util:** Yardımcı araçlar.
    * `HibernateUtil`: SessionFactory yapılandırmasını ve veritabanı bağlantı yönetimini sağlar.
4. **app:** Uygulama giriş noktası.
    * `Main`: Kullanıcıya konsol tabanlı bir menü sunar ve işlemleri yönetir.

## VERİTABANI İLİŞKİLERİ
Projede aşağıdaki Entity ilişkileri kurulmuştur:
* **Student - Loan:** OneToMany (Bir öğrencinin birden fazla ödünç kaydı olabilir).
* **Loan - Book:** OneToOne (Her ödünç işlemi tek bir kitaba aittir).

## KURULUM VE ÇALIŞTIRMA ADIMLARI
1. Proje dosyaları bilgisayara indirilir.
2. Maven bağımlılıklarının yüklenmesi için proje güncellenir (`mvn clean install` veya IDE üzerinden Reload Maven Project).
3. `src/main/java/app/Main.java` sınıfı çalıştırılır.
4. Uygulama ilk kez çalıştırıldığında `smartlibrary.db` veritabanı dosyası Hibernate tarafından proje ana dizininde otomatik olarak oluşturulur.
5. Konsol menüsü üzerinden kitap ekleme, öğrenci ekleme ve ödünç verme işlemleri gerçekleştirilebilir.

## UYGULAMA MENÜSÜ
Uygulama çalıştırıldığında kullanıcıya sunulan fonksiyonlar:
1. Kitap Ekle
2. Kitapları Listele
3. Öğrenci Ekle
4. Öğrencileri Listele
5. Kitap Ödünç Ver
6. Ödünç Listesini Görüntüle
7. Kitap Geri Teslim Al
0. Çıkış