package com.example.coffeshopjetpackcompose.ui.screens


import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.coffeshopjetpackcompose.R
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.coffeshopjetpackcompose.ui.components.BrownButton
import com.example.coffeshopjetpackcompose.ui.theme.BackgroundBlack
import com.example.coffeshopjetpackcompose.ui.theme.CoffeShopJetpackComposeTheme
import com.example.coffeshopjetpackcompose.ui.theme.TextGrey
import com.example.coffeshopjetpackcompose.ui.theme.Typography


@Composable
fun WelcomeScreen(navController: NavHostController?) {


    Column(
        modifier = Modifier
            .background(color = BackgroundBlack)
            .fillMaxSize()

    ) {
        Box(
            contentAlignment = Alignment.TopStart,
            modifier = Modifier.fillMaxHeight(0.75f)
        ) {
            Image(
                modifier = Modifier
                    .fillMaxWidth()
                    .fillMaxHeight(0.86f),
                painter = painterResource(R.drawable.coffe),
                contentScale = ContentScale.Crop,
                contentDescription = "Coffee image"
            )

            Text(
                text = "Fall in Love with Coffee in Blissful Delight!",
                color = Color.White,
                fontSize = 32.sp,
                style = Typography.titleMedium,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .fillMaxHeight(0.23f)
                    .align(Alignment.BottomCenter)
                    .padding(horizontal = 24.dp)
            )
        }
        Text(
            text = "Welcome to our cozy coffee corner, where every cup is a delightful for you.",
            color = TextGrey,
            fontSize = 14.sp,
            textAlign = TextAlign.Center,
            style = Typography.titleMedium,
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .padding(horizontal = 24.dp)
        )
        BrownButton(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
                .padding(top = 32.dp), text = "Get Started",
            onClick = { navController?.navigate("details") })
    }
}

@Preview(
    showBackground = true,

    )
@Composable
private fun NavigationPreview() {
    CoffeShopJetpackComposeTheme {
        WelcomeScreen(null)
    }
}
