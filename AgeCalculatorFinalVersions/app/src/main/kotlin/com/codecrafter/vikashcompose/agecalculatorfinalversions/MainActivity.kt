package com.codecrafter.vikashcompose.agecalculatorfinalversions

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
//import com.example.mycompose.age_calculator.ui.theme.ComposeEmptyActivityTheme
import java.time.DateTimeException
import java.time.Instant
import java.time.LocalDate
import java.time.Period
import java.time.ZoneOffset
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit

import com.codecrafter.vikashcompose.agecalculatorfinalversions.ui.theme.ComposeEmptyActivityTheme


@Composable
fun ResultSection(
      details: AgeDetails,
      birth: LocalDate,
      asOf: LocalDate,
      isToday: Boolean
){
  val context = LocalContext.current
  val shortFormat = remember{
          DateTimeFormatter.ofPattern("d MMM yyyy")
  }
  val longFormat = remember{
          DateTimeFormatter.ofPattern("EEEE, d MMMM yyyy")
  }
  val weekdayFormatter = remember{
              DateTimeFormatter.ofPattern("EEEE")
  }
  
  
  ElevatedCard(
          modifier = Modifier.fillMaxSize(),
          colors = CardDefaults.elevatedCardColors(
                   containerColor = MaterialTheme.colorScheme.primaryContainer,
                   contentColor = MaterialTheme.colorScheme.onPrimaryContainer
          )
  ){
    Column(
            modifier = Modifier
                       .fillMaxWidth()
                       .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
    
    ){
      Text(
          text = if(isToday) "Your age today" else "Age on ${asOf.format(shortFormat)}",
          style = MaterialTheme.typography.titleMedium
      )
      Text(
      text = "${details.years}",
      style = MaterialTheme.typography.displayLarge,
      fontWeight = FontWeight.Bold
      )
      Text("years",style = MaterialTheme.typography.titleLarge)
      Spacer(modifier = Modifier.width(4.dp))
      Text(
      text = "${details.months} months, ${details.days} days",
      style = MaterialTheme.typography.titleMedium
      )
    }
  }
  
  
  ElevatedCard(modifier = Modifier.fillMaxWidth()){
    Column(
          modifier = Modifier
          .fillMaxWidth()
          .padding(16.dp),
          verticalArrangement = Arrangement.spacedBy(8.dp)
    ){
         Text("Next birthday",style = MaterialTheme.typography.titleMedium)
         when{
           details.totalDays == 0L -> Text(
           "This is the day of birth .")
           
           details.daysToBirthday == 0L -> Text(
           "Happy Birthday! Turning ${details.turningAge} today.",fontWeight = FontWeight.Bold)
           else -> Text("${details.daysToBirthday} days to go. "+"TurningAge ${details.turningAge} on ${details.nextBirthday.format(longFormat)}.")
         }
        // Text()
        // Text()
        
        LinearProgressIndicator(
        progress = {details.cycleProgress},
        modifier = Modifier.fillMaxWidth())
        Text(
        text = "${(details.cycleProgress * 100).toInt()}% of this year completed",
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
  }
  
  ElevatedCard(modifier = Modifier.fillMaxWidth()){
    Column(
         modifier = Modifier
         .fillMaxWidth()
         .padding(16.dp),
         verticalArrangement = Arrangement.spacedBy(8.dp)
    ){
    Text("About the birth date",style = MaterialTheme.typography.titleMedium)
    InfoRow("Date",birth.format(shortFormat))
    InfoRow("Born on a",birth.format(weekdayFormatter))
    InfoRow("Zodiac sign",details.zodiac)
      
    }
  }
  Text("Age in numbers",style = MaterialTheme.typography.titleMedium)
  val stats = listOf(
          "Months" to details.totalMonths,
          "Weeks" to details.totalWeeks,
          "Days" to details.totalDays,
          "Hours (approx.)" to details.totalHours,
          "Minutes (approx.)" to details.totalMinutes
  )
  stats.chunked(2).forEach{ rowItems ->
  Row(
     modifier = Modifier.fillMaxWidth(),
     horizontalArrangement = Arrangement.spacedBy(12.dp)
  ){
    rowItems.forEach{(label,value) ->
      StatTile(
      label = label,
      value = "%,d".format(value),
      modifier = Modifier.weight(1f)
      )
    }
    if(rowItems.size == 1){
      Spacer(modifier = Modifier.weight(1f))
    }
  }
  
  }
  
  
  
      OutlinedButton(
        onClick = {
            val text = "${if (isToday) "I am" else "On ${asOf.format(shortFormat)} I will be"} " +
                "${details.years} years, ${details.months} months and ${details.days} days old. " +
                "Next birthday in ${details.daysToBirthday} days!"
            val intent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_TEXT, text)
            }
            context.startActivity(Intent.createChooser(intent, "Share age"))
        },
        modifier = Modifier.fillMaxWidth()
    ) {
        Text("Share result")
    }
  
  
}




@Composable
fun InfoRow(label: String, value: String){
  Row(
      modifier = Modifier.fillMaxSize(),
      horizontalArrangement = Arrangement.SpaceBetween
  ){
    Text(label,color = MaterialTheme.colorScheme.onSurfaceVariant)
    Spacer(modifier = Modifier.width(12.dp))
    Text(value,fontWeight = FontWeight.Medium)
  }
}
@Composable
fun StatTile(label: String, value: String,modifier: Modifier = Modifier){
  ElevatedCard(modifier = Modifier){
    Column(modifier = Modifier.padding(12.dp)){
      Text(
           text = value,
           style = MaterialTheme.typography.titleLarge,
           fontWeight = FontWeight.Bold
      )
      Text(
           text = label,
           style = MaterialTheme.typography.bodySmall,
           color = MaterialTheme.colorScheme.onSurfaceVariant
      )
    }
  }
}



@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CalendarPickerDialog(
    initial: LocalDate,
    onDateSelected: (LocalDate) -> Unit,
    onDismiss: () -> Unit
) {
    // The calendar works with UTC milliseconds, so we convert both ways
    val state = rememberDatePickerState(
        initialSelectedDateMillis = initial.atStartOfDay(ZoneOffset.UTC).toInstant().toEpochMilli(),
        yearRange = 1900..2100
    )
    DatePickerDialog(
        onDismissRequest = onDismiss,
        confirmButton = {
            TextButton(onClick = {
                state.selectedDateMillis?.let { ms ->
                    onDateSelected(Instant.ofEpochMilli(ms).atZone(ZoneOffset.UTC).toLocalDate())
                }
                onDismiss()
            }) { Text("OK") }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        }
    ) {
        DatePicker(state = state)
    }
}


@Composable
fun DateInputRow(
    day: String,
    month: String,
    year: String,
    onDayChange: (String) -> Unit,
    onMonthChange: (String) -> Unit,
    onYearChange: (String) -> Unit
){
  Row(
  modifier = Modifier.fillMaxWidth(),
  horizontalArrangement = Arrangement.spacedBy(8.dp)
  ){
    OutlinedTextField(
    value = day,
    onValueChange = {if(it.length <= 2 && it.all{c -> c.isDigit()}) onDayChange(it)},
    label = {Text("Day")},
    singleLine = true,
    keyboardOptions = KeyboardOptions(
    keyboardType = KeyboardType.Number,
    imeAction = ImeAction.Next
    ),
    colors = fieldColor(),
    modifier = Modifier.weight(1f)
    )
    
    OutlinedTextField(
    value = month,
    onValueChange = {if(it.length <= 2 && it.all{c -> c.isDigit()}) onMonthChange(it)},
    label = {Text("Month")},
    singleLine = true,
    keyboardOptions = KeyboardOptions(
    keyboardType = KeyboardType.Number,
    imeAction = ImeAction.Next
    ),
    colors = fieldColor(),
    modifier = Modifier.weight(1f)
    )
    OutlinedTextField(
    value = year,
    onValueChange = {if(it.length <= 4 && it.all{c -> c.isDigit()}) onYearChange(it)},
    label = {Text("Year")},
    singleLine = true,
    keyboardOptions = KeyboardOptions(
    keyboardType = KeyboardType.Number,
    imeAction = ImeAction.Done
    ),
    colors = fieldColor(),
    modifier = Modifier.weight(1.3f)
    )
  }
}
@Composable
private fun fieldColor() = OutlinedTextFieldDefaults.colors(
focusedTextColor = MaterialTheme.colorScheme.onSurface,
unfocusedTextColor = MaterialTheme.colorScheme.onSurface
)


private const val PREFS_NAME = "age_prefs"
private const val KEY_BIRTH = "birth_date"

fun saveBirth(context: Context , date: LocalDate){
  context.getSharedPreferences(PREFS_NAME,Context.MODE_PRIVATE).edit().putString(KEY_BIRTH,date.toString()).apply()
}

fun loadBirth(context: Context): LocalDate?{
  val text = context.getSharedPreferences(PREFS_NAME,Context.MODE_PRIVATE).getString(KEY_BIRTH,null) ?: return null
  
  return runCatching{
    LocalDate.parse(text)
  }.getOrNull()
}

fun clearBirth(context: Context){
  context.getSharedPreferences(PREFS_NAME,Context.MODE_PRIVATE).edit().remove(KEY_BIRTH).apply()
}

fun zodiacOf(date: LocalDate): String{
  val d = date.dayOfMonth
  return when(date.monthValue){
    1 -> if (d >= 20) "Aquarius" else "Capricorn"
        2 -> if (d >= 19) "Pisces" else "Aquarius"
        3 -> if (d >= 21) "Aries" else "Pisces"
        4 -> if (d >= 20) "Taurus" else "Aries"
        5 -> if (d >= 21) "Gemini" else "Taurus"
        6 -> if (d >= 21) "Cancer" else "Gemini"
        7 -> if (d >= 23) "Leo" else "Cancer"
        8 -> if (d >= 23) "Virgo" else "Leo"
        9 -> if (d >= 23) "Libra" else "Virgo"
        10 -> if (d >= 23) "Scorpio" else "Libra"
        11 -> if (d >= 22) "Sagittarius" else "Scorpio"
        else -> if (d >= 22) "Capricorn" else "Sagittarius"
  }
}
fun pareseDate(day: String ,month: String, year: String): Pair<LocalDate?,String>{
  
  val d = day.toIntOrNull()
  val m = month.toIntOrNull()
  val y = year.toIntOrNull()
  
  if(d == null || m == null || y == null){
    return Pair(null,"Please fill day , month and year .")
  }
  if( y < 1900){
    return Pair(null,"Your date of birth must be 1900 or Later .")
  }
  
  return try{
    Pair(LocalDate.of(y,m,d),"")
  }catch(e: DateTimeException){
    Pair(null,"This date does not exist .")
  }
}

fun calculateAge(birth: LocalDate , asOf: LocalDate = LocalDate.now()) : AgeDetails{
  val p = Period.between(birth,asOf)
  val thisYear = birth.withYear(asOf.year)
  val nextBirthday = if(thisYear.isBefore(asOf)) thisYear.plusYears(1) else thisYear
  val daysLeft = ChronoUnit.DAYS.between(asOf,nextBirthday)
  
  val lastBirthday = nextBirthday.minusYears(1)
  val cycleDays = ChronoUnit.DAYS.between(lastBirthday,nextBirthday).toFloat()
  
  val passedDays = ChronoUnit.DAYS.between(lastBirthday,asOf).toFloat()
  
  val totalDays = ChronoUnit.DAYS.between(birth,asOf)
  
  
  return AgeDetails(
          years = p.years,
          months = p.months,
          days = p.days,
          totalMonths = p.toTotalMonths(),
          totalWeeks = totalDays / 7,
          totalDays = totalDays,
          totalHours = totalDays * 24,
          totalMinutes = totalDays * 24 * 60,
          nextBirthday = nextBirthday,
          daysToBirthday = daysLeft,
          turningAge = nextBirthday.year - birth.year,
          cycleProgress = (passedDays / cycleDays).coerceIn(0f,1f),
          zodiac = zodiacOf(birth)
  )
}
data class AgeDetails(
    val years: Int,
    val months: Int,
    val days:Int,
    val totalMonths: Long,
    val totalWeeks: Long,
    val totalDays: Long,
    val totalHours: Long,
    val totalMinutes: Long,
    val nextBirthday: LocalDate,
    val daysToBirthday: Long,
    val turningAge: Int,
    val cycleProgress: Float,
    val zodiac: String
)


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
       // enableEdgeToEdge()
        setContent {
            ComposeEmptyActivityTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                   // StatTile("12 months and some days","26")
                   
                   InfoRow("12 Months","26")
                }
            }
        }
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