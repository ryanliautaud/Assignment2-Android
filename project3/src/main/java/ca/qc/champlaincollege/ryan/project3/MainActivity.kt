package ca.qc.champlaincollege.ryan.project3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material.icons.outlined.Warning
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import ca.qc.champlaincollege.ryan.project3.ui.theme.Assignment2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Assignment2Theme {
                DialogExample()
            }
        }
    }
}

@Composable
fun DialogExample() {
    val context = LocalContext.current
    val showDialog = remember { mutableStateOf(false) }
    val buttonTextColor = remember { mutableStateOf(Color.White) }

    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Button(onClick = { showDialog.value = true }) {
                Text(
                    text = "Show Dialog Message",
                    color = buttonTextColor.value
                )
            }
        }

        if (showDialog.value) {
            AlertDialog(
                onDismissRequest = { showDialog.value = true },
                icon = {
                    Icon(
                        imageVector = Icons.Outlined.Warning,
                        contentDescription = "Warning Icon",
                        tint = Color.Red
                    )
                },

                title = { Text("Dialog Message") },
                text = { Text("Do you want to change the text color?") },
                confirmButton = {
                    Button(onClick = {
                        showDialog.value = false
                        buttonTextColor.value = Color.Red
                        Toast.makeText(context, "Confirm button clicked", Toast.LENGTH_SHORT).show()
                    }) {
                        Text("Yes",
                            color = Color.Green)
                    }
                },
                dismissButton = {
                    Button(onClick = {
                        showDialog.value = false
                        Toast.makeText(context, "Dismiss button clicked", Toast.LENGTH_SHORT).show()
                    }) {
                        Text("No",
                            color = Color.Red)
                    }
                }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Assignment2Theme {
        DialogExample()
    }
}
