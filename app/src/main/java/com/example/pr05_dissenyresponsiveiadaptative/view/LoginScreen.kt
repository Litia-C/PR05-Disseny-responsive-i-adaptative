package com.example.pr05_dissenyresponsiveiadaptative.view

import android.text.TextUtils
import android.util.Patterns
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.pr05_dissenyresponsiveiadaptative.R
import com.example.pr05_dissenyresponsiveiadaptative.Routes


@Composable
fun LoginScreen(navController: NavController){
    var nombre by remember { mutableStateOf("") }
    var fechaNacimiento by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var telefono by remember { mutableStateOf("") }
    var nickname by remember { mutableStateOf("") }
    var contraseña by remember { mutableStateOf("") }
    var contraseñaConfirm by remember { mutableStateOf("") }
    var verificado by remember { mutableStateOf(true) }
    var error by remember { mutableStateOf("Valores incorrectos") }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
            .verticalScroll(rememberScrollState())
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
            Column() {
                Text(
                    text = nombre
                )
                FormBlock(
                    label = "Nombre",
                    placeholder = "Introduce tu nombre completo",
                    info = nombre,
                    onInfoChange = { nombre = it },
                    BlockKeyboardType = KeyboardType.Unspecified
                )
                FormBlock(
                    label = "Fecha nacimiento",
                    placeholder = "XX-XX-XXXX",
                    info = fechaNacimiento,
                    onInfoChange =  {fechaNacimiento = it},
                    BlockKeyboardType = KeyboardType.Number
                )

                FormBlock(
                    label = "E-mail",
                    placeholder = "nombre@dominio.com",
                    info = email,
                    onInfoChange = { email = it },
                    BlockKeyboardType = KeyboardType.Email
                )
                if (!isValidEmail(email)) {
                        Text( text = "Correo incorrecto",
                            textAlign = TextAlign.Center)
                }

                FormBlock(
                    label = "Teléfono",
                    placeholder = "Introduce tu número de teléfono",
                    info = telefono,
                    onInfoChange =  {telefono = it},
                    BlockKeyboardType = KeyboardType.Phone
                )
                FormBlock(
                    label = "Nombre de usuario",
                    placeholder = "Introduce tu nombre de usuario",
                    info = nickname,
                    onInfoChange =  {nickname = it},
                    BlockKeyboardType = KeyboardType.Unspecified
                )
                FormBlock(
                    label = "Contraseña",
                    placeholder = "Introduce tu contraseña",
                    info = contraseña,
                    onInfoChange = { contraseña = it },
                    BlockKeyboardType = KeyboardType.Password
                )
                FormBlock(
                    label = "Confirmar contraseña",
                    placeholder = "Repite tu contraseña",
                    info = contraseñaConfirm,
                    onInfoChange =  {contraseñaConfirm = it},
                    BlockKeyboardType = KeyboardType.Password
                )
                Button(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    onClick = {

                        //Verificación de cada campo
                        if (!isValidEmail(email) || !isValidPassword(contraseña, contraseñaConfirm)){
                            verificado = false
                        }else {
                            navController.navigate(Routes.confirmation.createRoute(nickname))
                        }
                    }
                ){
                    Text(text = "Registrarse")
                }
                if (!verificado){
                    Text(text = "Algún campo es incorrecto")
                }
            }


        }
    }
}
// Composables utilizados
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
              onInfoChange: (String) -> Unit,
              BlockKeyboardType: KeyboardType
        ){
    var tempValue by rememberSaveable { mutableStateOf(info) }
    OutlinedTextField(
        modifier = Modifier
            .fillMaxWidth()
            .padding(10.dp),
        value = tempValue,
        onValueChange = {
            tempValue = it
            onInfoChange(it)
        },
        label = {
            OutlinedTextLabel(label = label)
        },
        placeholder = { Text(
            text = placeholder,
            fontSize = 12.sp
        )},
        maxLines = 1,
        keyboardOptions = KeyboardOptions(keyboardType = BlockKeyboardType)
    )
}
//Funcions robadísimas de stack overflow
fun isValidEmail(target: CharSequence?): Boolean {
    if (TextUtils.isEmpty(target)) {
        return false
    } else {
        return Patterns.EMAIL_ADDRESS.matcher(target).matches()
    }
}
fun isValidPassword(contraseña: String, contraseñaVer: String): Boolean{
    var validPassword = false
    if (contraseña.equals(contraseñaVer)){
        validPassword = true
    }
    return validPassword
}
