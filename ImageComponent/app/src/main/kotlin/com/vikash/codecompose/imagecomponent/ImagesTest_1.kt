package com.vikash.codecompose.imagecomponent

import androidx.compose.material3.Text
import androidx.compose.material3.Button
import androidx.compose.foundation.layout.Column
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.layout.ContentScale
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material3.Icon
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.filled.Home 
import androidx.compose.material.icons.filled.Star
import androidx.compose.ui.res.imageResource
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.foundation.Image
import androidx.compose.foundation.shape.CircleShape 
//import androidx.compose.foundation.shape.StarShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.draw.clip
import androidx.compose.foundation.border
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.Alignment
import androidx.compose.ui.res.painterResource
import com.vikash.codecompose.imagecomponent.R
import androidx.compose.foundation.verticalScroll
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.ColorMatrix
import androidx.compose.foundation.rememberScrollState




class ImagesTest_1{
@Composable
fun BorderDemoTestDrive(modifier: Modifier = Modifier){
  Column(){
    Image(
    painter = painterResource(R.drawable.image7),
    contentDescription = null,
    modifier = Modifier.size(130.dp).border(14.dp,Color.Blue)
    )
    Image(
    painter = painterResource(R.drawable.image8),
    contentDescription = null,
    modifier = Modifier.size(130.dp).border(2.dp,Color.Green)
    )
    Image(
    painter = painterResource(R.drawable.image9),
    contentDescription = null,
    modifier = Modifier.size(130.dp).clip(CircleShape).border(3.dp,Color.Green)
    )
    Image(
    painter = painterResource(R.drawable.image10),
    contentDescription = null,
    modifier = Modifier.size(130.dp).clip(CircleShape).border(3.dp,Color.Red,CircleShape)
    )
    Image(
    painter = painterResource(R.drawable.image15),
    contentDescription = null,
    modifier = Modifier.size(100.dp).border(3.dp,Color.Black,RoundedCornerShape(16.dp)).clip(RoundedCornerShape(16.dp))
    )
  }
}
@Composable
fun ColorShapeOfPhotoTestDemo(modifier: Modifier = Modifier){
  Column(){
    Image(
    painter = painterResource(R.drawable.image2),
    contentDescription = null,
    modifier = Modifier.size(100.dp).clip(CircleShape)
    )
    Image(
    painter = painterResource(R.drawable.image3),
    contentDescription = null,
    modifier = Modifier.size(100.dp).clip(RoundedCornerShape(50.dp))
    )
    Image(
    painter = painterResource(R.drawable.image13),
    contentDescription = null,
    modifier = Modifier.size(120.dp).clip(CircleShape)
    )
  }
}
@Composable
fun ColorFilterDemoTest(modifier: Modifier = Modifier){
  Column(modifier = modifier){
    Image(
    painter = painterResource(R.drawable.image15),
    colorFilter = ColorFilter.tint(Color.Blue),
    contentDescription = null
    )
    Image(
    painter = painterResource(R.drawable.image1),
    colorFilter = ColorFilter.tint(Color.Yellow),
    contentDescription = null
    )
    Image(
    painter = painterResource(R.drawable.image2),
    colorFilter = ColorFilter.tint(Color.Green
    ),
    contentDescription = null
    )
    Image(
    painter = painterResource(R.drawable.image3),
    contentDescription = null,
    modifier = Modifier.size(90.dp)
    )
    Image(
    painter = painterResource(R.drawable.image13),
    contentDescription = null,
    colorFilter = ColorFilter.colorMatrix(ColorMatrix().apply{setToSaturation(0f)})
    )
    Image(
    painter = painterResource(R.drawable.image3),
    colorFilter = ColorFilter.colorMatrix(
    ColorMatrix().apply{setToSaturation(0f)}),
    contentDescription = null
    )
  }
}
@Composable
fun ImageAlphaDemo(modifier : Modifier = Modifier){
  Column(){
    Image(
    painter = painterResource(R.drawable.image12),
    contentDescription = null,
    alpha = 0.5f
    )
    Image(
    painter = painterResource(R.drawable.image12),
    contentDescription = null,
    alpha = 0.2f
    )
    Image(
    painter = painterResource(R.drawable.image13),
    contentDescription = null,
    alpha = 0.7f
    )
  }
}
@Composable
fun AlignmentTestDriveDemo(modifier: Modifier = Modifier){
  Image(
  painter = painterResource(R.drawable.image10),
  contentDescription = null,
  modifier  = Modifier.size(150.dp),
  contentScale = ContentScale.Crop,
  alignment = Alignment.TopCenter
  )
  Image(
  painter = painterResource(R.drawable.image11),
  contentDescription = null,
  modifier = Modifier.size(150.dp),
  contentScale = ContentScale.Fit,
  alignment = Alignment.CenterStart
  )
}
  @Composable
  fun ContantScaleDemoTestDrive(modifier : Modifier = Modifier){
    Image(
    painter = painterResource(R.drawable.image9),
    contentDescription = "null",
    modifier = Modifier.size(150.dp),
    contentScale = ContentScale.Crop
    )
    Image(
    painter = painterResource(R.drawable.image10),
    contentDescription = null,
    modifier = Modifier.size(150.dp),
    contentScale = ContentScale.Fit
    )
  }
    @Composable 
  fun ImageBitMapDemoTest(modifier: Modifier = Modifier){
  val bpmd1 = ImageBitmap.imageResource(R.drawable.image5)

    Image(
    bitmap = ImageBitmap.imageResource(R.drawable.image3),
    contentDescription = "Nula ok tell me"
    )
    Image(
    bitmap = ImageBitmap.imageResource(R.drawable.image4),
    contentDescription = "Nula ma rega"
    )

    Image(
    bitmap = bpmd1,
    contentDescription = "This is perfact ok good ."
    )
  }
  
  @Composable
  fun ImageDescriptions(modifier: Modifier = Modifier){
    Image(
    painter = painterResource(R.drawable.image6),
    contentDescription = "this is a photo of some ideia"
    )
    Image(
    painter = painterResource(R.drawable.image7),
    contentDescription = "This new photo"
    )
  }
  
  @Composable
  fun ImageWithPainterDemo(modifier : Modifier = Modifier){
    Text("Vikash How to manage some powers ok tell me bro")
      Image(painter = painterResource(R.drawable.image1),contentDescription = "photo1")
      Image(painter = painterResource(R.drawable.image2),contentDescription = "photo2")
      
      Image(imageVector = Icons.Default.Home,contentDescription = "Icons 1",modifier = modifier.size(50.dp))
      Image(imageVector = Icons.Default.Star,contentDescription = "Icons 2",modifier = modifier.size(48.dp))
      
      Icon(
      imageVector = Icons.Default.Home,
      contentDescription = "hell1",
      modifier = modifier.size(48.dp),
      tint = Color.Yellow
      )
      
      Icon(
      imageVector = Icons.Default.Star,
      contentDescription = "hell2",
      modifier = modifier.size(50.dp),
      tint = Color.Green
      )
  }

  
  
  
  
  
  @Composable
  fun SomeImages(modifier: Modifier = Modifier){
    Column(modifier = modifier.padding(20.dp)
            .verticalScroll(rememberScrollState())){
      ImageWithPainterDemo()
      ImageBitMapDemoTest()
      ImageDescriptions()
      ContantScaleDemoTestDrive()
      AlignmentTestDriveDemo()
      ImageAlphaDemo()
      ColorFilterDemoTest()
      ColorShapeOfPhotoTestDemo()
      BorderDemoTestDrive()
    }
  }
}