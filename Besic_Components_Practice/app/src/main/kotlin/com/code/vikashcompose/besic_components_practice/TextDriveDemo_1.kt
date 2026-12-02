package com.code.vikashcompose.besic_components_practice

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.ui.text.style.TextOverflow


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
			
			}
		}
		
	}


