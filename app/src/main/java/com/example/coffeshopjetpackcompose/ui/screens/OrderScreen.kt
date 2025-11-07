package com.example.coffeshopjetpackcompose.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.coffeshopjetpackcompose.ui.components.BrownButton
import com.example.coffeshopjetpackcompose.ui.components.TopBackBar
import com.example.coffeshopjetpackcompose.ui.theme.CoffeShopJetpackComposeTheme
import com.example.coffeshopjetpackcompose.R
import com.example.coffeshopjetpackcompose.ui.components.BrownSelectableButtons
import com.example.coffeshopjetpackcompose.ui.components.CircleButton
import com.example.coffeshopjetpackcompose.ui.components.EditButtons
import com.example.coffeshopjetpackcompose.ui.theme.BackgroundBlack
import com.example.coffeshopjetpackcompose.ui.theme.ButtonBrown
import com.example.coffeshopjetpackcompose.ui.theme.LightBackground
import com.example.coffeshopjetpackcompose.ui.theme.TextGrey
import com.example.coffeshopjetpackcompose.ui.theme.Typography

@Composable
fun OrderScreen(navController: NavHostController) {
    Column(modifier = Modifier
        .fillMaxSize()
        .padding(horizontal = 24.dp, vertical = 24.dp), verticalArrangement = Arrangement.SpaceAround) {
        TopBackBar(
            modifier = Modifier.fillMaxWidth(0.57f),
            text = "Order",
            onClick = {navController.popBackStack()}
            )
        ChooseBar()
        Spacer(Modifier.height(24.dp))
        AddressBar()
        Spacer(Modifier.height(16.dp))
        Box(modifier = Modifier
            .height(1.dp)
            .fillMaxWidth()
            .background(color = LightBackground)
            .padding(vertical = 16.dp, horizontal = 16.dp)
        )
        Spacer(Modifier.height(16.dp))
        CheckOutProductBar()
        Spacer(Modifier.height(16.dp))
        Box(modifier = Modifier
            .height(4.dp)
            .fillMaxWidth()
            .background(Color(0xFFF9F2ED))
            .padding(vertical = 16.dp, horizontal = 16.dp)
        )
        Spacer(Modifier.height(16.dp))
        DiscountBar()
        Spacer(Modifier.height(16.dp))
        PaymentBar()
        Spacer(Modifier.height(24.dp))
        PaymentButtonBar()

    }
}

@Composable
fun ChooseBar(){
    Row(Modifier.fillMaxWidth()
        .clip(shape = RoundedCornerShape(8.dp))
        .background(Color(0xFFEDEDED))
        .padding(4.dp)


//        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        val options = listOf("Deliver","Pick Up")
        var selectedOption by remember { mutableStateOf(options[0])}


        options.forEach {option->
            BrownSelectableButtons(
                text = option,
                isSelected = selectedOption==option,
                onClick = {selectedOption= option},
                modifier = Modifier.weight(1f)
            )
            }
        }
        }

@Composable
fun AddressBar(){
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(text = "Delivery Address",
            fontSize = 16.sp,
            style = Typography.titleMedium,
            color = BackgroundBlack
        )
        Spacer(Modifier.height(16.dp))
        Text(text = "Jl. Kpg Sutoyo",
            fontSize = 14.sp,
            style = Typography.titleMedium,
            color = BackgroundBlack
        )
        Spacer(Modifier.height(4.dp))
        Text(text = "Kpg. Sutoyo No. 620, Bilzen, Tanjungbalai.",
            fontSize = 12.sp,
            style = Typography.titleMedium,
            color = TextGrey
        )
        Spacer(Modifier.height(16.dp))
        Row (modifier = Modifier.fillMaxWidth(0.86f), horizontalArrangement = Arrangement.spacedBy(8.dp) ){
            EditButtons(
                text = "Edit Address",
                iconId = R.drawable.edit_square_icon,
                modifier = Modifier.weight(1f)
            )
            EditButtons(
                text = "Add Note",
                iconId = R.drawable.document_icon,
                modifier = Modifier.weight(1f))

        }
    }
}

@Composable
fun CheckOutProductBar(){
    Row (modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically){
        Row (modifier = Modifier.fillMaxWidth(0.52f)){
            Image(
                painter = painterResource(R.drawable.patara_cofe),
                contentDescription = "Coffee Image",
                contentScale = ContentScale.Crop,
                modifier = Modifier.weight(1f).fillMaxHeight(0.15f)
                    .clip(shape = RoundedCornerShape(16.dp))
                    .fillMaxHeight(0.24f)
            )
            Spacer(Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Caffe Mocha",
                    fontSize = 16.sp,
                    style = Typography.titleMedium,
                    color = BackgroundBlack
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = "Deep Foam",
                    fontSize = 12.sp,
                    style = Typography.bodyLarge,
                    color = TextGrey
                )
            }
        }
        Row(modifier = Modifier.fillMaxWidth(0.58f), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            CircleButton(
                text = "-",
                textColor = TextGrey,
                modifier = Modifier
            )
            Text(text = "1", fontSize = 14.sp, style = Typography.titleLarge)
            CircleButton(
                text = "+",
                textColor = BackgroundBlack,
                modifier = Modifier
            )
        }
    }
}

@Composable
fun DiscountBar(){
    Row (modifier = Modifier
        .clip(RoundedCornerShape(20.dp))
        .border(BorderStroke(2.dp, Color(0xFFF9F2ED))).padding(8.dp)
        .fillMaxWidth().padding(16.dp), horizontalArrangement = Arrangement.SpaceBetween){
        Icon(painter = painterResource(R.drawable.icon_percent), contentDescription = "percent")
        Text(text = "1 Discount is Applies", fontSize = 14.sp, style = Typography.titleMedium, color = BackgroundBlack)
        Icon(painter = painterResource(R.drawable.forward_arrow_icon), contentDescription = "percent")

    }
}

@Composable
fun PaymentBar(){
    Column (modifier = Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(
            text = "Payment Summary",
            fontSize = 16.sp,
            style = Typography.titleMedium,
            color = BackgroundBlack,
            )
        Row (Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween){
            Text(
                text = "Price",
                fontSize = 14.sp,
                style = Typography.bodyLarge,
                color = BackgroundBlack,
            )

            Text(
                text = "\$ 4.53",
                fontSize = 14.sp,
                style = Typography.titleMedium,
                color = BackgroundBlack,
            )
        }

        Row (Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween){
            Text(
                text = "Delivery Fee",
                fontSize = 14.sp,
                style = Typography.bodyLarge,
                color = BackgroundBlack,
            )

            Text(
                text = "\$ 1.0",
                fontSize = 14.sp,
                style = Typography.titleMedium,
                color = BackgroundBlack,
            )
        }
    }
}
@Composable
fun PaymentButtonBar(){
    Column (verticalArrangement = Arrangement.spacedBy(8.dp)){
        Row(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Icon(
                    painter = painterResource(R.drawable.wallet_icon),
                    contentDescription = "Wallet Icon"
                )
                Column(modifier = Modifier) {
                    Text(
                        text = "Cash/Wallet",
                        fontSize = 14.sp,
                        style = Typography.titleMedium,
                        color = BackgroundBlack,
                    )
                    Text(
                        text = "$ 5.53",
                        fontSize = 12.sp,
                        style = Typography.titleMedium,
                        color = ButtonBrown,
                    )
                }
            }
            Icon(
                painter = painterResource(R.drawable.arrow_down_icon),
                contentDescription = "Wallet Icon"
            )
        }
        BrownButton(modifier = Modifier.fillMaxWidth() , text = "Buy Now", onClick = {} )
    }
}


@Preview(
    showBackground = true,

    )
@Composable
private fun NavigationPreview() {
    CoffeShopJetpackComposeTheme {

    }
}