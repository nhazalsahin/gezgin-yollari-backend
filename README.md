# Gezgin Yolları — Backend

Gezgin Yolları seyahat acentesi sitesi için Spring Boot ile geliştirilmiş REST API backend'i.

## Kullanılan Teknolojiler

- Java 17
- Spring Boot 3.x
- Spring Data JPA (Hibernate)
- Oracle Database XE
- Maven

## Özellikler

- Tur paketleri için CRUD işlemleri (listeleme, ekleme, güncelleme, silme)
- Konuma göre tur filtreleme
- İletişim formu mesajlarının veritabanına kaydedilmesi
- RESTful API tasarımı, katmanlı mimari (Controller - Service - Repository - Entity)

## Kurulum

1. Bu repoyu klonlayın
2. `src/main/resources/application.properties.example` dosyasını kopyalayıp `application.properties` olarak yeniden adlandırın
3. Kendi Oracle veritabanı bilgilerinizi (kullanıcı adı, şifre, bağlantı adresi) bu dosyaya girin
4. Terminalde şu komutu çalıştırın:

\`\`\`
mvnw.cmd spring-boot:run
\`\`\`

5. Uygulama `http://localhost:8080` adresinde çalışmaya başlayacaktır

## API Uç Noktaları

| Metod | Adres | Açıklama |
|---|---|---|
| GET | `/api/turlar` | Tüm turları listeler |
| GET | `/api/turlar?konum=X` | Konuma göre filtreler |
| GET | `/api/turlar/{id}` | Tek bir turu getirir |
| POST | `/api/turlar` | Yeni tur ekler |
| PUT | `/api/turlar/{id}` | Tur günceller |
| DELETE | `/api/turlar/{id}` | Tur siler |
| POST | `/api/iletisim` | İletişim mesajı gönderir |
| GET | `/api/iletisim` | Tüm mesajları listeler |