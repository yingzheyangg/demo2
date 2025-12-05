package com.example.demo2.ui.info

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.demo2.data.model.InfoItem
import com.example.demo2.data.repository.InfoRepository

class InfoListViewModel : ViewModel() {
    private val repo = InfoRepository()
    val items = MutableLiveData<List<InfoItem>>()

    init {
        items.value = repo.getInfoList()
    }
}

