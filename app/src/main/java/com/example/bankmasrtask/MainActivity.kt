package com.example.bankmasrtask

import android.app.LocaleManager
import android.content.Context
import android.os.Build
import android.os.Bundle
import android.os.LocaleList
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatDelegate
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.os.LocaleListCompat
import com.example.bankmasrtask.ui.theme.BankMasrTaskTheme
import com.example.bankmasrtask.ui.theme.Paje

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BankMasrTaskTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    BankMasrLoginDesign(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun BankMasrLoginDesign(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    var language by rememberSaveable { mutableStateOf("en") }
    var email by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }
    var isPasswordVisible by rememberSaveable { mutableStateOf(false) }


    Column(
        modifier = modifier.padding(32.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(top = 32.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(R.drawable.bm_icon),
                contentDescription = "Bank masr"
            )
            TextButton(
                onClick = {
                    val newLanguage = if (language == "en") "ar" else "en"
                    language = newLanguage
                    changeLocale(context, newLanguage)
                },
            ) {
                Text(
                    text = stringResource(R.string.language),
                    color = Paje,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.ExtraBold
                )
            }
        }
        OutlinedTextField(
            value = email,
            onValueChange = {email = it},
            label = { Text(text = stringResource(R.string.username)) },
            modifier = Modifier
                .padding(top = 32.dp)
                .fillMaxWidth()
        )
        OutlinedTextField(
            value = password,
            onValueChange = {password = it},
            label = { Text(text = stringResource(R.string.password)) },
            modifier = Modifier
                .padding(top = 32.dp)
                .fillMaxWidth(),
            trailingIcon = {
                val image = if (isPasswordVisible)
                    Icons.Outlined.Visibility
                else Icons.Outlined.VisibilityOff

                val description = if (isPasswordVisible) "Hide password" else "Show password"
                IconButton(onClick = { isPasswordVisible = !isPasswordVisible }) {
                    Icon(imageVector = image, description)
                }
            },
            visualTransformation = if (isPasswordVisible) VisualTransformation.None else PasswordVisualTransformation()
        )
        Text(
            text = stringResource(R.string.forgot_username_password),
            modifier = Modifier.padding(top = 16.dp),
            fontSize = 13.sp,
            textDecoration = TextDecoration.Underline,
            fontWeight = FontWeight.SemiBold
        )
        Button(
            onClick = { /*TODO*/ },
            enabled = email.isNotBlank() && password.isNotBlank(),
            colors = ButtonDefaults.buttonColors(containerColor = Paje),
            modifier = Modifier
                .padding(top = 32.dp)
                .fillMaxWidth()
        ) {
            Text(
                text = stringResource(R.string.login),
                style = TextStyle(
                    fontSize = 16.sp
                )
            )
        }
        Text(
            text = buildAnnotatedString {
                append(stringResource(R.string.need_help))
                withStyle(
                    style = SpanStyle(
                        textDecoration = TextDecoration.Underline,
                        color = Paje
                    )
                ){
                    append(stringResource(R.string.contact_us))
                }
            },
            modifier = Modifier.padding(top = 14.dp),
            fontSize = 13.sp,
            fontWeight = FontWeight.SemiBold
        )
        HorizontalDivider(
            modifier = Modifier.padding(top = 48.dp)
        )
        Row(
            modifier = Modifier.padding(top = 32.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            OfferImage(
                res = R.drawable.our_products,
                contentDescription = "our products",
                text = stringResource(R.string.our_products)
            )
            OfferImage(
                res = R.drawable.exchange_rate,
                contentDescription = "exchange rate",
                text = stringResource(R.string.exchange_rate)
            )
            OfferImage(
                res = R.drawable.security_tips,
                contentDescription = "security tips",
                text = stringResource(R.string.security_tips)
            )
            OfferImage(
                res = R.drawable.nearest_branch_or_atm,
                contentDescription = "nearest branch or atm",
                text = stringResource(R.string.nearest_branch_or_atm)
            )
        }
    }
}

@Composable
fun OfferImage(
    modifier: Modifier = Modifier,
    res: Int,
    contentDescription: String?,
    text: String
){
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Image(
            painter = painterResource(res),
            contentDescription = contentDescription,
            modifier = Modifier.size(48.dp)
        )
        Text(
            text = text,
            fontSize = 13.sp,
            modifier = Modifier
                .padding(top = 2.dp)
                .size(82.dp),
            textAlign = TextAlign.Center,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun GreetingPreview() {
    BankMasrTaskTheme {
        BankMasrLoginDesign()
    }
}

fun changeLocale(context: Context, language: String){
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU)
        context.getSystemService(LocaleManager::class.java)
            .applicationLocales = LocaleList.forLanguageTags(language)
    else
        AppCompatDelegate.setApplicationLocales(LocaleListCompat.forLanguageTags(language))
}