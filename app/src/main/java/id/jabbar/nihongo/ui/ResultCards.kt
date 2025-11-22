package id.jabbar.nihongo.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.unit.dp
import id.jabbar.nihongo.data.model.KanjiItem
import id.jabbar.nihongo.data.model.WordItem

@Composable
fun ResultCard(title: String, content: String) {
    val clipboardManager = LocalClipboardManager.current
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(title, style = MaterialTheme.typography.titleMedium, modifier = Modifier.weight(1f))
                IconButton(onClick = { clipboardManager.setText(AnnotatedString(content)) }) {
                    Icon(Icons.Default.ContentCopy, contentDescription = "Copy")
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(content)
        }
    }
}

@Composable
fun WordsCard(words: List<WordItem>) {
    val clipboardManager = LocalClipboardManager.current
    val content = words.joinToString("\n") { "${it.word} (${it.reading}) - ${it.meaning}" }
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Words", style = MaterialTheme.typography.titleMedium, modifier = Modifier.weight(1f))
                IconButton(onClick = { clipboardManager.setText(AnnotatedString(content)) }) {
                    Icon(Icons.Default.ContentCopy, contentDescription = "Copy")
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            words.forEach {
                Text("${it.word} (${it.reading}) - ${it.meaning}")
            }
        }
    }
}

@Composable
fun KanjiCard(kanji: List<KanjiItem>) {
    val clipboardManager = LocalClipboardManager.current
    val content = kanji.joinToString("\n") { 
        val onyomi = it.onyomi ?: ""
        val kunyomi = it.kunyomi ?: ""
        "${it.kanji} - ${it.meaning} (On: $onyomi, Kun: $kunyomi)" 
    }
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Kanji", style = MaterialTheme.typography.titleMedium, modifier = Modifier.weight(1f))
                IconButton(onClick = { clipboardManager.setText(AnnotatedString(content)) }) {
                    Icon(Icons.Default.ContentCopy, contentDescription = "Copy")
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            kanji.forEach {
                val onyomi = it.onyomi ?: ""
                val kunyomi = it.kunyomi ?: ""
                Text("${it.kanji} - ${it.meaning} (On: $onyomi, Kun: $kunyomi)")
            }
        }
    }
}
