package id.jabbar.nihongo.ui

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.GTranslate
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Spellcheck
import androidx.compose.material3.Icon
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import id.jabbar.nihongo.data.model.AnalyzeResponse
import kotlinx.coroutines.launch

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun AnalysisResult(result: AnalyzeResponse) {
    val tabs = Tabs.values()
    val pagerState = rememberPagerState(pageCount = { tabs.size })
    val scope = rememberCoroutineScope()

    Column {
        TabRow(
            selectedTabIndex = pagerState.currentPage,
            modifier = Modifier.fillMaxWidth()
        ) {
            tabs.forEachIndexed { index, tab ->
                Tab(
                    selected = pagerState.currentPage == index,
                    onClick = { scope.launch { pagerState.animateScrollToPage(index) } },
                    text = { Text(tab.name) },
                    icon = {
                        Icon(
                            when (tab) {
                                Tabs.Translation -> Icons.Default.GTranslate
                                Tabs.Words -> Icons.Default.List
                                Tabs.Grammar -> Icons.Default.Book
                                Tabs.Kanji -> Icons.Default.Spellcheck
                            }, contentDescription = null
                        )
                    }
                )
            }
        }

        HorizontalPager(
            state = pagerState,
            modifier = Modifier.fillMaxWidth()
        ) {
            when (tabs[it]) {
                Tabs.Translation -> ResultCard("Terjemahan", result.translation)
                Tabs.Words -> WordsCard(result.words)
                Tabs.Grammar -> ResultCard("Tata Bahasa", result.grammar)
                Tabs.Kanji -> KanjiCard(result.kanji)
            }
        }
    }
}
