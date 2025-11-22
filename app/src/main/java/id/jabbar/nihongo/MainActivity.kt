package id.jabbar.nihongo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.material3.Surface
import dagger.hilt.android.AndroidEntryPoint
import id.jabbar.nihongo.ui.MainScreen
import id.jabbar.nihongo.ui.theme.NihongoTheme
import id.jabbar.nihongo.viewmodel.MainViewModel

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            NihongoTheme {
                Surface {
                    MainScreen(viewModel = viewModel, onExit = { finish() })
                }
            }
        }
    }
}
