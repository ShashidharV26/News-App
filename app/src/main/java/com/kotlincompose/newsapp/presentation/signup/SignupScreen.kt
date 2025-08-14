package com.kotlincompose.newsapp.presentation.signup

import android.content.res.Configuration
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Password
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PhoneAndroid
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kotlincompose.newsapp.R
import com.kotlincompose.newsapp.domain.model.User
import com.kotlincompose.newsapp.presentation.common.LoginInputTextField
import com.kotlincompose.newsapp.presentation.common.LoginNextButton
import com.kotlincompose.newsapp.presentation.details.DetailsEvent
import com.kotlincompose.newsapp.ui.theme.NewsAppTheme

@Composable
fun SignupScreen(
    onSignupEvents: (SignupEvents) -> Unit,
    backToLogin: () -> Unit,
    signupStatus: String? = null
) {

    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var mobNum by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    if (signupStatus != null) {
        name = ""
        email = ""
        mobNum = ""
        password = ""
    }

    Column(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxSize()
    ) {

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(.3f)
        ) {

            Image(
                modifier = Modifier
                    .fillMaxSize(),
                painter = painterResource(R.drawable.login_bg),
                contentDescription = null,
                contentScale = ContentScale.Fit
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(bottom = 36.dp),
                verticalArrangement = Arrangement.Bottom,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Text(
                    text = "Get Started",
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 32.sp
                )
                Text(
                    text = "by creating a free account"
                )
            }
        }

        Text(
            text = signupStatus ?: "",
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier
                .alpha(if (signupStatus != null) 10f else 0f)
                .align(alignment = Alignment.CenterHorizontally)
        )

        LoginInputTextField(
            value = name,
            onValueChanged = { name = it },
            label = "Name",
            placeHolder = "Enter full name",
            modifier = Modifier,
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = null
                )
            },
            keyboardType = KeyboardType.Text,
            isPassword = false
        )

        LoginInputTextField(
            value = email,
            onValueChanged = { email = it },
            label = "Email",
            placeHolder = "Enter valid e-mail",
            modifier = Modifier,
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Email,
                    contentDescription = null
                )
            },
            keyboardType = KeyboardType.Email,
            isPassword = false
        )

        LoginInputTextField(
            value = mobNum,
            onValueChanged = { mobNum = it },
            label = "Number",
            placeHolder = "Enter phone number",
            modifier = Modifier,
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.PhoneAndroid,
                    contentDescription = null
                )
            },
            keyboardType = KeyboardType.Phone,
            isPassword = false
        )

        LoginInputTextField(
            value = password,
            onValueChanged = { password = it },
            label = "Password",
            placeHolder = "Set strong password",
            modifier = Modifier,
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Password,
                    contentDescription = null
                )
            },
            keyboardType = KeyboardType.Password,
            isPassword = true
        )

        Spacer(modifier = Modifier.height(22.dp))

        LoginNextButton(
            text = "Sign Up",
            onclick = {
                onSignupEvents(
                    SignupEvents.OnSignup(
                        User(
                            uName = name,
                            uEmail = email,
                            uMobNum = mobNum,
                            uPassword = password
                        )
                    )
                )
            },
            modifier = Modifier
        )

        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Already a member?"
            )
            Spacer(modifier = Modifier.width(4.dp))

            Text(
                text = "Log In",
                color = MaterialTheme.colorScheme.primaryContainer,
                fontWeight = FontWeight.SemiBold,
                textDecoration = TextDecoration.Underline,
                modifier = Modifier
                    .clickable {
                        backToLogin()
                    }
            )
        }

    }

}

@Preview(showBackground = true)
@Preview(showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun PreviewSignupScreen() {
    NewsAppTheme {
        SignupScreen(
            onSignupEvents = {},
            backToLogin = {},
            signupStatus = "Success"
        )
    }
}