// Bu dosyanın hangi klasör/paket altında olduğunu belirtir.
// Klasör yapısıyla BİREBİR aynı olmak zorundadır.
package com.asis.listingapp

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

/**
 * Uygulamanın giriş noktası. MainActivity'den bile ÖNCE oluşturulur
 * ve uygulama kapanana kadar yaşar.
 *
 * @HiltAndroidApp ne yapar?
 * Derleme anında Hilt'in tüm bağımlılık grafiğini (dependency graph) üretir
 * ve bu sınıfa bağlar. Yani "bağımlılık deposu"nun kapısı burada açılır.
 * Bu anotasyon OLMADAN hiçbir @Inject / @HiltViewModel çalışmaz.
 *
 * Not: Bu sınıfı AndroidManifest.xml'de android:name ile tanıtmayı UNUTMA.
 */
@HiltAndroidApp
class ListingApplication : Application()
