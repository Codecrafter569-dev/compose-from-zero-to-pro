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
import com.codecrafter.vikashcompose.agecalculatorfinalversions.ui.theme.ComposeEmptyActivityTheme

import java.time.DateTimeException
import java.time.Instant
import java.time.LocalDate
import java.time.Period
import java.time.ZoneOffset
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit

// =====================================================================
// PART 1: LOGIC (no UI here, so it is easy to test)
// =====================================================================

data class AgeDetails(
    val years: Int,
    val months: Int,
    val days: Int,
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

/** Age of someone born on [birth], measured on the date [asOf]. */
fun calculateAge(birth: LocalDate, asOf: LocalDate = LocalDate.now()): AgeDetails {
    val p = Period.between(birth, asOf)

    // For 29 Feb births, Java uses 28 Feb in non-leap years
    
    val thisYear = birth.withYear(asOf.year)
    val nextBirthday = if (thisYear.isBefore(asOf)) thisYear.plusYears(1) else thisYear
    val daysLeft = ChronoUnit.DAYS.between(asOf, nextBirthday)
    val lastBirthday = nextBirthday.minusYears(1)
    val cycleDays = ChronoUnit.DAYS.between(lastBirthday, nextBirthday).toFloat()
    val passedDays = ChronoUnit.DAYS.between(lastBirthday, asOf).toFloat()
    val totalDays = ChronoUnit.DAYS.between(birth, asOf)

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
        cycleProgress = (passedDays / cycleDays).coerceIn(0f, 1f),
        zodiac = zodiacOf(birth)
    )
}

/** Turns three text boxes into a date, or gives a clear error message. */
fun parseDate(day: String, month: String, year: String): Pair<LocalDate?, String> {
    val d = day.toIntOrNull()
    val m = month.toIntOrNull()
    val y = year.toIntOrNull()
    if (d == null || m == null || y == null) {
        return Pair(null, "Please fill day, month and year.")
    }
    if (y < 1900) {
        return Pair(null, "Year must be 1900 or later.")
    }
    return try {
        Pair(LocalDate.of(y, m, d), "")
    } catch (e: DateTimeException) {
        Pair(null, "This date does not exist.")
    }
}

fun zodiacOf(date: LocalDate): String {
    val d = date.dayOfMonth
    return when (date.monthValue) {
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

// =====================================================================
// PART 2: SAVING THE BIRTH DATE (so the app remembers it next time)
// =====================================================================

private const val PREFS_NAME = "age_prefs"
private const val KEY_BIRTH = "birth_date"

fun saveBirth(context: Context, date: LocalDate) {
    context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        .edit().putString(KEY_BIRTH, date.toString()).apply()
}

fun loadBirth(context: Context): LocalDate? {
    val text = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        .getString(KEY_BIRTH, null) ?: return null
    return runCatching { LocalDate.parse(text) }.getOrNull()
}

fun clearBirth(context: Context) {
    context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        .edit().remove(KEY_BIRTH).apply()
}

// =====================================================================
// PART 3: SMALL REUSABLE UI PIECES
// =====================================================================

@Composable
private fun fieldColors() = OutlinedTextFieldDefaults.colors(
    // Dark text so the typed numbers are easy to read
    focusedTextColor = MaterialTheme.colorScheme.onSurface,
    unfocusedTextColor = MaterialTheme.colorScheme.onSurface
)

@Composable
fun DateInputRow(
    day: String,
    month: String,
    year: String,
    onDayChange: (String) -> Unit,
    onMonthChange: (String) -> Unit,
    onYearChange: (String) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        OutlinedTextField(
            value = day,
            onValueChange = { if (it.length <= 2 && it.all { c -> c.isDigit() }) onDayChange(it) },
            label = { Text("Day") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number,
                imeAction = ImeAction.Next
            ),
            colors = fieldColors(),
            modifier = Modifier.weight(1f)
        )
        OutlinedTextField(
            value = month,
            onValueChange = { if (it.length <= 2 && it.all { c -> c.isDigit() }) onMonthChange(it) },
            label = { Text("Month") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number,
                imeAction = ImeAction.Next
            ),
            colors = fieldColors(),
            modifier = Modifier.weight(1f)
        )
        OutlinedTextField(
            value = year,
            onValueChange = { if (it.length <= 4 && it.all { c -> c.isDigit() }) onYearChange(it) },
            label = { Text("Year") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number,
                imeAction = ImeAction.Done
            ),
            colors = fieldColors(),
            modifier = Modifier.weight(1.3f)
        )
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
fun StatTile(label: String, value: String, modifier: Modifier = Modifier) {
    ElevatedCard(modifier = modifier) {
        Column(modifier = Modifier.padding(12.dp)) {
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

@Composable
fun InfoRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Spacer(modifier = Modifier.width(12.dp))
        Text(value, fontWeight = FontWeight.Medium)
    }
}

// =====================================================================
// PART 4: RESULT SECTION
// =====================================================================

@Composable
fun ResultSection(
    details: AgeDetails,
    birth: LocalDate,
    asOf: LocalDate,
    isToday: Boolean
) {
    val context = LocalContext.current
    val shortFormat = remember { DateTimeFormatter.ofPattern("d MMM yyyy") }
    val longFormat = remember { DateTimeFormatter.ofPattern("EEEE, d MMMM yyyy") }
    val weekdayFormat = remember { DateTimeFormatter.ofPattern("EEEE") }

    // Big age card
    ElevatedCard(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.elevatedCardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            contentColor = MaterialTheme.colorScheme.onPrimaryContainer
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = if (isToday) "Your age today" else "Age on ${asOf.format(shortFormat)}",
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                text = "${details.years}",
                style = MaterialTheme.typography.displayLarge,
                fontWeight = FontWeight.Bold
            )
            Text("years", style = MaterialTheme.typography.titleLarge)
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = "${details.months} months, ${details.days} days",
                style = MaterialTheme.typography.titleMedium
            )
        }
    }

    // Birthday countdown card
    ElevatedCard(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text("Next birthday", style = MaterialTheme.typography.titleMedium)
            when {
                details.totalDays == 0L -> Text("This is the day of birth.")
                details.daysToBirthday == 0L ->
                    Text(
                        "Happy Birthday! Turning ${details.turningAge} today.",
                        fontWeight = FontWeight.Bold
                    )
                else -> Text(
                    "${details.daysToBirthday} days to go. " +
                        "Turning ${details.turningAge} on ${details.nextBirthday.format(longFormat)}."
                )
            }
            LinearProgressIndicator(
                progress = { details.cycleProgress },
                modifier = Modifier.fillMaxWidth()
            )
            Text(
                text = "${(details.cycleProgress * 100).toInt()}% of this year completed",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }

    // Facts card
    ElevatedCard(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text("About the birth date", style = MaterialTheme.typography.titleMedium)
            InfoRow("Date", birth.format(shortFormat))
            InfoRow("Born on a", birth.format(weekdayFormat))
            InfoRow("Zodiac sign", details.zodiac)
        }
    }

    // Numbers grid
    Text("Age in numbers", style = MaterialTheme.typography.titleMedium)
    val stats = listOf(
        "Months" to details.totalMonths,
        "Weeks" to details.totalWeeks,
        "Days" to details.totalDays,
        "Hours (approx.)" to details.totalHours,
        "Minutes (approx.)" to details.totalMinutes
    )
    stats.chunked(2).forEach { rowItems ->
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            rowItems.forEach { (label, value) ->
                StatTile(
                    label = label,
                    value = "%,d".format(value),
                    modifier = Modifier.weight(1f)
                )
            }
            if (rowItems.size == 1) {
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

// =====================================================================
// PART 5: MAIN SCREEN
// =====================================================================

@Composable
fun AgeCalculatorApp(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val saved = remember { loadBirth(context) }

    // What the user types (rememberSaveable keeps it after rotation)
    var day by rememberSaveable { mutableStateOf(saved?.dayOfMonth?.toString() ?: "") }
    var month by rememberSaveable { mutableStateOf(saved?.monthValue?.toString() ?: "") }
    var year by rememberSaveable { mutableStateOf(saved?.year?.toString() ?: "") }

    var useOtherDate by rememberSaveable { mutableStateOf(false) }
    var asDay by rememberSaveable { mutableStateOf("") }
    var asMonth by rememberSaveable { mutableStateOf("") }
    var asYear by rememberSaveable { mutableStateOf("") }

    var error by rememberSaveable { mutableStateOf("") }

    // The dates that were actually calculated, stored as text like "2011-01-01"
    var birthIso by rememberSaveable { mutableStateOf(saved?.toString() ?: "") }
    var asOfIso by rememberSaveable { mutableStateOf("") }

    // 0 = calendar closed, 1 = picking birth date, 2 = picking comparison date
    var pickerTarget by remember { mutableIntStateOf(0) }

    // The result is worked out from the saved dates
    val birthDate = remember(birthIso) { runCatching { LocalDate.parse(birthIso) }.getOrNull() }
    val asOfDate = remember(asOfIso) {
        runCatching { LocalDate.parse(asOfIso) }.getOrNull() ?: LocalDate.now()
    }
    val details = remember(birthDate, asOfDate) {
        birthDate?.let { calculateAge(it, asOfDate) }
    }

    fun onCalculate() {
        val today = LocalDate.now()
        val (birth, birthError) = parseDate(day, month, year)
        var message = ""
        var asOfText = ""

        if (birth == null) {
            message = birthError
        } else if (birth.isAfter(today)) {
            message = "Birth date cannot be in the future."
        } else if (useOtherDate) {
            val (asOf, asOfError) = parseDate(asDay, asMonth, asYear)
            if (asOf == null) {
                message = "Second date: $asOfError"
            } else if (asOf.isBefore(birth)) {
                message = "The second date must be on or after the birth date."
            } else {
                asOfText = asOf.toString()
            }
        }

        if (message.isEmpty() && birth != null) {
            error = ""
            birthIso = birth.toString()
            asOfIso = asOfText
            saveBirth(context, birth)
        } else {
            error = message
            birthIso = ""
            asOfIso = ""
        }
    }

    fun onClear() {
        day = ""
        month = ""
        year = ""
        asDay = ""
        asMonth = ""
        asYear = ""
        useOtherDate = false
        error = ""
        birthIso = ""
        asOfIso = ""
        clearBirth(context)
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .imePadding()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Age Calculator",
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "Find your exact age, your next birthday and more.",
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        // Input card
        ElevatedCard(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text("Date of birth", style = MaterialTheme.typography.titleMedium)
                DateInputRow(
                    day = day,
                    month = month,
                    year = year,
                    onDayChange = { day = it },
                    onMonthChange = { month = it },
                    onYearChange = { year = it }
                )
                TextButton(onClick = { pickerTarget = 1 }) {
                    Text("Pick from calendar")
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Switch(
                        checked = useOtherDate,
                        onCheckedChange = { useOtherDate = it }
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Text("Check age on a different date")
                }

                if (useOtherDate) {
                    DateInputRow(
                        day = asDay,
                        month = asMonth,
                        year = asYear,
                        onDayChange = { asDay = it },
                        onMonthChange = { asMonth = it },
                        onYearChange = { asYear = it }
                    )
                    TextButton(onClick = { pickerTarget = 2 }) {
                        Text("Pick from calendar")
                    }
                }

                if (error.isNotEmpty()) {
                    Text(error, color = MaterialTheme.colorScheme.error)
                }

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(
                        onClick = { onCalculate() },
                        modifier = Modifier.weight(1f)
                    ) { Text("Calculate") }
                    OutlinedButton(
                        onClick = { onClear() },
                        modifier = Modifier.weight(1f)
                    ) { Text("Clear") }
                }
            }
        }

        if (details != null && birthDate != null) {
            ResultSection(
                details = details,
                birth = birthDate,
                asOf = asOfDate,
                isToday = asOfIso.isEmpty()
            )
        }
    }

    // Calendar pop-up
    if (pickerTarget != 0) {
        val startDate = if (pickerTarget == 1) {
            parseDate(day, month, year).first ?: LocalDate.of(2000, 1, 1)
        } else {
            parseDate(asDay, asMonth, asYear).first ?: LocalDate.now()
        }
        CalendarPickerDialog(
            initial = startDate,
            onDateSelected = { picked ->
                if (pickerTarget == 1) {
                    day = picked.dayOfMonth.toString()
                    month = picked.monthValue.toString()
                    year = picked.year.toString()
                } else {
                    asDay = picked.dayOfMonth.toString()
                    asMonth = picked.monthValue.toString()
                    asYear = picked.year.toString()
                }
            },
            onDismiss = { pickerTarget = 0 }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun AgeCalculatorAppPreview() {
    ComposeEmptyActivityTheme {
        AgeCalculatorApp()
    }
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.light(
                android.graphics.Color.TRANSPARENT,
                android.graphics.Color.TRANSPARENT
            )
        )
        setContent {
            ComposeEmptyActivityTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    AgeCalculatorApp(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}



/*
keystore paswaord = "VikashCode13idbHellkey"


*/