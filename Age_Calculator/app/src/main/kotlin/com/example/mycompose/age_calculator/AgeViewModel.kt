package com.example.mycompose.age_calculator

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.time.LocalDate



data class AgeUiState(
		val birthDate: LocalDate? = null,
		val asOfDate: LocalDate = LocalDate.now(),
		val report: AgeReport? = null,
		val error: String? = null
)


class AgeViewModel : ViewModel(){
	
	
			 private val _state = MutableStateFlow(AgeUiState())
			 val state: StateFlow<AgeUiState>  = _state.asStateFlow()
			 
			 fun onBirthDateSelected(date: LocalDate){
			 	_state.update{it.copy(birthDate = date , report = null ,error = null) }
			 }
			 
			 fun onAsOfDateSelected(date: LocalDate){
			 	_state.update{it.copy(asOfDate = data , report = null , error = null) }
			 }
			 
			 fun calculate(){
			 	val current = _state.value
			 	val birth = current.birthDate
			 	when{
			 		birth == null -> _state.update{
			 			it.copy(error = "Please choose your date of birth.")
			 		}
			 		birth.isAfter(current.asOfDate) -> _state.update{
			 			it.copy(report = null , error = "Date of birth cannot be after the calculate date.")
			 		}
			 		else -> _state.update{
			 			  it.copy(report = buildReport(birth,current.asOfDate), error = null)
			 		}
			 	}
			 }
			 
		fun reset(){
			_state.value = AgeUiState()
		}
}