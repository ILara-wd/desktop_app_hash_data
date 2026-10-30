package com.akl.hashshafiles.nav

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.Button
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.akl.hashshafiles.Greeting
import com.akl.hashshafiles.components.FloatingDialog
import com.akl.hashshafiles.components.FloatingDialogConfig
import com.akl.hashshafiles.components.HashTextField
import com.akl.hashshafiles.components.PrimaryButton
import com.akl.hashshafiles.components.StyledText
import com.akl.hashshafiles.components.boldStyled
import com.akl.hashshafiles.components.italicStyled
import com.akl.hashshafiles.components.lineThroughStyled
import com.akl.hashshafiles.components.markdown.data.Code.onePreview
import com.akl.hashshafiles.components.markdown.data.Code.readme
import com.akl.hashshafiles.components.markdown.data.Code.sampleCode
import com.akl.hashshafiles.components.markdown.ui.MarkdownView
import com.akl.hashshafiles.components.semiBoldStyled
import com.akl.hashshafiles.components.underlineStyled
import com.akl.hashshafiles.data.FileHash
import com.akl.hashshafiles.getPlatform
import com.akl.hashshafiles.theme.InvexRed
import com.akl.hashshafiles.theme.neutralBlack
import com.akl.hashshafiles.theme.neutralWhite
import com.akl.hashshafiles.util.Tools
import com.akl.hashshafiles.util.Tools.toPrettyPrinting
import kotlinx.serialization.Serializable

// Creates routes
@Serializable
object Home

@Serializable
object Profile

@Serializable
object FriendsList

@Composable
fun AppNavigation() {
    // Creates the NavController
    val navController = rememberNavController()

// Creates the NavHost with the navigation graph consisting of supplied destinations
    NavHost(
        navController = navController,
        startDestination = Home,
        //enterTransition = { slideInHorizontally() },
        //exitTransition = { slideOutVertically() }
    ) {
        composable<Home> {
            Column(modifier = Modifier.background(neutralWhite)) {
                MarkdownView(markdown = readme)
            }
        }
        composable<Profile> { backStackEntry ->
            val profile: Profile = backStackEntry.toRoute()
            print(profile.toString())
            ProfileScreen {
                navController.navigate(FriendsList)
            }
        }
        composable<FriendsList> {
            FriendsListScreen {
                navController.popBackStack()
            }
        }
    }
}

@Composable
fun FriendsListScreen(onClick: () -> Unit) {
    Column(
        modifier = Modifier.background(Color.LightGray).fillMaxSize()
    ) {
        Text("FriendsListScreen")
        PrimaryButton(
            primaryButtonParams = PrimaryButtonParams(neutralWhite),
            text = "back",
            onClick = { onClick() })
        PrimaryButton(
            primaryButtonParams = PrimaryButtonParams(neutralWhite),
            text = "boldStyled".boldStyled(),
            onClick = { onClick() })
        PrimaryButton(
            primaryButtonParams = PrimaryButtonParams(neutralWhite),
            text = "semiBoldStyled".semiBoldStyled(),
            onClick = { onClick() })
        PrimaryButton(
            primaryButtonParams = PrimaryButtonParams(neutralWhite),
            text = "italicStyled".italicStyled(),
            onClick = { onClick() })
        PrimaryButton(
            primaryButtonParams = PrimaryButtonParams(neutralWhite),
            text = "underlineStyled".underlineStyled(),
            onClick = { onClick() })
        PrimaryButton(
            primaryButtonParams = PrimaryButtonParams(neutralWhite),
            text = "lineThroughStyled".lineThroughStyled(),
            onClick = { onClick() })
    }
}

@Composable
fun ProfileScreen(onClick: () -> Unit) {
    Column(
        modifier = Modifier.background(Color.Cyan).fillMaxSize()
    ) {
        Text("ProfileScreen")
        PrimaryButton(
            text = "Go to profile".lineThroughStyled(),
            onClick = { onClick() }
        )
    }
}


@Composable
fun HomeScreen() {
    Column(
        modifier = Modifier.verticalScroll(rememberScrollState())
    ) {
        var showContent by remember { mutableStateOf(true) }

        if (showContent){
            FloatingDialog(
                body = {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        StyledText(
                            text = "text_sample_custom_body_example",
                            color = neutralBlack,
                            //style = OneTypography.bodyLarge
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        StyledText(
                            text = "text_sample_this_is_a_custom_body_with_multiple_components",
                            color = neutralBlack,
                            //style = OneTypography.bodyMedium
                        )
                    }
                },
                config = FloatingDialogConfig(
                    icon = null,
                    title = "text_sample_title_fraud",
                ),
                firstButton = {
                    PrimaryButton(
                        text = "accept",
                        onClick = {
                            showContent = false
                        },
                        primaryButtonParams = PrimaryButtonParams(
                            color = InvexRed
                        )
                    )
                }
            )
        }

        var showFileHash: FileHash? by remember { mutableStateOf(null) }
        HashTextField()
        Button(
            onClick = {
                val fileHashing = Tools.selectFileAndCalculateHash()
                println("HMAC-SHA256: ${fileHashing?.hash}")
                showFileHash = fileHashing
                //showContent = !showContent
            }
        ) {
            Text("Click me! estas en ${getPlatform().name}")
        }
        AnimatedVisibility(showFileHash != null) {
            val greeting = remember { Greeting().greet() }
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                /** Image(painterResource(Res.drawable.compose_multiplatform), null) */
                /**Text("Compose: $greeting ---> name:  ${showFileHash?.name}")
                Text("Compose: $greeting ---> hash:  ${showFileHash?.hash}")
                Text("Compose: $greeting ---> extension:  ${showFileHash?.extension}")*/
                Text("Object Pretty Printing $greeting")
                Text(text = showFileHash?.toPrettyPrinting().toString())
                Text(text = showFileHash?.content?.toPrettyPrinting().toString())
            }
        }
    }
}

data class PrimaryButtonParams(val color: Color)
