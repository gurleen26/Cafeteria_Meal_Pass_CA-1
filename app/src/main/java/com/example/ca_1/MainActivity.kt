package com.example.ca_1

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ca_1.ui.theme.CA_1Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CafeteriaMealPass()
        }
    }
}
@Preview(showBackground = true, widthDp = 400, heightDp = 800)
@Composable
fun CafeteriaMealPass()
{
    Column(
        modifier = Modifier.fillMaxSize().padding(20.dp),
        verticalArrangement = Arrangement.SpaceEvenly,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Image(
            painter = painterResource(id = R.drawable.profile),
            contentDescription = null)

        val name = remember {mutableStateOf("")}
        Text("Your Name", fontSize = 18.sp, fontWeight = FontWeight.Bold)
        TextField(
            value = name.value,
            onValueChange = { name.value = it },
            label = { Text("Enter your name") }
        )

        val regNo = remember {mutableStateOf("")}
        Text("Registration No", fontSize = 18.sp, fontWeight = FontWeight.Bold)
        TextField(
            value = regNo.value,
            onValueChange = { regNo.value = it },
            label = { Text("Enter your registration number") }
        )

        val meal = remember { mutableStateOf("") }
        Text("Meal Plan", fontSize = 18.sp, fontWeight = FontWeight.Bold)
        TextField(
            value = meal.value,
            onValueChange = { meal.value = it },
            label = { Text("Daily/Weekly/Monthly") }
        )

        val fee = remember { mutableStateOf("") }
        Text("Fee Amount", fontSize = 18.sp, fontWeight = FontWeight.Bold)
        TextField(
            value = fee.value,
            onValueChange = { fee.value = it },
            placeholder = { Text("Enter amount") }
        )

        Button(
            onClick = { }, colors = ButtonDefaults.buttonColors(
                contentColor = androidx.compose.ui.graphics.Color.White,
                containerColor = androidx.compose.ui.graphics.Color.Blue), enabled = true
        ) {
            Text("Get Meal Pass", fontSize = 18.sp)
        }
    }
}