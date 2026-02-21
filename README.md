# DietitianApp

Diyetisyenlik uygulaması - Beslenme ve diyet yönetim sistemi

## 📋 İçindekiler

- [Özellikler](#özellikler)
- [Teknolojiler](#teknolojiler)
- [Kurulum](#kurulum)
- [Proje Mimarisi](#proje-mimarisi)
- [API Dokümantasyonu](#api-dokümantasyonu)
- [Domain Model](#domain-model)
- [Örnek Kullanımlar](#örnek-kullanımlar)
- [CommonCore Entegrasyonu](#commoncore-entegrasyonu)
- [Veritabanı](#veritabanı)
- [Güvenlik](#güvenlik)
- [Monitoring ve Logging](#monitoring-ve-logging)
- [Test](#test)
- [Deployment](#deployment)
- [Troubleshooting](#troubleshooting)
- [Katkıda Bulunma](#katkıda-bulunma)

## ✨ Özellikler

### Temel Özellikler
- ✅ **Danışan Yönetimi**: Danışan kayıt, güncelleme, silme ve arama işlemleri
- ✅ **Besin Veritabanı**: Kapsamlı besin veritabanı ve yönetimi
- ✅ **Günlük Beslenme Takibi**: Günlük öğün ve besin tüketimi kayıtları
- ✅ **Beslenme Planı**: Danışanlara özel beslenme planları oluşturma
- ✅ **Egzersiz Yönetimi**: Egzersiz veritabanı ve planlama
- ✅ **Egzersiz Planı**: Danışanlara özel egzersiz planları
- ✅ **Hedef Yönetimi**: Kilo verme/alma, kas artırma gibi hedefler
- ✅ **Vücut Ölçümü Takibi**: Boy, kilo, bel çevresi gibi ölçümler
- ✅ **Su Tüketimi Takibi**: Günlük su tüketimi kayıtları
- ✅ **Tarif Yönetimi**: Beslenme tarifleri oluşturma ve yönetme
- ✅ **Foto Yönetimi**: Danışan fotoğrafları kaydetme ve yönetme
- ✅ **Not Yönetimi**: Danışanlara özel notlar
- ✅ **Randevu Yönetimi**: Randevu planlama ve takibi
- ✅ **Raporlama**: İlerleme ve beslenme analizi raporları
- ✅ **Bildirimler**: Yaklaşan randevular ve hatırlatmalar

### Teknik Özellikler
- ✅ **CommonCore Entegrasyonu**: Audit, Logging, Monitoring, Security
- ✅ **ManuelAbstractMapper**: Entity-DTO mapping
- ✅ **RESTful API**: Standart REST API tasarımı
- ✅ **Validation**: Spring Validation ile veri doğrulama
- ✅ **Audit Logging**: Tüm değişikliklerin otomatik loglanması
- ✅ **Performance Monitoring**: Performans metrikleri toplama

## 🛠 Teknolojiler

### Backend Framework
- **Spring Boot 3.3.5** - Ana framework
- **Spring Data JPA** - Veritabanı erişim katmanı
- **Spring Validation** - Veri doğrulama
- **Spring Security** - Güvenlik (CommonCore üzerinden)

### Veritabanı
- **H2 Database** - Development için in-memory veritabanı
- **JPA/Hibernate** - ORM

### Kütüphaneler
- **CommonCore 0.0.1-SNAPSHOT** - Audit, Logging, Monitoring, Security
- **ManuelAbstractMapper 1.0.0-SNAPSHOT** - Entity-DTO mapping
- **Lombok** - Boilerplate kod azaltma
- **Spring Boot Actuator** - Monitoring ve health checks

### Development Tools
- **Maven** - Build tool
- **Java 17** - Programlama dili

## 🚀 Kurulum

### Gereksinimler

- **Java 17+** (JDK)
- **Maven 3.6+**
- **Git** (opsiyonel)

### Adımlar

#### 1. Bağımlılıkları Yükleme

Önce CommonCore ve ManuelAbstractMapper'ı local Maven repository'ye yükleyin:

```bash
# CommonCore'u yükle
cd CommonCore
mvn clean install

# ManuelAbstractMapper'ı yükle
cd ../ManuelAbstractMapper
mvn clean install
```

#### 2. Projeyi Çalıştırma

```bash
# DietitianApp dizinine git
cd ../DietitianApp

# Projeyi derle ve çalıştır
mvn clean spring-boot:run
```

Alternatif olarak:

```bash
# Önce derle
mvn clean package

# Sonra çalıştır
java -jar target/DietitianApp-0.0.1-SNAPSHOT.jar
```

#### 3. Uygulamayı Kontrol Etme

Uygulama başarıyla çalıştıktan sonra:

- **API Base URL**: `http://localhost:8080`
- **H2 Console**: `http://localhost:8080/h2-console`
- **Actuator Health**: `http://localhost:8080/actuator/health`
- **Actuator Metrics**: `http://localhost:8080/actuator/metrics`
- **Prometheus Metrics**: `http://localhost:8080/actuator/prometheus`

## 🏗 Proje Mimarisi

### Katmanlı Mimari

Proje **3-katmanlı mimari** (3-Layer Architecture) prensibine göre tasarlanmıştır:

```
┌─────────────────────────────────────┐
│      Controller Layer (REST API)    │
│  - HTTP isteklerini karşılar        │
│  - Request/Response yönetimi        │
│  - Validation                        │
└──────────────┬──────────────────────┘
               │
┌──────────────▼──────────────────────┐
│      Service Layer (Business Logic)  │
│  - İş mantığı                        │
│  - Transaction yönetimi              │
│  - DTO-Entity dönüşümleri            │
└──────────────┬──────────────────────┘
               │
┌──────────────▼──────────────────────┐
│   Repository Layer (Data Access)     │
│  - Veritabanı işlemleri              │
│  - JPA Repository                    │
│  - Query'ler                         │
└─────────────────────────────────────┘
```

### Proje Yapısı

```
DietitianApp/
├── src/
│   ├── main/
│   │   ├── java/com/dietitianapp/
│   │   │   ├── config/              # Konfigürasyon sınıfları
│   │   │   ├── controller/          # REST Controller'lar (12 adet)
│   │   │   │   ├── BesinController.java
│   │   │   │   ├── BildirimController.java
│   │   │   │   ├── DanisanController.java
│   │   │   │   ├── EgzersizController.java
│   │   │   │   ├── FotoController.java
│   │   │   │   ├── GunlukBeslenmeController.java
│   │   │   │   ├── HedefController.java
│   │   │   │   ├── NotController.java
│   │   │   │   ├── RaporlamaController.java
│   │   │   │   ├── SuTuketimiController.java
│   │   │   │   ├── TarifController.java
│   │   │   │   └── VucutOlcumuController.java
│   │   │   ├── domain/              # Entity sınıfları (17 adet)
│   │   │   │   ├── Besin.java
│   │   │   │   ├── BeslenmePlani.java
│   │   │   │   ├── BeslenmePlaniOgun.java
│   │   │   │   ├── Danisan.java
│   │   │   │   ├── Egzersiz.java
│   │   │   │   ├── EgzersizPlani.java
│   │   │   │   ├── EgzersizPlaniDetay.java
│   │   │   │   ├── Foto.java
│   │   │   │   ├── GunlukBeslenme.java
│   │   │   │   ├── GunlukBeslenmeOgun.java
│   │   │   │   ├── Hedef.java
│   │   │   │   ├── Not.java
│   │   │   │   ├── Ogun.java
│   │   │   │   ├── Randevu.java
│   │   │   │   ├── SuTuketimi.java
│   │   │   │   ├── Tarif.java
│   │   │   │   └── VucutOlcumu.java
│   │   │   ├── dto/                 # DTO sınıfları (12 adet)
│   │   │   ├── mapper/              # Entity-DTO mapper'lar (10 adet)
│   │   │   ├── repository/          # Repository interfaces (14 adet)
│   │   │   ├── service/             # Service sınıfları (12 adet)
│   │   │   └── DietitianAppApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       └── java/com/dietitianapp/
└── pom.xml
```

### Design Patterns

- **Repository Pattern**: Veritabanı erişim katmanı
- **Service Layer Pattern**: İş mantığı soyutlaması
- **DTO Pattern**: Entity ve API arasında veri transferi
- **Mapper Pattern**: Entity-DTO dönüşümleri
- **Audit Pattern**: CommonCore ile otomatik audit logging

## 📚 API Dokümantasyonu

### Base URL
```
http://localhost:8080/api
```

### Response Format
Tüm API yanıtları JSON formatındadır. Başarılı yanıtlar için HTTP status kodları:
- `200 OK` - Başarılı GET, PUT işlemleri
- `201 Created` - Başarılı POST işlemleri
- `204 No Content` - Başarılı DELETE işlemleri
- `400 Bad Request` - Geçersiz istek
- `404 Not Found` - Kaynak bulunamadı
- `500 Internal Server Error` - Sunucu hatası

---

### 👥 Danışan Endpoints

#### Tüm Danışanları Listele
```http
GET /api/danisanlar
```

**Response:**
```json
[
  {
    "id": 1,
    "ad": "Ahmet",
    "soyad": "Yılmaz",
    "email": "ahmet@example.com",
    "telefon": "555-1234",
    "dogumTarihi": "1990-01-15",
    "cinsiyet": "ERKEK",
    "boy": 175.0,
    "kilo": 80.0,
    "aktiviteSeviyesi": "ORTA_AKTIF"
  }
]
```

#### ID'ye Göre Danışan Getir
```http
GET /api/danisanlar/{id}
```

**Path Parameters:**
- `id` (Long) - Danışan ID'si

#### Email'e Göre Danışan Getir
```http
GET /api/danisanlar/email/{email}
```

**Path Parameters:**
- `email` (String) - Danışan email adresi

#### Yeni Danışan Oluştur
```http
POST /api/danisanlar
Content-Type: application/json
```

**Request Body:**
```json
{
  "ad": "Ahmet",
  "soyad": "Yılmaz",
  "email": "ahmet@example.com",
  "telefon": "555-1234",
  "dogumTarihi": "1990-01-15",
  "cinsiyet": "ERKEK",
  "boy": 175.0,
  "kilo": 80.0,
  "tibbiGecmis": "Hipertansiyon",
  "alerjiler": "Fındık, ceviz",
  "notlar": "Düzenli takip gerekiyor",
  "aktiviteSeviyesi": "ORTA_AKTIF"
}
```

**Cinsiyet Değerleri:** `ERKEK`, `KADIN`, `DIGER`

**Aktivite Seviyesi Değerleri:** `HAREKETSIZ`, `AZ_AKTIF`, `ORTA_AKTIF`, `COK_AKTIF`, `EKSTRA_AKTIF`

#### Danışan Güncelle
```http
PUT /api/danisanlar/{id}
Content-Type: application/json
```

#### Danışan Sil
```http
DELETE /api/danisanlar/{id}
```

---

### 🍎 Besin Endpoints

#### Tüm Besinleri Listele
```http
GET /api/besinler
```

#### ID'ye Göre Besin Getir
```http
GET /api/besinler/{id}
```

#### Kategoriye Göre Besinleri Listele
```http
GET /api/besinler/kategori/{kategori}
```

**Path Parameters:**
- `kategori` (String) - Besin kategorisi (örn: "Proteinler", "Sebzeler", "Meyveler")

#### İsme Göre Besin Ara
```http
GET /api/besinler/ara?ad={ad}
```

**Query Parameters:**
- `ad` (String) - Aranacak besin adı

#### Yeni Besin Oluştur
```http
POST /api/besinler
Content-Type: application/json
```

**Request Body:**
```json
{
  "ad": "Tavuk Göğsü",
  "kalori": 165.0,
  "protein": 31.0,
  "karbonhidrat": 0.0,
  "yag": 3.6,
  "lif": 0.0,
  "seker": 0.0,
  "sodyum": 74.0,
  "aciklama": "100g pişmiş tavuk göğsü",
  "kategori": "Proteinler"
}
```

**Not:** Tüm besin değerleri 100g başına hesaplanmıştır.

#### Besin Güncelle
```http
PUT /api/besinler/{id}
Content-Type: application/json
```

#### Besin Sil
```http
DELETE /api/besinler/{id}
```

---

### 🍽 Günlük Beslenme Endpoints

#### Danışanın Tüm Günlük Beslenmelerini Getir
```http
GET /api/gunluk-beslenmeler/danisan/{danisanId}
```

#### Belirli Tarihteki Günlük Beslenmeyi Getir
```http
GET /api/gunluk-beslenmeler/danisan/{danisanId}/tarih/{tarih}
```

**Path Parameters:**
- `danisanId` (Long) - Danışan ID'si
- `tarih` (LocalDate) - Tarih (format: YYYY-MM-DD)

#### Günlük Beslenme Kaydet
```http
POST /api/gunluk-beslenmeler
Content-Type: application/json
```

**Request Body:**
```json
{
  "danisanId": 1,
  "tarih": "2024-02-21",
  "ogunler": [
    {
      "ogunId": 1,
      "besinler": [
        {
          "besinId": 1,
          "miktar": 150.0
        }
      ]
    }
  ]
}
```

---

### 🎯 Hedef Endpoints

#### Danışanın Hedeflerini Getir
```http
GET /api/hedefler/danisan/{danisanId}
```

#### Yeni Hedef Oluştur
```http
POST /api/hedefler
Content-Type: application/json
```

**Request Body:**
```json
{
  "danisanId": 1,
  "baslik": "Kilo Verme Hedefi",
  "aciklama": "3 ay içinde 10 kg vermek",
  "tip": "KILO_VERME",
  "baslangicDegeri": 80.0,
  "hedefDegeri": 70.0,
  "baslangicTarihi": "2024-01-01",
  "hedefTarihi": "2024-04-01",
  "birim": "kg"
}
```

**Hedef Tipleri:** `KILO_VERME`, `KILO_ALMA`, `KAS_ARTIRMA`, `YAG_AZALTMA`, `BEL_CEVRESI_AZALTMA`, `DIGER`

**Hedef Durumları:** `AKTIF`, `TAMAMLANDI`, `IPTAL`, `DURDURULDU`

#### Hedef Güncelle
```http
PUT /api/hedefler/{id}
Content-Type: application/json
```

---

### 💪 Egzersiz Endpoints

#### Tüm Egzersizleri Listele
```http
GET /api/egzersizler
```

#### ID'ye Göre Egzersiz Getir
```http
GET /api/egzersizler/{id}
```

#### Yeni Egzersiz Oluştur
```http
POST /api/egzersizler
Content-Type: application/json
```

**Request Body:**
```json
{
  "ad": "Koşu",
  "aciklama": "Orta tempolu koşu",
  "kaloriYakimi": 300.0,
  "sureDakika": 30,
  "zorlukSeviyesi": "ORTA"
}
```

---

### 📏 Vücut Ölçümü Endpoints

#### Danışanın Vücut Ölçümlerini Getir
```http
GET /api/vucut-olcumleri/danisan/{danisanId}
```

#### Vücut Ölçümü Kaydet
```http
POST /api/vucut-olcumleri
Content-Type: application/json
```

**Request Body:**
```json
{
  "danisanId": 1,
  "tarih": "2024-02-21",
  "kilo": 78.5,
  "boy": 175.0,
  "belCevresi": 85.0,
  "kalcaCevresi": 95.0,
  "gogusCevresi": 100.0,
  "kolCevresi": 32.0,
  "bacakCevresi": 55.0,
  "vucutYagOrani": 18.5,
  "kasKutlesi": 60.0,
  "notlar": "Düzenli ölçüm"
}
```

#### Vücut Ölçümü Sil
```http
DELETE /api/vucut-olcumleri/{id}
```

---

### 💧 Su Tüketimi Endpoints

#### Günlük Su Tüketimini Getir
```http
GET /api/su-tuketimleri/danisan/{danisanId}/tarih/{tarih}
```

#### Günlük Toplam Su Tüketimi
```http
GET /api/su-tuketimleri/danisan/{danisanId}/tarih/{tarih}/toplam
```

**Response:**
```json
250
```

#### Su Tüketimi Kaydet
```http
POST /api/su-tuketimleri
Content-Type: application/json
```

**Request Body:**
```json
{
  "danisanId": 1,
  "tarih": "2024-02-21",
  "miktar": 250,
  "saat": "10:30"
}
```

---

### 📝 Not Endpoints

#### Danışanın Notlarını Getir
```http
GET /api/notlar/danisan/{danisanId}
```

#### Not Oluştur
```http
POST /api/notlar
Content-Type: application/json
```

**Request Body:**
```json
{
  "danisanId": 1,
  "baslik": "İlk Görüşme Notları",
  "icerik": "Danışanın beslenme alışkanlıkları hakkında notlar...",
  "oncelik": "YUKSEK"
}
```

#### Not Sil
```http
DELETE /api/notlar/{id}
```

---

### 📸 Foto Endpoints

#### Danışanın Fotoğraflarını Getir
```http
GET /api/fotolar/danisan/{danisanId}
```

#### Fotoğraf Kaydet
```http
POST /api/fotolar
Content-Type: application/json
```

**Request Body:**
```json
{
  "danisanId": 1,
  "url": "https://example.com/foto.jpg",
  "aciklama": "İlerleme fotoğrafı",
  "tarih": "2024-02-21",
  "tip": "ILERLEME"
}
```

#### Fotoğraf Sil
```http
DELETE /api/fotolar/{id}
```

---

### 📖 Tarif Endpoints

#### Tüm Tarifleri Listele
```http
GET /api/tarifler
```

#### ID'ye Göre Tarif Getir
```http
GET /api/tarifler/{id}
```

#### Yeni Tarif Oluştur
```http
POST /api/tarifler
Content-Type: application/json
```

**Request Body:**
```json
{
  "ad": "Protein Smoothie",
  "aciklama": "Yüksek proteinli smoothie tarifi",
  "hazirlamaSuresi": 10,
  "porsiyon": 1,
  "malzemeler": [
    {
      "besinId": 1,
      "miktar": 100.0
    }
  ],
  "talimatlar": "Tüm malzemeleri blender'a koyun ve karıştırın."
}
```

---

### 📊 Raporlama Endpoints

#### İlerleme Raporu
```http
GET /api/raporlar/danisan/{danisanId}/ilerleme?baslangicTarihi={baslangic}&bitisTarihi={bitis}
```

**Query Parameters:**
- `baslangicTarihi` (LocalDate) - Başlangıç tarihi (format: YYYY-MM-DD)
- `bitisTarihi` (LocalDate) - Bitiş tarihi (format: YYYY-MM-DD)

**Response:**
```json
{
  "danisanId": 1,
  "baslangicTarihi": "2024-01-01",
  "bitisTarihi": "2024-02-21",
  "kiloDegisimi": -2.5,
  "vucutOlcumDegisimleri": {...},
  "hedefIlerlemeleri": [...]
}
```

#### Beslenme Analizi
```http
GET /api/raporlar/danisan/{danisanId}/beslenme-analizi?baslangicTarihi={baslangic}&bitisTarihi={bitis}
```

**Response:**
```json
{
  "danisanId": 1,
  "baslangicTarihi": "2024-01-01",
  "bitisTarihi": "2024-02-21",
  "ortalamaGunlukKalori": 2000.0,
  "ortalamaProtein": 150.0,
  "ortalamaKarbonhidrat": 200.0,
  "ortalamaYag": 65.0,
  "enCokTuketilenBesinler": [...]
}
```

---

### 🔔 Bildirim Endpoints

#### Tüm Bildirimler
```http
GET /api/bildirimler/danisan/{danisanId}
```

#### Yaklaşan Randevular
```http
GET /api/bildirimler/danisan/{danisanId}/randevular?gunSayisi=7
```

**Query Parameters:**
- `gunSayisi` (int, default: 7) - Kaç gün içindeki randevular

#### Su İçme Hatırlatmaları
```http
GET /api/bildirimler/danisan/{danisanId}/su-icme
```

---

## 🗄 Domain Model

### Danışan (Danisan)
Danışan bilgilerini tutan ana entity.

**Özellikler:**
- Kişisel bilgiler: ad, soyad, email, telefon
- Fiziksel özellikler: boy (cm), kilo (kg), cinsiyet
- Sağlık bilgileri: tıbbi geçmiş, alerjiler, notlar
- Aktivite seviyesi: HAREKETSIZ, AZ_AKTIF, ORTA_AKTIF, COK_AKTIF, EKSTRA_AKTIF
- Audit fields: createdDate, updatedDate, createdBy, updatedBy

**İlişkiler:**
- One-to-Many: Hedef, VucutOlcumu, GunlukBeslenme, SuTuketimi, Not, Foto, Randevu, BeslenmePlani, EgzersizPlani

### Besin (Besin)
Besin veritabanındaki besin bilgileri.

**Özellikler:**
- Besin adı (unique)
- Besin değerleri (100g başına):
  - Kalori (kcal)
  - Protein (g)
  - Karbonhidrat (g)
  - Yağ (g)
  - Lif (g)
  - Şeker (g)
  - Sodyum (mg)
- Kategori: Sebzeler, Meyveler, Proteinler, vb.
- Açıklama

### Öğün (Ogun)
Beslenme planlarında kullanılan öğün tipleri.

**Öğün Tipleri:**
- KAHVALTI
- OGLEN
- AKSAM
- ARA_OGRUN_1
- ARA_OGRUN_2

### Beslenme Planı (BeslenmePlani)
Danışanlara özel beslenme planları.

**Özellikler:**
- Danışan ile ilişkilendirme
- Plan adı ve açıklama
- Başlangıç ve bitiş tarihi
- Hedef kalori ve makro besin değerleri
- Plan durumu: AKTIF, TAMAMLANDI, IPTAL, DURDURULDU
- Öğünler (BeslenmePlaniOgun)

### Günlük Beslenme (GunlukBeslenme)
Danışanların günlük beslenme kayıtları.

**Özellikler:**
- Danışan ile ilişkilendirme
- Tarih
- Toplam kalori, protein, karbonhidrat, yağ
- Öğünler (GunlukBeslenmeOgun)

### Hedef (Hedef)
Danışanların kilo verme/alma gibi hedefleri.

**Özellikler:**
- Danışan ile ilişkilendirme
- Başlık ve açıklama
- Hedef tipi: KILO_VERME, KILO_ALMA, KAS_ARTIRMA, YAG_AZALTMA, BEL_CEVRESI_AZALTMA, DIGER
- Başlangıç ve hedef değer
- Başlangıç ve hedef tarihi
- Güncel değer
- İlerleme yüzdesi (otomatik hesaplanır)
- Durum: AKTIF, TAMAMLANDI, IPTAL, DURDURULDU

### Egzersiz (Egzersiz)
Egzersiz veritabanı.

**Özellikler:**
- Egzersiz adı
- Açıklama
- Kalori yakımı (dakika başına)
- Süre (dakika)
- Zorluk seviyesi

### Egzersiz Planı (EgzersizPlani)
Danışanlara özel egzersiz planları.

**Özellikler:**
- Danışan ile ilişkilendirme
- Plan adı
- Başlangıç ve bitiş tarihi
- Süre (gün)
- Durum: AKTIF, TAMAMLANDI, IPTAL, DURDURULDU
- Detaylar (EgzersizPlaniDetay)

### Vücut Ölçümü (VucutOlcumu)
Danışanların vücut ölçüm kayıtları.

**Özellikler:**
- Danışan ile ilişkilendirme
- Tarih
- Kilo, boy
- Bel, kalça, göğüs, kol, bacak çevresi
- Vücut yağ oranı (%)
- Kas kütlesi (kg)
- Notlar

### Su Tüketimi (SuTuketimi)
Danışanların günlük su tüketim kayıtları.

**Özellikler:**
- Danışan ile ilişkilendirme
- Tarih ve saat
- Miktar (ml)

### Tarif (Tarif)
Beslenme tarifleri.

**Özellikler:**
- Tarif adı ve açıklama
- Hazırlama süresi (dakika)
- Porsiyon sayısı
- Malzemeler (besin listesi ve miktarları)
- Talimatlar

### Foto (Foto)
Danışan fotoğrafları.

**Özellikler:**
- Danışan ile ilişkilendirme
- Fotoğraf URL'i
- Açıklama
- Tarih
- Tip: ILERLEME, PROFIL, DIGER

### Not (Not)
Danışanlara özel notlar.

**Özellikler:**
- Danışan ile ilişkilendirme
- Başlık ve içerik
- Öncelik: DUSUK, ORTA, YUKSEK
- Tarih

### Randevu (Randevu)
Danışan randevuları.

**Özellikler:**
- Danışan ile ilişkilendirme
- Randevu tarihi ve saati
- Süre (dakika)
- Durum: PLANLANDI, ONAYLANDI, TAMAMLANDI, IPTAL, GELMEDI
- Tip: ILK_MUSAYERE, TAKIP, KILO_KONTROLU, BESLENME_DANISMANLIGI
- Notlar ve takip notları

---

## 💡 Örnek Kullanımlar

### Senaryo 1: Yeni Danışan Kaydı ve İlk Beslenme Planı

```bash
# 1. Yeni danışan oluştur
curl -X POST http://localhost:8080/api/danisanlar \
  -H "Content-Type: application/json" \
  -d '{
    "ad": "Ayşe",
    "soyad": "Demir",
    "email": "ayse@example.com",
    "telefon": "555-5678",
    "dogumTarihi": "1985-05-20",
    "cinsiyet": "KADIN",
    "boy": 165.0,
    "kilo": 75.0,
    "aktiviteSeviyesi": "AZ_AKTIF",
    "tibbiGecmis": "Tip 2 diyabet",
    "alerjiler": "Gluten"
  }'

# Yanıt: {"id": 1, ...}

# 2. Hedef oluştur
curl -X POST http://localhost:8080/api/hedefler \
  -H "Content-Type: application/json" \
  -d '{
    "danisanId": 1,
    "baslik": "Kilo Verme",
    "aciklama": "6 ay içinde 15 kg vermek",
    "tip": "KILO_VERME",
    "baslangicDegeri": 75.0,
    "hedefDegeri": 60.0,
    "baslangicTarihi": "2024-01-01",
    "hedefTarihi": "2024-07-01",
    "birim": "kg"
  }'

# 3. Besin ekle
curl -X POST http://localhost:8080/api/besinler \
  -H "Content-Type: application/json" \
  -d '{
    "ad": "Glutensiz Ekmek",
    "kalori": 250.0,
    "protein": 8.0,
    "karbonhidrat": 45.0,
    "yag": 3.0,
    "kategori": "Tahıllar"
  }'

# 4. Günlük beslenme kaydet
curl -X POST http://localhost:8080/api/gunluk-beslenmeler \
  -H "Content-Type: application/json" \
  -d '{
    "danisanId": 1,
    "tarih": "2024-02-21",
    "ogunler": [
      {
        "ogunId": 1,
        "besinler": [
          {
            "besinId": 1,
            "miktar": 50.0
          }
        ]
      }
    ]
  }'
```

### Senaryo 2: Vücut Ölçümü ve İlerleme Takibi

```bash
# 1. Vücut ölçümü kaydet
curl -X POST http://localhost:8080/api/vucut-olcumleri \
  -H "Content-Type: application/json" \
  -d '{
    "danisanId": 1,
    "tarih": "2024-02-21",
    "kilo": 73.5,
    "boy": 165.0,
    "belCevresi": 82.0,
    "vucutYagOrani": 28.5,
    "kasKutlesi": 50.0,
    "notlar": "Aylık kontrol"
  }'

# 2. İlerleme raporu al
curl "http://localhost:8080/api/raporlar/danisan/1/ilerleme?baslangicTarihi=2024-01-01&bitisTarihi=2024-02-21"

# 3. Hedef güncelle (güncel değer)
curl -X PUT http://localhost:8080/api/hedefler/1 \
  -H "Content-Type: application/json" \
  -d '{
    "danisanId": 1,
    "baslik": "Kilo Verme",
    "aciklama": "6 ay içinde 15 kg vermek",
    "tip": "KILO_VERME",
    "baslangicDegeri": 75.0,
    "hedefDegeri": 60.0,
    "guncelDeger": 73.5,
    "baslangicTarihi": "2024-01-01",
    "hedefTarihi": "2024-07-01",
    "birim": "kg",
    "durum": "AKTIF"
  }'
```

### Senaryo 3: Su Tüketimi Takibi

```bash
# Gün içinde su tüketimi kaydet
curl -X POST http://localhost:8080/api/su-tuketimleri \
  -H "Content-Type: application/json" \
  -d '{
    "danisanId": 1,
    "tarih": "2024-02-21",
    "miktar": 250,
    "saat": "08:00"
  }'

curl -X POST http://localhost:8080/api/su-tuketimleri \
  -H "Content-Type: application/json" \
  -d '{
    "danisanId": 1,
    "tarih": "2024-02-21",
    "miktar": 500,
    "saat": "12:30"
  }'

# Günlük toplam su tüketimi
curl "http://localhost:8080/api/su-tuketimleri/danisan/1/tarih/2024-02-21/toplam"
# Yanıt: 750
```

### Senaryo 4: Beslenme Analizi

```bash
# Beslenme analizi raporu
curl "http://localhost:8080/api/raporlar/danisan/1/beslenme-analizi?baslangicTarihi=2024-01-01&bitisTarihi=2024-02-21"
```

### Senaryo 5: Bildirimler ve Hatırlatmalar

```bash
# Yaklaşan randevular (7 gün içinde)
curl "http://localhost:8080/api/bildirimler/danisan/1/randevular?gunSayisi=7"

# Su içme hatırlatmaları
curl "http://localhost:8080/api/bildirimler/danisan/1/su-icme"
```

---

## 🔧 CommonCore Entegrasyonu

DietitianApp, CommonCore kütüphanesini kullanarak gelişmiş özelliklere sahiptir.

### Audit Logging

Tüm entity'ler `@Auditable` annotation'ı ile işaretlenmiştir. Her entity değişikliği otomatik olarak audit log'a kaydedilir.

**Özellikler:**
- Entity oluşturma, güncelleme, silme işlemleri loglanır
- Kullanıcı bilgisi (createdBy, updatedBy) otomatik eklenir
- Timestamp bilgileri (createdDate, updatedDate) otomatik yönetilir
- BaseAuditFields embeddable sınıfı ile tüm entity'lere eklenir

**Örnek:**
```java
@Entity
@Auditable("Danisan")
public class Danisan {
    @Embedded
    private BaseAuditFields auditFields = new BaseAuditFields();
    // ...
}
```

### Structured Logging

Tüm loglar JSON formatında yapılandırılmış şekilde tutulur.

**Konfigürasyon:**
```properties
commoncore.logging.enabled=true
commoncore.logging.log-request-body=true
commoncore.logging.log-response-body=true
commoncore.logging.mask-sensitive-data=true
```

### Request/Response Logging

Tüm HTTP istekleri ve yanıtları otomatik olarak loglanır.

**Özellikler:**
- Request URL, method, headers loglanır
- Request body loglanır (opsiyonel)
- Response status, body loglanır (opsiyonel)
- Hassas veriler maskelenir (password, token vb.)

### Performance Monitoring

Performans metrikleri otomatik olarak toplanır.

**Metrikler:**
- HTTP request süreleri
- Database query süreleri
- Method execution süreleri

### Metrics (Prometheus)

Micrometer ile metrikler toplanır ve Prometheus formatında sunulur.

**Endpoint:**
```
GET /actuator/prometheus
```

**Metrikler:**
- `http_server_requests_seconds` - HTTP request metrikleri
- `jvm_memory_used_bytes` - JVM memory kullanımı
- `process_cpu_usage` - CPU kullanımı
- Custom business metrikleri

---

## 🗃 Veritabanı

### H2 Database (Development)

Uygulama development ortamında H2 in-memory veritabanı kullanır.

**H2 Console:**
- URL: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:dietitian_db`
- Username: `sa`
- Password: (boş)

**Konfigürasyon:**
```properties
spring.datasource.url=jdbc:h2:mem:dietitian_db
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=

spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
spring.jpa.hibernate.ddl-auto=create-drop
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

spring.h2.console.enabled=true
spring.h2.console.path=/h2-console
```

**Not:** `create-drop` modu uygulama kapanınca veritabanını siler. Production için `update` veya `validate` kullanın.

### Production Veritabanı

Production ortamı için PostgreSQL, MySQL veya başka bir veritabanı kullanılabilir.

**Örnek PostgreSQL Konfigürasyonu:**
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/dietitian_db
spring.datasource.username=postgres
spring.datasource.password=password
spring.datasource.driver-class-name=org.postgresql.Driver

spring.jpa.database-platform=org.hibernate.dialect.PostgreSQLDialect
spring.jpa.hibernate.ddl-auto=update
```

---

## 🔒 Güvenlik

Uygulama Spring Security kullanır (CommonCore üzerinden yapılandırılmıştır).

### Mevcut Durum

Development ortamında güvenlik devre dışı olabilir. Production için aşağıdaki konfigürasyonlar yapılmalıdır:

- Authentication mekanizması eklenmeli
- Authorization kuralları tanımlanmalı
- HTTPS kullanılmalı
- CORS politikaları yapılandırılmalı
- Rate limiting eklenmeli

### Önerilen Güvenlik Önlemleri

1. **JWT Authentication**: Token tabanlı kimlik doğrulama
2. **Role-Based Access Control (RBAC)**: Kullanıcı rolleri ve yetkilendirme
3. **Password Encryption**: Şifrelerin hash'lenmesi
4. **API Rate Limiting**: API isteklerinin sınırlandırılması
5. **Input Validation**: Tüm input'ların doğrulanması
6. **SQL Injection Prevention**: JPA kullanımı ile otomatik korunma
7. **XSS Protection**: Output encoding

---

## 📊 Monitoring ve Logging

### Actuator Endpoints

Spring Boot Actuator ile uygulama sağlığı ve metrikleri izlenebilir.

**Aktif Endpoints:**
- `/actuator/health` - Uygulama sağlık durumu
- `/actuator/info` - Uygulama bilgileri
- `/actuator/metrics` - Metrikler listesi
- `/actuator/prometheus` - Prometheus formatında metrikler

**Konfigürasyon:**
```properties
management.endpoints.web.exposure.include=health,info,metrics,prometheus
management.endpoint.health.show-details=always
```

### Logging Seviyeleri

```properties
logging.level.com.dietitianapp=DEBUG
logging.level.org.springframework.web=INFO
logging.level.org.hibernate.SQL=DEBUG
```

### Log Formatı

Loglar JSON formatında yapılandırılmış şekilde tutulur (CommonCore sayesinde).

---

## 🧪 Test

### Test Yapısı

Test dosyaları `src/test/java` dizininde bulunur.

### Test Çalıştırma

```bash
# Tüm testleri çalıştır
mvn test

# Belirli bir test sınıfını çalıştır
mvn test -Dtest=DanisanServiceTest
```

### Test Coverage

Test coverage raporu için:

```bash
mvn clean test jacoco:report
```

Rapor `target/site/jacoco/index.html` dosyasında oluşturulur.

---

## 🚢 Deployment

### JAR Olarak Paketleme

```bash
mvn clean package
```

JAR dosyası `target/DietitianApp-0.0.1-SNAPSHOT.jar` konumunda oluşturulur.

### Docker ile Çalıştırma

**Dockerfile örneği:**

```dockerfile
FROM openjdk:17-jdk-slim
VOLUME /tmp
COPY target/DietitianApp-0.0.1-SNAPSHOT.jar app.jar
ENTRYPOINT ["java","-jar","/app.jar"]
```

**Build ve Run:**

```bash
docker build -t dietitian-app .
docker run -p 8080:8080 dietitian-app
```

### Environment Variables

Production için environment variable'lar kullanılabilir:

```bash
export SPRING_DATASOURCE_URL=jdbc:postgresql://localhost:5432/dietitian_db
export SPRING_DATASOURCE_USERNAME=postgres
export SPRING_DATASOURCE_PASSWORD=password
java -jar DietitianApp-0.0.1-SNAPSHOT.jar
```

### Production Checklist

- [ ] Veritabanı bağlantısı yapılandırıldı
- [ ] Güvenlik yapılandırması tamamlandı
- [ ] Logging yapılandırması yapıldı
- [ ] Monitoring araçları entegre edildi
- [ ] HTTPS sertifikası yapılandırıldı
- [ ] Backup stratejisi belirlendi
- [ ] Environment variable'lar ayarlandı
- [ ] Rate limiting yapılandırıldı

---

## 🔍 Troubleshooting

### Yaygın Sorunlar ve Çözümleri

#### 1. Port 8080 Zaten Kullanımda

**Sorun:** `Port 8080 is already in use`

**Çözüm:**
```properties
# application.properties
server.port=8081
```

veya

```bash
# Farklı port ile çalıştır
java -jar DietitianApp-0.0.1-SNAPSHOT.jar --server.port=8081
```

#### 2. CommonCore veya ManuelAbstractMapper Bulunamıyor

**Sorun:** `Could not find artifact io.commoncore:CommonCore:0.0.1-SNAPSHOT`

**Çözüm:**
```bash
# Önce bağımlılıkları yükle
cd CommonCore && mvn clean install
cd ../ManuelAbstractMapper && mvn clean install
cd ../DietitianApp && mvn clean install
```

#### 3. H2 Console Erişilemiyor

**Sorun:** H2 console açılmıyor

**Çözüm:**
- `application.properties` dosyasında `spring.h2.console.enabled=true` olduğundan emin olun
- URL'nin doğru olduğundan emin olun: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:dietitian_db`

#### 4. Validation Hataları

**Sorun:** `400 Bad Request` hatası alınıyor

**Çözüm:**
- Request body'nin doğru formatta olduğundan emin olun
- Gerekli alanların doldurulduğundan emin olun
- Enum değerlerinin geçerli olduğundan emin olun

#### 5. Entity İlişkileri Sorunları

**Sorun:** Foreign key constraint hatası

**Çözüm:**
- İlişkili entity'lerin önce oluşturulduğundan emin olun
- Cascade işlemlerini kontrol edin
- Lazy loading sorunlarını kontrol edin

### Log Dosyaları

Loglar console'a yazılır. Dosyaya yazmak için:

```properties
logging.file.name=logs/dietitian-app.log
logging.file.max-size=10MB
logging.file.max-history=10
```

---

## 🤝 Katkıda Bulunma

### Geliştirme Ortamı Kurulumu

1. Repository'yi clone'layın
2. CommonCore ve ManuelAbstractMapper'ı yükleyin
3. IDE'nizi yapılandırın (IntelliJ IDEA önerilir)
4. Projeyi import edin

### Kod Standartları

- Java kod standartlarına uyun
- Lombok kullanımını tercih edin
- Entity'ler için `@Auditable` annotation'ını ekleyin
- DTO'lar için validation annotation'ları ekleyin
- Service katmanında iş mantığını tutun
- Controller'ları mümkün olduğunca ince tutun

### Pull Request Süreci

1. Yeni bir branch oluşturun (`feature/yeni-ozellik`)
2. Değişikliklerinizi yapın
3. Testleri çalıştırın
4. Commit mesajlarını açıklayıcı yazın
5. Pull request oluşturun

### Commit Mesaj Formatı

```
<tip>: <açıklama>

[opsiyonel detay]
```

**Tipler:**
- `feat`: Yeni özellik
- `fix`: Hata düzeltme
- `docs`: Dokümantasyon
- `style`: Kod formatı
- `refactor`: Refactoring
- `test`: Test ekleme
- `chore`: Diğer değişiklikler

---

## 📄 Lisans

MIT License

---

## 📞 İletişim

Sorularınız için issue açabilir veya proje sahibi ile iletişime geçebilirsiniz.

---

## 🙏 Teşekkürler

- Spring Boot ekibine
- CommonCore ve ManuelAbstractMapper geliştiricilerine
- Tüm katkıda bulunanlara

---

**Son Güncelleme:** Şubat 2024
