package com.example.diceapp

import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.diceapp.ui.theme.DiceAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DiceAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    diceTela()
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    DiceAppTheme {
        Greeting("Android")
    }
}

@Preview
@Composable
fun previwDice(){
    diceTela()
}

@Composable
fun diceTela(){
    var imageState by remember { mutableStateOf(1) }
    val imageResource = when(imageState){
        1->R.drawable.dice_1
        2-> R.drawable.dice_2
        3-> R.drawable.dice_3
        4->R.drawable.dice_4
        5->R.drawable.dice_5
        else -> R.drawable.dice_6
    }
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color.White
    ) {
        Box(
            modifier = Modifier.fillMaxSize()
                .padding(horizontal = 20.dp)
        ){
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Super Jogo do dado",
                    color = Color.Black,
                    fontWeight = FontWeight.Bold
                )
                Image(
                    painter = painterResource(imageResource),
                    contentScale = ContentScale.Fit,
                    contentDescription = null
                )
                Text(
                    text = "O Valor tirado foi $imageState",
                    color = Color.Black
                )
                Button(
                    onClick = {
                        imageState = (1..6).random()
                    },
                    colors = ButtonColors(containerColor = Color.Red,
                            contentColor = Color.Yellow ,
                            disabledContentColor = Color.Green,
                            disabledContainerColor = Color.Blue
                    )
                ) {
                    Text(
                        text = "Clique em mim"
                    )
                }
            }
        }
    }
}
