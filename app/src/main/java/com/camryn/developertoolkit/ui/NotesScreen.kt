package com.camryn.developertoolkit.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.camryn.developertoolkit.viewmodel.NotesViewModel

@Composable
fun NotesScreen(notesVm: NotesViewModel) {

    var input by remember { mutableStateOf("") }
    val notes = notesVm.notes.collectAsState().value

    Column(modifier = Modifier.padding(16.dp)) {

        Text("Developer Notes", style = MaterialTheme.typography.headlineMedium)

        OutlinedTextField(
            value = input,
            onValueChange = { input = it },
            label = { Text("Enter note") },
            modifier = Modifier.fillMaxWidth()
        )

        Button(onClick = {
            if (input.isNotBlank()) {
                notesVm.addNote(input)
                input = ""
            }
        }) {
            Text("Add Note")
        }

        LazyColumn {
            items(notes) { note ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(note.text)
                    TextButton(onClick = { notesVm.deleteNote(note.id) }) {
                        Text("Delete")
                    }
                }
            }
        }
    }
}