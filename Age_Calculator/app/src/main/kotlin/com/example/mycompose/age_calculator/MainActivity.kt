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
import androidx.compose.material3.MaterialTheme
//Some Java Imports 
import java.time.LocalDate
import java.time.Period
import java.time.DateTimeException
import java.time.temporal.ChronoUnit
import com.example.mycompose.age_calculator.ui.theme.ComposeEmptyActivityTheme

//The final project is Starting Building on this Lined
data class AgeResult(
    val days: Int,
    val months: Int,
    val years: Int,
    val daysToBirthday: Long
)

fun calculateAge(birth: LocalDate,today: LocalDate = LocalDate.now()) : AgeResult{
  val p = Period.between(birth,today)
  val thisYear = birth.withYear(today.year)
  val nextBirthday = if(thisYear.isBefore(today)) thisYear.plusYears(1) else thisYear
  val daysLeft = ChronoUnit.DAYS.between(today,nextBirthday)
  return AgeResult(
        years = p.years,
        months = p.months,
        days = p.days,
        daysToBirthday = daysLeft
    )
}
@Composable
fun AgeCalculatorScreenVersion2(modifier: Modifier = Modifier){
  var day by remember{mutableStateOf("")}
  var month by remember{mutableStateOf("")}
  var year by remember{mutableStateOf("")}
  var result by remember{mutableStateOf<AgeResult?>(null)}
  var error by remember{mutableStateOf("")}
  
  
  
  Column(
  modifier = modifier
  .fillMaxSize()
  .padding(16.dp),
  horizontalAlignment = Alignment.CenterHorizontally,
  verticalArrangement = Arrangement.Center
  ){
    Text("Age Calculator",fontSize = 28.sp)
    Spacer(modifier = Modifier.height(24.dp))
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)){
    OutlinedTextField(
    value = day,
    onValueChange = {if(it.length <= 2 && it.all{c -> c.isDigit()}) day = it },
    label = {Text("Day") },
    singleLine = true,
    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
    modifier = Modifier.weight(1f)
    )
    
    OutlinedTextField(
    value = month,
    onValueChange = {if(it.length <= 2 && it.all{c -> c.isDigit()}) month = it},
    label = {Text("Month")},
    singleLine = true,
    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
    modifier = Modifier.weight(1f)
    )
    
    OutlinedTextField(
    value = year,
    onValueChange = {if(it.length <= 4 && it.all{c -> c.isDigit()}) year = it},
    label = {Text("Year")},
    singleLine = true,
    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
    modifier = Modifier.weight(1f)
    )
    }
    Spacer(modifier = Modifier.height(16.dp))
    
    Button(onClick = {
      val d = day.toIntOrNull()
      val m = month.toIntOrNull()
      val y = year.toIntOrNull()
      
      if(d == null || m == null ||y == null){
        error = "please fill day , month and year."
        result = null
      }else if(y < 1900){
        error = "Year must be 1900 or later"
        result = null
      }else{
        try{
         var birth = LocalDate.of(y,m,d) 
         if(birth.isAfter(LocalDate.now())){
           error = "Birth date cannot be in the future."
           result = null
         }else{
           error = ""
           result = calculateAge(birth)
         }
        }catch(e: DateTimeException){
          error = "This date does not exist."
          result = null
        }
      }
    }){
      Text("Calculate")
    }
    
    Spacer(modifier = Modifier.height(24.dp))
    
    if(error.isNotEmpty()){
      Text(error,color = MaterialTheme.colorScheme.error)
    }
    
    result?.let{ r ->
        Text("${r.years} years",fontSize = 32.sp)
        Text("${r.months} months, ${r.days} days,",fontSize = 18.sp)
    Spacer(modifier = Modifier.height(12.dp))
    if(r.daysToBirthday == 0L){
      Text("Happy Birthday today!")
    }else{
      Text("Next birthday in ${r.daysToBirthday} days")
    }
    }
  }
}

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
                AgeCalculatorScreenVersion2()
            }
        }
    }
}
