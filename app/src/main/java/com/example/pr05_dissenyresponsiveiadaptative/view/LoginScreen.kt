package com.example.pr05_dissenyresponsiveiadaptative.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.keepScreenOn
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.pr05_dissenyresponsiveiadaptative.R
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.text.Placeholder
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import org.w3c.dom.Text


@Composable
fun LoginScreen(navController: NavController){
    var nombre by remember { mutableStateOf("") }
    var contraseña by remember { mutableStateOf("") }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.2f)
                .padding(0.dp, 100.dp, 0.dp, 0.dp)
                ,
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                modifier = Modifier
                    .size(50.dp),
                painter = painterResource(id = R.drawable.placeholder) ,
                contentDescription = "Logo",
                contentScale = ContentScale.Fit
            )
            Text(
                text = "Login ultra épico"
            )


        }
        Box(
            modifier = Modifier
                .padding(20.dp)
        )
        {
            FormBlock(
                label = "Nombre",
                placeholder = "Introduce tu nombre",
                info = nombre,
                onInfoChange = {nombre = it}
                )


        }
    }
}
@Composable
fun OutlinedTextLabel(label: String){
    Text(
        modifier = Modifier,
        text = label,
        textAlign = TextAlign.Center,
    )
}

@Composable
fun FormBlock(label: String,
              placeholder: String,
              info: String,
              onInfoChange: (String) -> Unit
        ){
    var tempValue by rememberSaveable { mutableStateOf(info) }
    OutlinedTextField(
        modifier = Modifier
            .padding(10.dp),
        value = tempValue,
        onValueChange = { tempValue = it },
        label = {
            OutlinedTextLabel(label = label)
        },
        placeholder = { Text( text = placeholder)},

        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text)
    )
}