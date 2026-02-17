package com.example.todoapp

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier

@Composable
fun CreateTodoDialog(
    onDismissRequest: () -> Unit,
    onCreate: (String) -> Unit = {},
) {
    var title by remember { mutableStateOf("") }
    AlertDialog(
        onDismissRequest = onDismissRequest,
        title = { Text("Create Todo") },
        text = {
            TextField(
                value = title,
                onValueChange = { title = it },
                label = { Text("Title") }
            )
        },
        confirmButton = {
            Button(onClick = { onCreate(title) }) {
                Text("Create")
            }
        },
        dismissButton = {
            OutlinedButton(onClick = onDismissRequest) {
                Text("Cancel")
            }
        }
    )
}