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

import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.runtime.key
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.compose.LifecycleResumeEffect
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdSize
import com.google.android.gms.ads.AdView

//Test Ad id, replace with your own ad id later
private const val BANNER_AD_UNIT_ID = "ca-app-pub-3940256099942544/6300978111"

/** Anchored adaptive AdMob banner that fills the available width. */
@Composable
fun BannerAd(modifier: Modifier = Modifier) {
    // The ads SDK can't run inside a preview
    if (LocalInspectionMode.current) {
        Spacer(modifier.fillMaxWidth().height(60.dp))
        return
    }

    BoxWithConstraints(modifier.fillMaxWidth()) {
        val adWidth = maxWidth.value.toInt()
        // The ad size can only be set once, so create a new AdView when the width changes
        key(adWidth) {
            val context = LocalContext.current
            val adSize = remember {
                AdSize.getCurrentOrientationAnchoredAdaptiveBannerAdSize(context, adWidth)
            }
            val adView = remember {
                AdView(context).apply {
                    adUnitId = BANNER_AD_UNIT_ID
                    setAdSize(adSize)
                    loadAd(AdRequest.Builder().build())
                }
            }

            LifecycleResumeEffect(adView) {
                adView.resume()
                onPauseOrDispose { adView.pause() }
            }

            AndroidView(
                factory = { adView },
                modifier = Modifier.fillMaxWidth().height(adSize.height.dp),
                onRelease = { it.destroy() }
            )
        }
    }
}
