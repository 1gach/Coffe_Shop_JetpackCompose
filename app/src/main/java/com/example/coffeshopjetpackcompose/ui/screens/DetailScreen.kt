package com.example.coffeshopjetpackcompose.ui.screens
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.coffeshopjetpackcompose.ui.components.TopBackBar
import com.example.coffeshopjetpackcompose.R
import com.example.coffeshopjetpackcompose.ui.components.BrownButton
import com.example.coffeshopjetpackcompose.ui.components.IconContainer
import com.example.coffeshopjetpackcompose.ui.components.SelectableButton
import com.example.coffeshopjetpackcompose.ui.theme.BackgroundBlack
import com.example.coffeshopjetpackcompose.ui.theme.ButtonBrown
import com.example.coffeshopjetpackcompose.ui.theme.CoffeShopJetpackComposeTheme
import com.example.coffeshopjetpackcompose.ui.theme.LightBackground
import com.example.coffeshopjetpackcompose.ui.theme.TextGrey
import com.example.coffeshopjetpackcompose.ui.theme.Typography

@Composable
fun DetailScreen(navController: NavHostController?) {
    Column (modifier = Modifier.
            fillMaxSize()
        .padding(horizontal = 24.dp, vertical = 24.dp)
        , verticalArrangement = Arrangement.SpaceEvenly
    ){
        TopBackBar(
            modifier = Modifier.fillMaxWidth(),
            text = "Detail",
            iconId = R.drawable.favourite_icon,
            onClick = { navController?.popBackStack() }
        )
        Spacer(modifier = Modifier.height(24.dp))
        Image(painter = painterResource(R.drawable.cofe_simon),
            contentDescription = "Coffee Image",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxWidth()
                .clip(shape = RoundedCornerShape(16.dp))
                .fillMaxHeight(0.24f)
        )
        Spacer(Modifier.height(16.dp))
        ProductDetailBar()
        Spacer(Modifier.height(16.dp))
        Box(modifier = Modifier
            .height(1.dp)
            .fillMaxWidth()
            .background(color = LightBackground)
            )
        Spacer(Modifier.height(16.dp))
        ProductDescriptionBar()
        Spacer(Modifier.height(24.dp))
        SizeBar()
        Spacer(Modifier.height(24.dp))
        PriceBar(navController = navController)
    }
}

@Composable
fun ProductDetailBar(){
    Row (modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ){
    Column (modifier = Modifier.fillMaxWidth(0.39f)){
        Text(text = "Caffe Mocha",
            fontSize = 20.sp,
            style = Typography.titleMedium,
            color = BackgroundBlack
        )
        Spacer(Modifier.height(4.dp))
        Text(text = "Ice/Hot",
            fontSize = 12.sp,
            style = Typography.bodyLarge,
            color = TextGrey
        )
        Spacer(Modifier.height(16.dp))
        Row (modifier = Modifier.fillMaxWidth(0.66f)){
            Icon(painter = painterResource(R.drawable.star_icon),
                contentDescription = "Star Icon")
            Text(text = "4.8(230)",
                style = Typography.titleMedium,
                fontSize = 16.sp)
        }
        }
        Row (modifier = Modifier.fillMaxWidth(0.78f),
            horizontalArrangement = Arrangement.SpaceAround) {
            IconContainer(modifier = Modifier, iconId = R.drawable.moped_icon)
            IconContainer(modifier = Modifier, iconId = R.drawable.moped_icon)
            IconContainer(modifier = Modifier, iconId = R.drawable.moped_icon)
        }
    }


}

@Composable
fun ProductDescriptionBar(){
    Column (modifier = Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(8.dp)){
        Text(text = "Description",
            fontSize = 16.sp,
            style = Typography.titleMedium,
            color = BackgroundBlack,

        )
        Text(buildAnnotatedString {
            append("A cappuccino is an approximately 150 ml (5 oz) beverage, with 25 ml of espresso coffee and 85ml of fresh milk the fo.. ")
            withStyle(
                style = MaterialTheme.typography.titleMedium.toSpanStyle().copy(
                    color = Color(0xFFB98068),
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 14.sp
                )
            ) {
                append("Read More")
            }
        } ,
            fontSize = 14.sp,
            style = Typography.labelSmall,
            color = TextGrey
        )
    }
}

@Composable
fun SizeBar(){
    Column(modifier = Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(8.dp)) {

        Text(text = "Size",
            fontSize = 16.sp,
            style = Typography.titleMedium,
            color = BackgroundBlack)

        val options = listOf("S","M","L")
        var selectedOption by rememberSaveable { mutableStateOf(options[0]) }

        Row (modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)){
            options.forEach { option ->
                SelectableButton(
                    text = option,
                    isSelected = option == selectedOption,
                    onClick = { selectedOption = option},
                    modifier = Modifier.weight(1f)
                        )
            }
            }
        }
    }
@Composable
fun PriceBar(navController: NavHostController?){
    Row (modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween){
        Column(modifier = Modifier.fillMaxWidth(0.23f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text( text = "Price",
                fontSize = 14.sp,
                style = Typography.labelSmall,
                color = TextGrey)

            Text( text = "$ 4.53",
                fontSize = 18.sp,
                style = Typography.titleMedium,
                color = ButtonBrown
            )
        }
        BrownButton(modifier = Modifier.fillMaxWidth(0.66f) , text = "Buy Now", onClick = { navController?.navigate("orders") })
    }
}





@Preview(
    showBackground = true,

    )
@Composable
private fun NavigationPreview() {
    CoffeShopJetpackComposeTheme {
       DetailScreen( null)
//        OrderScreen()
    }
}