package com.code.vikashcompose.besic_components_practice

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.graphics.Brush
import com.code.vikashcompose.besic_components_practice.ui.theme.ComposeEmptyActivityTheme


import com.code.vikashcompose.besic_components_practice.TextDriveDemo_1
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        setContent {
            ComposeEmptyActivityTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Step1()
                    
                }
            }
        }
    }
}

@Composable
fun TextNewMethods(modifier: Modifier = Modifier){
	TextDriveDemo_1().SomeNewTextFunctions()
}
@Composable
fun TextGradientGray(){
	Text(
	"This is changing color text",
	fontSize = 20.sp,
	style = TextStyle(brush = Brush.linearGradient(listOf(Color.Red,Color.Blue)))
	)
	
	Text(
	"This is how some new thing was made",
	fontSize = 20.sp,
	style = TextStyle(brush = Brush.linearGradient(listOf(Color.Magenta,Color.Yellow)))
	)
	Text(
	"This is more Color i was using",
	fontSize = 20.sp,
	style = TextStyle(brush = Brush.linearGradient(listOf(Color.Blue,Color.Red,Color.Yellow)))
	)
}

@Composable
fun NewLineUnder(){
	Text("Simlify calculation and anylises of motions",textDecoration = TextDecoration.LineThrough)
	Text("It has mass but no size",textDecoration = TextDecoration.LineThrough,color = Color.Gray)
}

@Composable
fun Stape1B(modifier: Modifier = Modifier){
	Text("This is a New Power.",color = Color.Red)
	Text("This is a Green Color Text",color = Color(0xFF2E7D32))
}
@Composable

fun StapeLatterSpaceing(){
	Text("Vikash",letterSpacing = 2.sp)
	
	Text("Suman",letterSpacing = 4.sp)
}
@Composable
fun Stape1C(modifier: Modifier = Modifier){
	Text("Medium Size",fontSize = 20.sp)
	Text("Large Size",fontSize = 44.sp)
}


@Composable
fun Stepe1E(){
	Text("This is a New Style of Text",fontStyle = FontStyle.Italic)
	Text("This is a normal Mode Of text ",fontStyle = FontStyle.Normal)
}
@Composable
fun Stepe1D(modifier: Modifier = Modifier){
	Text("Bold Text using Some Text",fontWeight = FontWeight.Bold)
	Text("Light Text using Some Text",fontWeight = FontWeight.Light)
	Text("Costum Text using fontWeight ...",fontWeight = FontWeight(900))
}
@Composable
fun Stepe1G(){
	Text("Line one /n Line two",lineHeight = 30.sp)
	Text("Line Three /n Line Four",lineHeight = 30.sp)
}
@Composable
fun Stepe1F(){
	Text("This is a Default FontFamily",fontFamily = FontFamily.Default)
	Text("This is a SansSerif",fontFamily = FontFamily.SansSerif)
	Text("This Old Serif but ok",fontFamily = FontFamily.Serif)
	Text("Monospace is Good thing of fontFamily",fontFamily = FontFamily.Monospace)
	Text("Cursive is other is best thing ...",fontFamily = FontFamily.Cursive)
}
//Text("Some practice on this Components")
@Composable
fun TextAlignDemo()
{
	Text("Center",Modifier.fillMaxWidth(),textAlign = TextAlign.Center)
	Text("Start",Modifier.fillMaxWidth(),textAlign = TextAlign.Start)
	Text("End Text",Modifier.fillMaxWidth(),textAlign = TextAlign.End)
}
@Composable
fun Step1(modifier: Modifier = Modifier) {
    Column(
        modifier
            .padding(20.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Stape1A()
        Stape1B()
        Stape1C()
        StapeLatterSpaceing()
        Stepe1D()
        Stepe1E()
        Stepe1F()
        TextAlignDemo()
        Stepe1G()
        NewLineUnder()
        TextNewMethods()
        Stepe1AS()
        TextDriveTest1()
        TextGradientGray()
    }
}
@Composable
fun TextDriveTest1(){
   
				Text(
				"Showde",
				style = TextStyle(shadow = Shadow(Color.White,Offset(10f,10f),3f))
				)
				Text(
				"This a shadow text with big fontsize",
				 fontSize = 30.sp,
				  style = TextStyle(shadow = Shadow(Color.White,Offset.Zero,5f))
				)
				
				Text(
				"Vikash Kumar is Coder and Android Developer",
				fontSize = 15.sp,
				style = TextStyle(shadow = Shadow(Color.Red,Offset(4f,4f),3f))
				)
}
@Composable
fun Stape1A(modifier: Modifier = Modifier){
	  Text("Hello")
		Text(text = "Vikash")	
}
@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier.fillMaxSize(),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "Hello $name!"
        )
    }
}
@Composable
fun Stepe1AS(){
	Text("both a and b strick the ground with same velocity",textDecoration = TextDecoration.Underline)
	Text("Speed masure how fast an object , while velocity also includes directions",textDecoration = TextDecoration.Underline)
}
@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ComposeEmptyActivityTheme {
        Greeting("Android")
    }
}