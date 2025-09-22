package com.example.mealsapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.mealsapp.ui.theme.MealsAppTheme

import android.R.attr.value
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Divider
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.OutlinedTextField
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


class MainActivity : ComponentActivity()
{
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent()
        {
            MealsAppTheme ()
            {
                var num1 by remember()
                {
                    mutableStateOf("")
                }

                var display by remember()
                {
                    mutableStateOf("")
                }

                var results by remember()
                {
                    mutableStateOf("")
                }



                Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxSize())
                {
                    Text(text = "")

                    Text(
                        text = "Meal Suggester",
                        fontSize = 30.sp,
                        fontWeight = FontWeight.Black
                    )

                    Divider()
                    Spacer(modifier = Modifier.size(30.dp))

                    OutlinedTextField(
                        value = results,
                        onValueChange = { text -> results = text },
                        placeholder = { Text(text = "Enter Time of Day") }
                    )

                    Spacer(modifier = Modifier.size(30.dp))

                    Row()
                    {
                        Button(
                            onClick =
                                {

                                    display = when (results) {


                                        "Morning" -> "\nPancakes \nCereal \nsandwich"

                                        "Morning Snack" -> "\nLight Snack \nFruit And Yogurt"

                                        "Afternoon" -> "\nSandwich \nSalad"

                                        "Afternoon Snack" -> "\nCookies and Milk \nBiscuits"

                                        "Dinner" -> "\nPasta \nRice \nPap"

                                        "Evening Snack" -> "\nIce Cream \nFruit Salad"

                                        else -> "\nInvalid input. Check Spelling and try again"

                                    }
                                }
                        )
                        {
                            Text(text = "Search")
                        }

                        Button(onClick = {
                            results = ""
                            display = ""
                        })
                        {
                            Text(text = "Reset")
                        }
                    }

                    Text(text = display)
                }

            }

        }

    }
}