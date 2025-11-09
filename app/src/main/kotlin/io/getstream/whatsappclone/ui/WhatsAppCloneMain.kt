package io.getstream.whatsappclone.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.navigation.compose.rememberNavController
import io.getstream.whatsappclone.designsystem.component.WhatsAppCloneBackground
import io.getstream.whatsappclone.designsystem.theme.WhatsAppCloneComposeTheme
import io.getstream.whatsappclone.navigation.AppComposeNavigator
import io.getstream.whatsappclone.navigation.WhatsAppNavHost

@Composable
fun WhatsAppCloneMain(
  composeNavigator: AppComposeNavigator
) {
  WhatsAppCloneComposeTheme {
    val navHostController = rememberNavController()

    LaunchedEffect(Unit) {
      composeNavigator.handleNavigationCommands(navHostController)
    }

    WhatsAppCloneBackground {
      WhatsAppNavHost(
        navHostController = navHostController
      )
    }
  }
}
