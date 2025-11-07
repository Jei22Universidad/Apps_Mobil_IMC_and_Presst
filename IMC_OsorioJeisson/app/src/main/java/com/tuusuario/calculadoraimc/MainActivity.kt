package com.tuusuario.calculadoraimc

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.tuusuario.calculadoraimc.iu.theme.CalculadoraimcTheme
import com.tuusuario.calculadoraimc.ui.ImcScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CalculadoraimcTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                ) {
                    ImcScreen()
                }
            }
        }
    }
}


//@Composable
//fun Greeting(name: String, modifier: Modifier = Modifier) {
  //  Text(
    //    text = "Hello $name!",
     //   modifier = modifier
   // )
//}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ImcScreen()
    //CalculadoraimcTheme {
    //    Greeting("Android")

   // }
}