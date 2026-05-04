package gbcorp.c133.apexnova.pro

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import gbcorp.c133.apexnova.pro.ui.composable.approot.AppRoot
import gbcorp.c133.apexnova.pro.ui.theme.ServiceAPNVTheme

class APNVMainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ServiceAPNVTheme {
                AppRoot()
            }
        }
    }
}