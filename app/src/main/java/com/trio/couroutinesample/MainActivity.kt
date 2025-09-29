package com.trio.couroutinesample

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.trio.couroutinesample.ui.theme.CouroutineSampleTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    @SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CouroutineSampleTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) {
                    Column(modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally) {
                        UserScreen()
                    }
                }
            }
        }
    }
}

@Composable
fun UserScreen(viewModel: UserViewModel = hiltViewModel()){
    val state by viewModel.uiState.collectAsState()
    when (state){
        UserState.Loading -> {
            LoadingView()
        }
        is UserState.Loaded -> {
            val loadedState = state as UserState.Loaded
            GreetingView(name= loadedState.name)
        }
        UserState.Error -> {
            ErrorView(onRetry = viewModel::fetchUser)
        }
    }
}

@Composable
fun LoadingView(){
    Text(text = "Loading user data...")
}

@Composable
fun GreetingView(name: String){
    Column(horizontalAlignment = Alignment.CenterHorizontally){
        Text("Hello $name")
        Spacer(Modifier.height(8.dp))
        Text(text = "Data successfully loaded via Coroutines.")
    }
}

@Composable
fun ErrorView(onRetry: ()-> Unit){
    Column(horizontalAlignment = Alignment.CenterHorizontally){
        Text(text = "Failed to load data")
        Spacer(Modifier.height(8.dp))
        Button(onClick = onRetry){
            Text("Retry")
        }
    }
}