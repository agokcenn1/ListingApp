package com.asis.listingapp
// Android'in "veri taşıyıcı" sınıfı. Ekran döndüğünde state saklamak için kullanılır.

import android.os.Bundle// Compose ile çalışan Activity tipi. Eski AppCompatActivity'nin Compose muadili.
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.asis.listingapp.ui.characters.CharacterListScreen
import com.asis.listingapp.ui.theme.ListingAppTheme
import dagger.hilt.android.AndroidEntryPoint// Hilt'in enjeksiyon anotasyonu.


/**
 * @AndroidEntryPoint = "Hilt, bu Android bileşenine bağımlılık enjekte edebilirsin."
 *
 * Activity/Fragment/Service gibi sınıfları Android SİSTEMİ oluşturur, biz değil.
 * Yani constructor'larına parametre veremeyiz (`MainActivity(repo)` diyemeyiz).
 * Bu anotasyon, Hilt'in araya girip bu sınıfa enjeksiyon yapmasını sağlar.
 *
 * İleride hiltViewModel() ile ViewModel alabilmemiz için bu ZORUNLU.
 */
@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            ListingAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    // Eski "Greeting(...)" yerine bizim ekranimiz:
                    CharacterListScreen(
                        // Scaffold'un guvenli boslugunu ekrana uygula (status bar altinda kalmasin)
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}


