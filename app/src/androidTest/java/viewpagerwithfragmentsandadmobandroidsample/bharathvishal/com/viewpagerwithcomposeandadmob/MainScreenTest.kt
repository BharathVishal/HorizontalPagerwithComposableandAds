package viewpagerwithfragmentsandadmobandroidsample.bharathvishal.com.viewpagerwithcomposeandadmob

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsSelected
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.isSelectable
import androidx.compose.ui.test.junit4.v2.createAndroidComposeRule
import androidx.compose.ui.test.onRoot
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTouchInput
import androidx.compose.ui.test.swipeLeft
import org.junit.Rule
import org.junit.Test

class MainScreenTest {
    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    private fun tab(title: String) = composeRule.onNode(hasText(title) and isSelectable())

    private fun page(title: String) = composeRule.onNode(hasText(title) and !isSelectable())

    @Test
    fun tappingTab_showsMatchingPage() {
        tab("Fragment 1").assertIsSelected()

        tab("Fragment 3").performClick()

        tab("Fragment 3").assertIsSelected()
        page("Fragment 3").assertIsDisplayed()
    }

    @Test
    fun swipingPager_selectsNextTab() {
        composeRule.onRoot().performTouchInput { swipeLeft() }

        tab("Fragment 2").assertIsSelected()
        page("Fragment 2").assertIsDisplayed()
    }
}
