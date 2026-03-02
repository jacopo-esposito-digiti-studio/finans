package studio.digiti.finans

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import studio.digiti.finans.app.Root
import studio.digiti.finans.core.theme.FinansTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            FinansTheme {
                Root()
            }
        }
    }
}