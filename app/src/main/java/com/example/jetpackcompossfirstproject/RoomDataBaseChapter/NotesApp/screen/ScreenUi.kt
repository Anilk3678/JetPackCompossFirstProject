package com.example.jetpackcompossfirstproject.RoomDataBaseChapter.NotesApp.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun NotesAppScreen(viewModel: NoteViewModel) {
    // get all notes at real time from Database
    val notes by viewModel.notes.collectAsState()

    var title by remember { mutableStateOf("") }
    var content by remember { mutableStateOf("") }

    Column (Modifier.padding(20.dp)){
        Text("Add Notes",
            style = MaterialTheme.typography.h2,
            modifier = Modifier.height(100.dp)

        )
        Spacer(Modifier.height(20.dp))
        OutlinedTextField(
            value = title,
            onValueChange = {title = it},
            label = {Text("Title")},
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(20.dp))
        OutlinedTextField(
            value = content,
            onValueChange = {content = it},
            maxLines = 5,
            label = {Text("Content")},
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(20.dp))
        Button(onClick = {
            if (title.isNotEmpty() && content.isNotEmpty()){
                viewModel.addNotes(title,content)
            }else{

            }

        },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                backgroundColor = Color.Blue,
            )
        ) {
            Text("Add Notes", color = Color.White)
        }

        Spacer(Modifier.height(20.dp))
        Text("Yours Notes")
        Spacer(Modifier.height(12.dp))

        LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)){
            items(notes){ note ->
                Surface(
                    modifier = Modifier.fillMaxWidth()
                        .clickable{
                            //TODO : Open Notes
                        },
                    color = Color.Gray,
                    shape = RoundedCornerShape(topStart = 20.dp, bottomEnd = 20.dp)
                ) {
                    Column (modifier = Modifier.fillMaxSize()
                        .padding(16.dp)
                    ){
                        Text(title, fontSize = 20.sp)
                        Spacer(Modifier.height(12.dp))
                        Text(content, style = MaterialTheme.typography.body2)
                    }
                }
            }
        }
    }
}

//@Preview(showBackground = true, showSystemUi = true)
//@Composable
//private fun NotesUiPreview() {
//
//    NotesAppScreen()
//
//}

//***********************************Ab Hume MAin Activity me work karna hai ( Video Time :- 1.02.06 sec) **********************************************