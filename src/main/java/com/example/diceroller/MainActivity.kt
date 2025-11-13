package com.example.diceroller

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.diceroller.ui.theme.DiceRollerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DiceRollerTheme {
                DiceRollerApp()

        }
    }
}
@Preview
@Composable
fun DiceRollerApp() {
    DiceWithButtonAndImage(modifier = Modifier
        .fillMaxSize()
        .wrapContentSize(Alignment.Center)
    )
}

@Composable
fun DiceWithButtonAndImage(modifier: Modifier = Modifier) {
    var result by remember { mutableStateOf(1) }
    val imageResource = when (result) {
        1 -> R.drawable.image_1
        2 -> R.drawable.image_3
        3 -> R.drawable.image_4
        4 -> R.drawable.image_5
        5 -> R.drawable.image_6
        else -> R.drawable.image__2
    }

    val textResource = when (result) {
        1 -> "Feijoada"
        2 -> "Sopa de mani"
        3 -> "Picadinho"
        4 -> "Salchipapa"
        5 -> "Pique macho"
        else -> "Espaguete"
    }

    Column (
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ){

        Text("sorteie um novo prato de comida:")
        Image(
            painter = painterResource(imageResource),
                    contentDescription = result.toString()
        )
        Spacer(modifier = Modifier.height(16.dp))

        Text(textResource)

        Spacer(modifier = Modifier.height(16.dp))

        Button (onClick = { result = (1..6).random()  }) {
            Text(stringResource(R.string.roll))
        }
    }
}

}