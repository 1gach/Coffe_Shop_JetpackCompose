package com.example.coffeshopjetpackcompose.ui.components


import android.util.Log
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import com.example.coffeshopjetpackcompose.R
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.coffeshopjetpackcompose.ui.theme.BackgroundBlack
import com.example.coffeshopjetpackcompose.ui.theme.ButtonBrown
import com.example.coffeshopjetpackcompose.ui.theme.LightBackground
import com.example.coffeshopjetpackcompose.ui.theme.LightBrown
import com.example.coffeshopjetpackcompose.ui.theme.TextGrey
import com.example.coffeshopjetpackcompose.ui.theme.Typography
import com.example.coffeshopjetpackcompose.ui.theme.White

@Composable
fun BrownButton(modifier: Modifier , text: String?, onClick: () -> Unit){
    Button(
        modifier = modifier,
        colors = ButtonDefaults.buttonColors(ButtonBrown),
        contentPadding = PaddingValues(vertical = 16.dp),
        shape = RoundedCornerShape(16.dp),
        onClick = onClick,
    ){
        Text(
            text = text!!,
            modifier = Modifier.background(ButtonBrown),
            style = Typography.titleMedium,
            fontSize = 16.sp
        )
    }
}

@Composable
fun TopBackBar(modifier: Modifier, text: String, iconId: Int? = null, onClick: () -> Unit){
    Row(modifier=modifier,
        horizontalArrangement = Arrangement.SpaceBetween) {
        Icon(
            painter = painterResource(id = R.drawable.back_arrow_icon),
            contentDescription = "Back Arrow",
            modifier= Modifier.padding(vertical = 10.dp,).clickable(enabled = true, onClick = onClick
            )
        )
        Text(text = text,
            fontSize = 16.sp,
            style = Typography.titleMedium,
            color = BackgroundBlack,
            modifier= Modifier.padding(vertical = 12.5.dp)
        )
        if(iconId ==null){
            Log.d("icon","icon is null")
        }else {
            Icon(
                painter = painterResource(id = iconId),
                contentDescription = "",
            )
        }
    }
}

@Composable
fun IconContainer(modifier: Modifier,iconId: Int){
    Box(modifier = Modifier
        .clip(RoundedCornerShape(12.dp))
        .background(color = LightBackground)
        .padding(12.dp )

    ) {
        Icon(painter = painterResource(iconId),
            contentDescription = "")

    }
}

@Composable
fun SelectableButton( text: String,
                      isSelected: Boolean,
                      onClick: () -> Unit,
                      modifier: Modifier = Modifier
){

        Button(
            modifier = modifier,
            colors = ButtonDefaults.buttonColors(
                containerColor = if (isSelected) LightBrown else Color(0xFFEDEDED),
                contentColor = if (isSelected) ButtonBrown else BackgroundBlack
            ),
            onClick = onClick,
            border = BorderStroke(1.dp, color = if (isSelected) ButtonBrown else Color(0xFFEDCDED)),
            shape = RoundedCornerShape(12.dp),

        ) {
            Text(
                text = text,
                style = Typography.bodyLarge,
                fontSize = 14.sp,
                color = if (isSelected) ButtonBrown else BackgroundBlack
            )
        }


    }


@Composable
fun BrownSelectableButtons(text: String,
                      isSelected: Boolean,
                      onClick: () -> Unit,
                           modifier: Modifier) {
//    Box(modifier= modifier.clip(RoundedCornerShape(12.dp)).background(TextGrey), contentAlignment = Alignment.Center) {
        if (isSelected) {
            Box(modifier = modifier.background(Color(0xFFEDEDED)), contentAlignment = Alignment.Center) {
                Button(
                    modifier = modifier,
                    onClick = onClick,
                    colors = ButtonDefaults.buttonColors(ButtonBrown),
                    contentPadding = PaddingValues(vertical = 8.dp),
                    shape = RoundedCornerShape(16.dp),
                ) {
                    Text(
                        text = text,
                        modifier = Modifier.background(ButtonBrown),
                        style = Typography.titleMedium,
                        fontSize = 16.sp
                    )
                }
            }
        } else {
            Box(modifier = modifier.background(Color(0xFFEDEDED)), contentAlignment = Alignment.Center) {
                Button(
                    modifier = modifier.fillMaxWidth(),
                    onClick = onClick,
                    colors = ButtonDefaults.buttonColors(TextGrey),
                    contentPadding = PaddingValues(vertical = 8.dp),
                    shape = RoundedCornerShape(16.dp),
                ) {
                    Text(
                        text = text,
                        color = BackgroundBlack,
                        modifier = modifier.background(TextGrey),
                        style = Typography.bodyLarge,
                        fontSize = 16.sp
                    )
                }
            }
//        }
    }
}

@Composable
fun EditButtons(text: String, iconId: Int, modifier: Modifier) {
//    Row (modifier = Modifier
//        .clip(shape = RoundedCornerShape(16.dp))
//        .border(BorderStroke(1.dp, Color(0xFFA2A2A2)))
//        .background(White),
//        verticalAlignment = Alignment.CenterVertically
//    ) {
//        Icon(painter = painterResource(iconId), contentDescription = text)
        Button(
        modifier = modifier,
        onClick = {},
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.White,
                contentColor = Color.Black
            ),
            border = BorderStroke(1.dp, Color(0xFFA2A2A2))

    ) {
         Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(4.dp)) {
             Icon(painter = painterResource(iconId), contentDescription = text)
             Text(
                 text = text,
                 color = BackgroundBlack,
                 modifier = Modifier.background(White),
                 style = Typography.bodyLarge,
                 fontSize = 12.sp
             )
         }
    }
}

@Composable
fun CircleButton(text: String, textColor: Color, modifier: Modifier){
    Box(
        modifier = modifier.clip(RoundedCornerShape(20.dp)).border(BorderStroke(1.dp, Color(0xFFF9F2ED))).padding(8.dp),
//        border = BorderStroke(1.dp, Color(0xFFF9F2ED)),

        contentAlignment = Alignment.Center,
    ){
        Text(text= text, fontSize = 24.sp, style = Typography.titleLarge)

    }
}

//}


