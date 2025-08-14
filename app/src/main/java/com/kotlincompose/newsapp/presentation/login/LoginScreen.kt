package com.kotlincompose.newsapp.presentation.login

import android.content.res.Configuration
import android.graphics.fonts.FontStyle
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kotlincompose.newsapp.R
import com.kotlincompose.newsapp.presentation.common.LoginInputTextField
import com.kotlincompose.newsapp.presentation.common.LoginNextButton
import com.kotlincompose.newsapp.ui.theme.NewsAppTheme

@Composable
fun LoginScreen(
    checkUser: (String) -> Unit,
    onLoginClick: (String, String) -> Unit,
    onRegisterClick: () -> Unit,
    isEmailExist: Boolean = false,
    loginStatus: String? = null
) {

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.4f)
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
                    .padding(bottom = 32.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Bottom
            ) {
                Text(
                    text = "Welcome back",
                    fontSize = 24.sp,
                    modifier = Modifier

                )

                Text(
                    text = "Sign in to access your account",
                    fontSize = 14.sp,
                    modifier = Modifier
                )
            }
        }


        Text(
            text = loginStatus.toString(),
            modifier = Modifier
                .align(alignment = Alignment.CenterHorizontally)
                .alpha(if(loginStatus != null) 10f else 0f),
            color = MaterialTheme.colorScheme.primary,
            fontSize = 24.sp,
            fontWeight = FontWeight.SemiBold
        )



        LoginInputTextField(
            value = email,
            onValueChanged = { email = it },
            label = "Email",
            placeHolder = "Enter your email",
            modifier = Modifier,
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Email,
                    contentDescription = "Email"
                )
            },
            keyboardType = KeyboardType.Email,
            isPassword = false
        )

        Spacer(modifier = Modifier.height(8.dp))

        LoginInputTextField(
            value = password,
            onValueChanged = { password = it },
            label = "Password",
            placeHolder = "Enter your password",
            modifier = Modifier
                .alpha(if(isEmailExist) 10f else 0f),
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Password,
                    contentDescription = "Password"
                )
            },
            keyboardType = KeyboardType.Password,
            isPassword = true
        )

        Spacer(modifier = Modifier.height(28.dp))


        LoginNextButton(
            text = "Next",
            onclick = {
                checkUser(email)
            },
            modifier = Modifier
                .alpha(if(!isEmailExist) 10f else 0f)
        )

        LoginNextButton(
            text = "Login",
            onclick = {
                onLoginClick(email, password)
            },
            modifier = Modifier
                .alpha(if(isEmailExist) 10f else 0f)
        )
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = "New Member?")
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = "Register Now",
                color = MaterialTheme.colorScheme.primaryContainer,
                fontWeight = FontWeight.SemiBold,
                textDecoration = TextDecoration.Underline,
                modifier = Modifier
                    .clickable { onRegisterClick() }
            )
        }
    }
}

@Preview(showBackground = true)
@Preview(showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable()
private fun PreviewLoginScreen() {
    NewsAppTheme {
        LoginScreen(
            onLoginClick = {email, password ->

            } ,
            onRegisterClick = {},
            isEmailExist = false,
            loginStatus = null,
            checkUser = {},)
    }
}





