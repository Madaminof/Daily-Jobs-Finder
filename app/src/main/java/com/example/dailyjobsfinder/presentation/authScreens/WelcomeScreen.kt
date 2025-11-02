package com.example.dailyjobsfinder.presentation.authScreens

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.dailyjobsfinder.R

@Composable
fun WelcomeScreen(
    onGetStartedClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        OnboardingGraphic(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(top = 64.dp)
        )
        Column(
            modifier = Modifier.fillMaxWidth().padding(bottom = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            OnboardingContent()
            Spacer(Modifier.height(48.dp))
            GetStartedButton(onGetStartedClick = onGetStartedClick)
        }
    }
}
@Composable
fun OnboardingGraphic(modifier: Modifier = Modifier) {
    Box(modifier = modifier, contentAlignment = Alignment.Center) {

        Image(
            painter = painterResource(id = R.drawable.icon),
            contentDescription = "Find a Perfect Job Match Illustration",
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .fillMaxHeight(0.8f)
                .aspectRatio(1f, matchHeightConstraintsFirst = false)
                .clip(RoundedCornerShape(12.dp))
                .background(Color.Transparent),


            )
    }
}

@Composable
fun OnboardingContent() {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {

        Spacer(Modifier.height(16.dp))

        Text(
            text = "Daily Job\nSearch System",
            fontSize = 32.sp,
            fontWeight = FontWeight.ExtraBold,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.secondaryContainer,
            lineHeight = 40.sp
        )
        Spacer(Modifier.height(8.dp))
        Text(
            text = "Find daily tasks quickly\nand easily through this system",
            fontSize = 16.sp,
            textAlign = TextAlign.Center,
            color = Color.Gray,
            lineHeight = 24.sp
        )
    }
}


@Composable
fun GetStartedButton(onGetStartedClick: () -> Unit) {
    Button(
        onClick = onGetStartedClick,
        modifier = Modifier
            .fillMaxWidth(0.7f)
            .height(55.dp),
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Let's Get Started", fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
            Spacer(Modifier.width(8.dp))
            Icon(
                Icons.Default.ArrowForward,
                contentDescription = null,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}