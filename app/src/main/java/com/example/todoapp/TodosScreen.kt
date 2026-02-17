package com.example.todoapp

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MediumTopAppBar
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TodosScreen() {
    var todos by rememberSaveable { mutableStateOf(emptyList<Todo>()) }
    var dialogVisible by rememberSaveable { mutableStateOf(false) }

    Scaffold(
        topBar = {
            MediumTopAppBar(
                title = { Text("Todo List") }
            )
        },
        floatingActionButton = {
            FloatingActionButton({ dialogVisible = true }) {
                Icon(Icons.Default.Add, contentDescription = "Add Todo")
            }
        }
    ) { paddingValues ->
        if (todos.isEmpty()) {
            Box(
                modifier = Modifier
                    .padding(paddingValues)
                    .fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text("No todos yet. Click the + button to add one!")
            }
        } else {
            LazyColumn(modifier = Modifier.padding(paddingValues)) {
                items(todos) { todo ->
                    TodoItem(
                        todo = todo,
                        onCheckedChange = { done ->
                            todos = todos.map {
                                if (it == todo) it.copy(done = done) else it
                            }
                        },
                        onDelete = {
                            todos = todos.filterNot { it == todo }
                        }
                    )
                }
            }
        }
    }

    if (dialogVisible) {
        CreateTodoDialog(
            onDismissRequest = {
                dialogVisible = false
            },
            onCreate = {
                todos = todos + Todo(it, false)
                dialogVisible = false
            }
        )
    }
}