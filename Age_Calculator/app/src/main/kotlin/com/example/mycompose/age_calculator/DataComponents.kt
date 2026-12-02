package com.example.mycompose.age_calculator




import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.SelectableDates
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneOffset
import java.time.format.DateTimeFormatter
import java.util.Locale



val dateFormatter: DateTimeFormatter = DateTimeFormatter.ofPattern("dd MM yyyy", Locale.getDefault())

private fun LocalDate.toUtcMillis(): Long = atStartOfDay(ZoneOffset.UTC).toInstant().toEpochMilli()

private fun Long.toLocalDateUtc(): LocalDate = 
Instant.ofEpochMilli(this).atZone(ZoneOffset.UTC).toLocalDate()

@Composable
fun DateField(
		label: String,
		date: LocalDate?,
		onClick : () -> Unit,
		modifier: Modifier = Modifier
){
	OutlinedCard(onClick = onClick , modifier = modifier.fillMaxWidth()){
	Column(Modifier.padding(16.dp)){
		Text(
		text = label,
		style = MaterialTheme.typography.labelMedium,
		color = MaterialTheme.colorScheme.primary
		)
		
		Spacer(Modifier.height(4.dp))
		
		Text(
		    text = date?.format(dateFormatter) ?: "Tap to choose",
		    style = MaterialTheme.typography.titleLarge
		)
	}
	}
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DatePickerDialogHost(
        initalDate: LocalDate?,
        allowFuture: Boolean,
        onDateSelected: (LocalDate) -> Unit,
        onDismiss: ()  -> Unit
){
	
	val todayMillis = remember {LocalDate.now().toUtcMillis()
	val selectableDates = remember(allowFuture){
		object: SelectableDates {
			override fun isSelectableDate(utcTimeMillis: Long): Boolean =
			allowFuture || utcTimeMillis <= todayMillis
		}
	}
	
	val pickerState = rememberDatePickerState(
				initialSelectedDateMillis = initalDate?.toUtcMillis(),
				selectableDates = selectableDates
	)
	
	DatePickerDialog(
	  		onDismissRequest = onDismiss,
	  		confirmButton = {
	  			TextButton(onClick = {
	  				pickerState.selectedDateMillis?.let{ onDateSelected(it.toLocalDateUtc()) }
	  				onDismiss()
	  			}){Text("OK") }
	  		},
				dismissButton = {
					  TextButton(onClick = onDismiss){Text("Cancel") }
				}
	){
		DatePicker(state = pickerState)
	}
}