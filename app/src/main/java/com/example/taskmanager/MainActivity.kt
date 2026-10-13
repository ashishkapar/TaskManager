package com.example.taskmanager

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.taskmanager.ui.theme.TaskManagerTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TaskManagerTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    TaskManager(Modifier.padding(innerPadding))
                }
            }
        }
    }
}


@Composable
fun TaskManager(modifier : Modifier = Modifier){
    val firstText= stringResource(R.string.first_text)
    val secondText= stringResource(R.string.second_text)
    TaskManagerUI(firstText,secondText,modifier)
}

@Composable
fun TaskManagerUI(firstText:String ,secondText:String, modifier: Modifier = Modifier){
    Column(
        modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center
    ){
        val image = painterResource(R.drawable.ic_task_completed)
        Image(
            painter = image,
            contentDescription = null,
            modifier = Modifier.align(Alignment.CenterHorizontally)

        )
        Text(
            text = firstText,
            modifier = Modifier
                .padding(8.dp)
                .align(alignment = Alignment.CenterHorizontally),
            fontWeight = FontWeight.Bold,
        )
        Text(
            text = secondText,
            modifier = Modifier.align(alignment = Alignment.CenterHorizontally),
            fontSize = 16.sp
        )
    }
}
