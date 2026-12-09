package com.example.mycompose.age_calculator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.height 
import androidx.compose.foundation.layout.Spacer

import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.dp

import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.ui.Alignment


//For Remember able state of the Objects imports
import androidx.compose.runtime.remember 
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf 
import androidx.compose.runtime.getValue
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Button
import androidx.compose.ui.text.input.KeyboardType

//Some Java Imports 
import java.time.LocalDate
import java.time.Period
import java.time.DateTimeException
import com.example.mycompose.age_calculator.ui.theme.ComposeEmptyActivityTheme


fun validateAndCalculate(day: String ,month: String ,year: String): Pair<Period?,String>{
  val d = day.toIntOrNull()
  val m = month.toIntOrNull()
  val y = year.toIntOrNull()
  if(d == null || m == null || y == null){
    return Pair(null,"Year must be 1900 or later.")
  }
  
  if(y < 1900){
    return Pair(null,"Year must be 1900 or later.")
  }
  
  return try{
    val birth = LocalDate.of(y,m,d)
    if(birth.isAfter(LocalDate.now())){
      Pair(null,"birth date cannot be in future")
    }else{
      Pair(Period.between(birth,LocalDate.now()),"")
    }
  }catch(e: DateTimeException){
    Pair(null,"This date does not exits.")
  }
}

@Composable
fun SimpleCalculator(){
  var day by remember{ mutableStateOf("") }
  var month by remember{ mutableStateOf("") }
  var year by remember{ mutableStateOf("") }
  var result by remember{ mutableStateOf("") }
  
  OutlinedTextField(value = day , onValueChange = {day = it},label = {Text("Day")})
  
  OutlinedTextField(value = month , onValueChange = {month = it},label = {Text("Month")})
  
  OutlinedTextField(value = year , onValueChange = {year = it}, label = {Text("Year")})
  
  Button(onClick = {
    val birth = LocalDate.of(year.toInt(),month.toInt(),day.toInt())
    val p = Period.between(birth,LocalDate.now())
    result = "${p.years} years, ${p.months} months, ${p.days} days"
  }){
    Text("Calculate")
  }
  
  Text(result)
}

fun calculatorAge(birth: LocalDate , today: LocalDate = LocalDate.now()) : Period{
  return Period.between(birth,today)
}

fun describeAge(birth: LocalDate , today: LocalDate): String {
  val p = Period.between(birth,today)
  return "${p.years} years, ${p.months} months, ${p.days} days"
}

@Composable
fun DayInput(modifier: Modifier = Modifier){
  var day by remember{mutableStateOf("")}
  
  OutlinedTextField(
  value = day,
  onValueChange = { newText ->
      if(newText.length <= 2 && newText.all{it.isDigit()}){
        day = newText
      }
  },
  label = {Text("Day") },
  singleLine = true,
  keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
  )
}
@Composable
fun AgeCalculatorScreen(modifier: Modifier = Modifier){
  Column(
  modifier = modifier
  .fillMaxSize()
  .padding(16.dp),
  horizontalAlignment = Alignment.CenterHorizontally,
  verticalArrangement = Arrangement.Center
  ){
    Text("Date of Barth :",fontSize = 28.sp)
    Spacer(modifier = Modifier.height(24.dp))
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)){
      Text("Day")
      Text("Month")
      Text("Year")
    }
    
  //  DayInput()
  }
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

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ComposeEmptyActivityTheme {
        Greeting("Android")
    }
}



class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposeEmptyActivityTheme {
                AgeCalculatorScreen()
            }
        }
    }
}
