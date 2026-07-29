# ListingApp — Rick and Morty Karakter Listeleme Uygulaması

Rick and Morty API'sini kullanarak karakterleri listeleyen, detaylarını gösteren modern bir Android uygulaması. **MVVM mimarisi**, **Jetpack Compose** ve güncel Android teknolojileriyle geliştirilmiştir.

> Asis Elektronik Mobil Uygulamalar Departmanı staj programı — 3. Proje (The Listing<T> App).

## ✨ Özellikler

- 📋 Karakterlerin grid halinde listelenmesi
- 🔍 Karaktere tıklayınca detay ekranı (durum, tür, cinsiyet, köken, konum)
- ♾️ **Pagination** — sona yaklaşınca otomatik yeni sayfa yükleme (sonsuz kaydırma)
- 🖼️ **Asenkron resim yükleme** (Coil) — yumuşak fade-in animasyonu ile
- 💾 **Caching** — HTTP cache sayesinde tekrar yüklemeler anında gelir, **offline çalışır**
- 🔁 **429 (rate-limit) dayanıklılığı** — otomatik yeniden deneme (retry + backoff)
- ✨ Compose animasyonları (resim geçişi, liste öğesi yerleşimi)
- ⚠️ Hata durumunda "Tekrar Dene" ile kurtarma

## 🛠️ Kullanılan Teknolojiler

| Katman | Teknoloji |
|--------|-----------|
| UI | Jetpack Compose, Material 3 |
| Mimari | MVVM (Model-View-ViewModel) |
| Dependency Injection | Hilt (Dagger) |
| Ağ | Retrofit + OkHttp + Gson |
| Asenkron | Kotlin Coroutines + StateFlow |
| Resim | Coil |
| Navigasyon | Navigation Compose |
| Önbellek | OkHttp Cache (disk) |

## 🏗️ Mimari

Uygulama katmanlı (layered) MVVM mimarisi kullanır. UI hiçbir zaman API'yi doğrudan çağırmaz; her katmanın tek bir sorumluluğu vardır ve bağımlılıklar Hilt ile enjekte edilir.

```
UI (Compose)  →  ViewModel  →  Repository  →  Remote (Retrofit API)
 @Composable     StateFlow      Single           suspend fun
 collectAs...    viewModelScope Source of Truth   DTO → Domain (Mapper)
```

### Paket yapısı

```
com.asis.listingapp
├── data/
│   ├── remote/          # Retrofit API, DTO'lar, RetryInterceptor
│   ├── mapper/          # DTO → Domain model dönüşümü
│   └── repository/      # Veri kaynağı (Single Source of Truth)
├── di/                  # Hilt modülleri (NetworkModule)
├── domain/model/        # Uygulamanın kendi modelleri (Character, CharactersPage)
└── ui/
    ├── characters/      # Liste ekranı + ViewModel + UiState
    ├── detail/          # Detay ekranı + ViewModel + UiState
    └── navigation/      # Navigation Compose (AppNavigation)
```

## 🚀 Kurulum

1. Projeyi klonla:
   ```bash
   git clone https://github.com/agokcenn1/ListingApp.git
   ```
2. Android Studio ile aç.
3. Gradle sync tamamlanınca bir emülatör veya cihazda **Run** et.

API anahtarı gerektirmez — [Rick and Morty API](https://rickandmortyapi.com/) ücretsiz ve açıktır.

## 📋 Gereksinimler

- Android Studio
- Minimum SDK: 24 (Android 7.0)
- Kotlin
