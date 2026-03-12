package com.example.composefirebaseauthentication

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.composefirebaseauthentication.pages.HomePage
import com.example.composefirebaseauthentication.pages.LoginPage
import com.example.composefirebaseauthentication.pages.SignupPage

@Composable
fun MyAppNavigation(modifier: Modifier = Modifier, authViewModel: AuthViewModel){
    val navController = rememberNavController()
    NavHost(navController=navController, startDestination = "login", builder = {
        composable("login"){
            LoginPage(modifier,navController,authViewModel)
        }

        composable("signup"){
           SignupPage(modifier,navController,authViewModel)
        }

        composable("home"){
            HomePage(modifier,navController,authViewModel)
        }
    })

}