package com.example.mycompose.age_calculator

import java.time.LocalDate
import java.time.Period
import java.time.temporal.ChronoUnit
import java.time.DayOfWeek
import java.time.Month

data class AgeResult(
    val years: Int,
    val months: Int,
    val days: Int,
    val totalMonths: Long,
    val totalWeeks: Long,
    val totalDays: Long,
    val totalHours: Long,
    val totalMinutes: Long,
    val totalSeconds: Long
)

fun calculateAge(birthDate: LocalDate , asOfDate: LocalDate):
AgeResult {
	val period = Period.between(birthDate , asOfDate)
	val totalDays = ChronoUnit.DAYS.between(birthDate,asOfDate)
	
	return AgeResult(
	   years = period.years,
	   months = period.months,
	   days = period.days,
	   totalMonths = ChronoUnit.MONTHS.between(birthDate,asOfDate),
	   totalWeeks = ChronoUnit.WEEKS.between(birthDate,asOfDate),
	   totalDays = totalDays,
	   totalHours = totalDays * 24,
	   totalMinutes = totalDays * 24 * 60,
	   totalSeconds = totalDays * 24 * 60 * 60
	)
}

data class NextBirthday(
     val date: LocalDate,
     val daysLeft: Long,
     val dayOfWeek: DayOfWeek,
     val turningAge: Int
)

fun nextBirthday(birthDate: LocalDate , today: LocalDate) : NextBirthday{
	var next = birthDate.withYear(today.year)
	if(next.isBefore(today)){
		next = birthDate.withYear(today.year + 1)
	}
	
	return NextBirthday(
  	date = next,
  	daysLeft = ChronoUnit.DAYS.between(today,next),
  	dayOfWeek = next.dayOfWeek,
  	turningAge = next.year - birthDate.year
	)
}



fun zodiacSing(date: LocalDate): String{
	val d = date.dayOfMonth
	return when (date.month) {
        Month.JANUARY -> if (d <= 19) "Capricorn" else "Aquarius"
        Month.FEBRUARY -> if (d <= 18) "Aquarius" else "Pisces"
        Month.MARCH -> if (d <= 20) "Pisces" else "Aries"
        Month.APRIL -> if (d <= 19) "Aries" else "Taurus"
        Month.MAY -> if (d <= 20) "Taurus" else "Gemini"
        Month.JUNE -> if (d <= 20) "Gemini" else "Cancer"
        Month.JULY -> if (d <= 22) "Cancer" else "Leo"
        Month.AUGUST -> if (d <= 22) "Leo" else "Virgo"
        Month.SEPTEMBER -> if (d <= 22) "Virgo" else "Libra"
        Month.OCTOBER -> if (d <= 22) "Libra" else "Scorpio"
        Month.NOVEMBER -> if (d <= 21) "Scorpio" else "Sagittarius"
        Month.DECEMBER -> if (d <= 21) "Sagittarius" else "Capricorn"
    }
    
 }
 
 data class AgeReport(
      val birthDate: LocalDate,
      val age: AgeResult,
      val next: NextBirthday,
      val bornDay: DayOfWeek,
      val zodiac: String
 )
 
 fun buildReport(birthDate: LocalDate , asOfDate: LocalDate) = AgeReport(
  		birthDate = birthDate,
  		age = calculateAge(birthDate , asOfDate),
  		next = nextBirthday(birthDate, asOfDate),
  		bornDay = birthDate.dayOfWeek,
  		zodiac = zodiacSing(birthDate)
 )
 
 
 fun main(){
 	val result = buildReport(LocalDate.of(2011,8,28),LocalDate.of(2026,11,22))
 	
 	println(result)
 }
