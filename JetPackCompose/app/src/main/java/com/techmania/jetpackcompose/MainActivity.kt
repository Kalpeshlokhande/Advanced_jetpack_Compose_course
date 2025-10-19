package com.techmania.jetpackcompose

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ButtonElevation
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role.Companion.Image
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.techmania.jetpackcompose.ui.theme.JetPackComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JetPackComposeTheme {
                Column() {
                    FilledButton ({Log.v("TAGY","You Clicked The Button")})
                    FilledTonal({ Log.v("TACY","You Clicked The Button")})
                    ElevatedButtonE({Log.v("TACY","You Clicked The Button")})
                    OutlinedButtonExample ({Log.v("TACY","You Clicked The Button")  })
                    MyTextField()
                    Counter()


                }

//                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
//                    Greeting(
//                        name = "Android",
//                        modifier = Modifier.padding(innerPadding)
//                    )
//                    displayImage(modifier = Modifier.padding(innerPadding))
//                    FilledButton( {Log.v("TACY","You Clicked The Button")})


//                }
            }
        }
    }
}

//@Composable
//fun Greeting(name: String, modifier: Modifier = Modifier) {
//
//
//
//
//
//    androidx.compose.foundation.layout.Column(
//        modifier = modifier
//            .fillMaxSize()
//            .padding(16.dp),
//        verticalArrangement = androidx.compose.foundation.layout.Arrangement.Center,
//        horizontalAlignment = androidx.compose.ui.Alignment.CenterHorizontally
//    ) {
//        Text(
//            text = "Hello $name!",
//            fontSize = 24.sp
//        )
//
//        Text(
//            text = "Hello Master Coding APP",
//            color = Color.Red,
//            fontFamily = FontFamily.Cursive,
//            textDecoration = TextDecoration.combine(
//                listOf(
//                    TextDecoration.LineThrough,
//                    TextDecoration.Underline
//                )
//            ),
//            textAlign = TextAlign.Center,
//            fontSize = 18.sp
//        )
//    }
//}



//@Composable
//fun Greeting(name:String,modifier: Modifier= Modifier){
//    Column (
//        modifier = Modifier
//            .padding(all = 16.dp)
//            .border(6.dp,Color.Red)
//            .padding(16.dp)
//            .border(16.dp,Color.Blue)
//            .padding(4.dp)
//    ){
//        Text(
//            text = "Hello Matser Coding App",
//            color = Color.Red,
//            fontSize = 48.sp,
//            modifier = Modifier.padding(start = 50.dp),
//            fontFamily = FontFamily.Serif,
//            fontStyle = FontStyle.Italic,
//            textDecoration = TextDecoration.combine(
//                listOf(
//                    TextDecoration.LineThrough,
//                    TextDecoration.Underline
//                )
//            )
//
//            )
//        Text(text = "Download it From PlayStore")
//    }
//}

//Image composable
//@Composable
//fun displayImage(modifier: Modifier = Modifier) {
//    val myPainter = painterResource(id = R.drawable.sheep)
//
//    Image(painter = myPainter,
//        contentDescription= "Mater Coding App Logo")
//
//}

//Button Compasable

@Composable
fun FilledButton(onClick:()->Unit) {
    Button(onClick = {onClick()

    }) {
        Text(
            text = "Click Me"
        )
    }

}

@Composable
fun FilledTonal(onClick: () -> Unit){
    FilledTonalButton(onClick = {onClick()}) {
        Text(text = "Filled Tonal Button")

    }
}

//3 elevated button
@Composable
fun ElevatedButtonE(onClick: () -> Unit){
    ElevatedButton(onClick = {onClick()},
        elevation = ButtonDefaults.buttonElevation(defaultElevation = 6.dp)

    ) {
        Text(text = "Elevated")
    }

}

//a Outlined Button
@Composable
fun OutlinedButtonExample(onClick: () -> Unit){
    OutlinedButton(onClick = {onClick()},
        ) {
        Text(text = "Outlined Button")
    }
}

//TextFied
@Composable
fun MyTextField(){
    var text by remember {
        mutableStateOf(TextFieldValue())
    }
    TextField(
        value = text,
        onValueChange ={
            newValue -> text = newValue
        }
    )
}

//State Managemnet
@Composable
fun Counter(){
    var count  = remember {
        mutableStateOf(0)
    }
    Column{
            Text("The Counter : $count.value")
            Button(onClick = { count.value++
                Log.v("Tagy","Counter Value: ${count.value}")
            }) {
                Text(text = "Increase Counter")
            }
    }
}



@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
//    Greeting("Android")
//    displayImage()
    Column() {
        FilledButton(onClick = {})
        FilledTonal(onClick = {})
        ElevatedButtonE(onClick = {})
        OutlinedButtonExample(onClick = {})
        MyTextField()
        Counter()
    }


}

