package com.camryn.developertoolkit.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.camryn.developertoolkit.viewmodel.LinksViewModel

@Composable
fun LinksScreen(vm: LinksViewModel) {

    var title by remember { mutableStateOf("") }
    var url by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("Documentation") }

    val links = vm.links.collectAsState().value

    Column(modifier = Modifier.padding(16.dp)) {

        Text("Developer Links", style = MaterialTheme.typography.headlineMedium)

        OutlinedTextField(title, { title = it }, label = { Text("Title") })
        OutlinedTextField(url, { url = it }, label = { Text("URL") })
        OutlinedTextField(category, { category = it }, label = { Text("Category") })

        Button(onClick = {
            vm.addLink(title, url, category)
            title = ""
            url = ""
        }) {
            Text("Save Link")
        }

        LazyColumn {
            items(links) { link ->
                Column {
                    Text(link.title)
                    Text(link.url)
                    Text("Category: ${link.category}")
                    TextButton(onClick = { vm.deleteLink(link.id) }) {
                        Text("Delete")
                    }
                }
            }
        }
    }
}