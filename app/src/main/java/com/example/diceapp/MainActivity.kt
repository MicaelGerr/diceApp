package com.example.diceapp

import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.focusModifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.modifier.modifierLocalConsumer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.diceapp.ui.theme.DiceAppTheme
import java.text.NumberFormat
import kotlin.math.round

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DiceAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    telaBill()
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

/*@Preview*/
@Composable
fun previwDice(){
    diceTela()
}

@Composable
fun diceTela(){
    var imageState by remember { mutableStateOf(0) }
    var mostrar by remember {mutableStateOf(false)}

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
                if(mostrar){
                    Text(
                        text = "O Valor tirado foi $imageState",
                        color = Color.Black
                    )
                }else{
                    Text(
                        text = ""
                    )
                }

                Button(
                    onClick = {
                        imageState = (1..6).random()
                        mostrar = if (mostrar == false) true else true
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

@Composable
fun telaBill(){
    var amountBil by remember { mutableStateOf("")}
    var tipPercentage by remember {mutableStateOf("")}
    var switchButton by remember {mutableStateOf(false)}
    var resultTip = ""
    Surface(
        modifier = Modifier.fillMaxSize()
            .verticalScroll(rememberScrollState()),
        color = Color.White
    ) {
        Box(
            modifier = Modifier.fillMaxSize()
        ) {
            Column(
                modifier = Modifier.fillMaxSize()
                    .align(Alignment.Center)
                    .padding(horizontal = 20.dp)
            ) {
                formatacaoTitulo("CalculatorTip")
                Spacer(
                    modifier = Modifier
                        .padding(10.dp)
                )
                numberTextField("Dinheiro",amountBil,{amountBil = it}, R.drawable.image_removebg_preview_2_,imeAction = ImeAction.Next)
                Spacer(
                    modifier = Modifier
                        .padding(10.dp)
                )
                numberTextField("Porcentagem",tipPercentage,{tipPercentage = it},R.drawable.image_removebg_preview_2_, imeAction = ImeAction.Done)
                Spacer(
                    modifier = Modifier.padding(10.dp)
                )
                linhaTextoBotao(switchButton, {switchButton = it})
                if(switchButton){
                    resultTip = calculateTip(amountBil.toDoubleOrNull(),tipPercentage.toDoubleOrNull(),switchButton)
                    Text(text = "$resultTip")
                }else{
                    Text(text="$resultTip")
                }
            }
        }
    }
}

private fun calculateTip(
    amount: Double?,
    tipPercent: Double?,
    switchButton: Boolean
): String
{
    if (amount == null || tipPercent == null){
        return NumberFormat.getNumberInstance().format(0)
    }
    var tip = tipPercent/100 * amount
    if(switchButton){
        tip = kotlin.math.ceil(tip)
    }
    return NumberFormat.getNumberInstance().format(tip)
}

@Composable
fun linhaTextoBotao(switchButton: Boolean,
                    onCheckChange: (Boolean)-> Unit
    ){
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            fontSize = 20.sp,
            text = "Texto"
        )
        Switch(
            checked = switchButton,
            onCheckedChange = onCheckChange

        )
    }
}

@Composable
fun formatacaoTitulo(titulo: String){
   Text(
       fontWeight = FontWeight.Bold,
       fontSize = 20.sp,
       text = titulo
   )
}
@Composable
fun numberTextField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    @DrawableRes icon: Int ,
    modifier: Modifier = Modifier,
    imeAction: ImeAction = ImeAction.Done
    ){
    TextField(
        label = {Text(text = label)},
        value = value,
        leadingIcon = { Icon(painter = painterResource(icon),
            contentDescription = null,
            modifier = Modifier.size(24.dp))},
        onValueChange = onValueChange,
        modifier = Modifier
            .padding()
            .fillMaxWidth(),
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Number,
            imeAction = imeAction
        )
    )

}


















