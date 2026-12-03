package com.code.vikashcompose.besic_components_practice

import androidx.compose.runtime.Composable
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.ui.Modifier

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.ui.unit.sp

import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.material3.MaterialTheme

import androidx.compose.ui.text.withStyle
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.graphics.Color

import androidx.compose.ui.text.ParagraphStyle

import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.TextLinkStyles

import androidx.compose.ui.text.withLink
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.font.FontFamily
import com.code.vikashcompose.besic_components_practice.R

class TextDriveDemo_1{
	
	
	@Composable
	fun SomeNewTextFunctions(modifier : Modifier = Modifier){
		
		Column(){
		
	  	Text("The new Class is Working full perfact .")
			Text("This is a new repeated Text .".repeat(20),maxLines = 5)
			Text("How to manage some new Things.".repeat(20),maxLines = 6)
			Text("Which of the following is best phone for gaming.".repeat(24),maxLines = 6)
			Text("Shite on the mage",minLines = 4)
			Text("How to manage your body",minLines = 2)
			
			Text("How to mage a vip pass.".repeat(20))
			Text("How to mange this things."
			.repeat(20),
			maxLines = 1,
			overflow = TextOverflow.Ellipsis
			)
			Text("we are going a new toun .".repeat(20),
			maxLines = 1,
			overflow = TextOverflow.Clip
			)
			Text("Very long text ".repeat(30),softWrap = false)
			Text("Very long Text is exiting".repeat(30),softWrap = true)
			Text(" I am happy for that who are you.".repeat(30),softWrap = false)
			
			
			
			Text("Headline",style = MaterialTheme.typography.headlineLarge)
			Text("Title",style = MaterialTheme.typography.titleMedium)
			Text("Body",style = MaterialTheme.typography.bodyLarge)
			Text("Label",style = MaterialTheme.typography.labelSmall)
			Text("Title is Large",style = MaterialTheme.typography.titleLarge)
			Text("Body is Small",style = MaterialTheme.typography.bodySmall)
			Text("Lable is Mdeiums",style = MaterialTheme.typography.labelMedium)
			
			Text(buildAnnotatedString{
				append("Hello/n")
				append("Hii/n")
				append("How manage this things/n")
				withStyle(SpanStyle(color = Color.Red , fontWeight = FontWeight.Bold)){
				append("This is new Style ok i thing it is Good./n")
				append("I have a some new Comand")
				}
				append("Differnet between color and not Color ./n")
			})
			
			Text(buildAnnotatedString{
			append("How a other thing is used to manage /n")
				append("Ok i am learing new Compose ok /n")
				withStyle(SpanStyle(color = Color.Yellow , fontSize = 22.sp)){append("COLOR IS IMPORTANT PART OF MY COMPOSE OK ")}
				withStyle(SpanStyle(color = Color.Green,fontSize = 15.sp)){append("And ui is main thing ui Compose ")}
			})
			
			Text(buildAnnotatedString{
				withStyle(ParagraphStyle(textAlign = TextAlign.Center)){
					append("Mira missed the 11:40 bus by thirty seconds, so she waited for the late one, the one the schedule said didn't exist.")
				}
				withStyle(ParagraphStyle(textAlign = TextAlign.End)){
					append("Mira checked her phone. No signal. The route on the map showed a blue dot drifting through blank white space, no streets at all.")

				}
				withStyle(ParagraphStyle(textAlign = TextAlign.Center,lineHeight = 40.sp)){
					append("Tall line\nTall Line.")
				}
			}, Modifier.fillMaxWidth())
			
			}
			
			Go()
		}
		@Composable
		fun Go(modifier: Modifier = Modifier){
		Text(buildAnnotatedString{
			append("This is my Github Link :")
			withLink(LinkAnnotation.Url("https://github.com/Codecrafter569-dev/",TextLinkStyles(SpanStyle(color = Color.Blue,textDecoration = TextDecoration.Underline)))){
				append("Codecrafter569-dev")
			}
		})
			Text(buildAnnotatedString{
				append("Visit:")
				withLink(LinkAnnotation.Url("https://developer.android.com")){
					append("Android docs")
				}
			})
			Text(buildAnnotatedString{
				withLink(LinkAnnotation.Url("https://kotlinlang.org",TextLinkStyles(SpanStyle(
				color = Color.Green,
				textDecoration = TextDecoration.Underline
				)))){
					append("Kotlin site")
				}
			})
			
			SelectionContainer{
				Text("Long press to copy me")
			}
			SelectionContainer{
				Row(){
					Text("Copy this A Latter .")
					Text("Copy this B Latter .")
				}
			}
			
			TextCustomFirstDemo()
		}
		
		val MyFont = FontFamily(Font(R.font.hello))
			
			val MyFamily = FontFamily(
				Font(R.font.hello),
				Font(R.font.hello_bold,FontWeight.Bold)
			)
			
	val MyFontNew = FontFamily(Font(R.font.hello1))		
	
	val MyFamilyNew = FontFamily(Font(R.font.hello1),Font(R.font.hello1_bold,FontWeight.Bold))
	
		@Composable
		fun TextCustomFirstDemo(){
		Column(){
			Text(text = "She stood to move toward the front, and that's when she saw the reflection in the dark window. The passengers had all turned their heads. Every one of them was looking at her, and none of them had a face. Only smooth, pale skin, like wax that had never been shaped.",fontFamily = MyFont)

      Text(text = "Mira screamed, but the sound never left her mouth. The boy with the balloon took her hand gently, and the red balloon floated up into the dark.",fontFamily = MyFamily,fontWeight = FontWeight.Bold)
      
       Text(text = "Mira missed the 11:40 bus by thirty seconds, so she waited for the late one, the one the schedule said didn't exist.",fontFamily = MyFontNew)
       
       Text(text = "It came at 12:15, headlights dim, engine silent. The doors opened with a soft sigh. The driver didn't look at her. She paid, found a seat near the back, and watched the empty streets slide past.",fontFamily = MyFamilyNew , fontWeight = FontWeight.Bold)
      
      }

		}
			
	}


