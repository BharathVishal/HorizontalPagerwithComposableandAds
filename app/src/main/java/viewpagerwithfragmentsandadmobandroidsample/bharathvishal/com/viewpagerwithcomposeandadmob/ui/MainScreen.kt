/**
 *
 * Copyright 2018-2027 Bharath Vishal G.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 *
 **/

package viewpagerwithfragmentsandadmobandroidsample.bharathvishal.com.viewpagerwithcomposeandadmob.ui

import android.content.res.Configuration
import androidx.annotation.StringRes
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.PrimaryScrollableTabRow
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
import viewpagerwithfragmentsandadmobandroidsample.bharathvishal.com.viewpagerwithcomposeandadmob.R
import viewpagerwithfragmentsandadmobandroidsample.bharathvishal.com.viewpagerwithcomposeandadmob.ui.theme.AppTheme
import viewpagerwithfragmentsandadmobandroidsample.bharathvishal.com.viewpagerwithcomposeandadmob.ui.theme.Page1Background
import viewpagerwithfragmentsandadmobandroidsample.bharathvishal.com.viewpagerwithcomposeandadmob.ui.theme.Page2Background
import viewpagerwithfragmentsandadmobandroidsample.bharathvishal.com.viewpagerwithcomposeandadmob.ui.theme.Page3Background
import viewpagerwithfragmentsandadmobandroidsample.bharathvishal.com.viewpagerwithcomposeandadmob.ui.theme.Page4Background
import viewpagerwithfragmentsandadmobandroidsample.bharathvishal.com.viewpagerwithcomposeandadmob.ui.theme.Page5Background

/** The pages shown in the pager, in tab order. */
private enum class PagerPage(@param:StringRes val title: Int, val background: Color) {
    Page1(R.string.fragment_1, Page1Background),
    Page2(R.string.fragment_2, Page2Background),
    Page3(R.string.fragment_3, Page3Background),
    Page4(R.string.fragment_4, Page4Background),
    Page5(R.string.fragment_5, Page5Background)
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun MainScreen(modifier: Modifier = Modifier) {
    val pages = PagerPage.entries
    val pagerState = rememberPagerState { pages.size }
    val scope = rememberCoroutineScope()

    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = stringResource(R.string.app_name),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            )
        },
        bottomBar = { BannerAd(Modifier.navigationBarsPadding()) }
    ) { innerPadding ->
        Column(
            Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            PrimaryScrollableTabRow(
                selectedTabIndex = pagerState.currentPage,
                edgePadding = 0.dp
            ) {
                pages.forEachIndexed { index, page ->
                    val selected = pagerState.currentPage == index
                    Tab(
                        selected = selected,
                        onClick = { scope.launch { pagerState.animateScrollToPage(index) } },
                        text = {
                            Text(
                                text = stringResource(page.title),
                                style = if (selected) {
                                    MaterialTheme.typography.titleSmallEmphasized
                                } else {
                                    MaterialTheme.typography.titleSmall
                                }
                            )
                        },
                        unselectedContentColor = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            HorizontalPager(
                state = pagerState,
                modifier = Modifier.fillMaxSize()
            ) { index ->
                PageContent(pages[index])
            }
        }
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun PageContent(page: PagerPage, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(page.background),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = stringResource(page.title),
            style = MaterialTheme.typography.headlineMediumEmphasized
        )
    }
}

@Preview(name = "Light")
@Preview(name = "Dark", uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun MainScreenPreview() {
    AppTheme {
        MainScreen()
    }
}
