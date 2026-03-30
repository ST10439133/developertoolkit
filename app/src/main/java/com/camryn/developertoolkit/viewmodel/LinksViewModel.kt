package com.camryn.developertoolkit.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import com.camryn.developertoolkit.model.DevLink

class LinksViewModel : ViewModel() {

    private val _links = MutableStateFlow<List<DevLink>>(emptyList())
    val links: StateFlow<List<DevLink>> = _links

    private var nextId = 0

    fun addLink(title: String, url: String, category: String) {
        _links.update {
            it + DevLink(nextId++, title, url, category)
        }
    }

    fun deleteLink(id: Int) {
        _links.update { it.filterNot { link -> link.id == id } }
    }
}