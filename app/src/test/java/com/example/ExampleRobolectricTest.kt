package com.example

import android.app.Application
import android.content.Context
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.test.core.app.ApplicationProvider
import com.example.ui.PlantDashApp
import com.example.ui.PlantViewModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(sdk = [36])
class ExampleRobolectricTest {

  @get:Rule
  val composeTestRule = createComposeRule()

  @Test
  fun `read string from context`() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val appName = context.getString(R.string.app_name)
    assertEquals("PlantDash", appName)
  }

  @Test
  fun `test PlantViewModel initialization`() {
    val app = ApplicationProvider.getApplicationContext<Application>()
    val viewModel = PlantViewModel(app)
    assertNotNull(viewModel)
  }

  @Test
  fun `test PlantDashApp rendering`() {
    val app = ApplicationProvider.getApplicationContext<Application>()
    val viewModel = PlantViewModel(app)
    composeTestRule.setContent {
      PlantDashApp(viewModel = viewModel)
    }
    composeTestRule.waitForIdle()
  }
}
