package com.example.medoingit.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import com.example.medoingit.model.DoctorModel
import com.example.medoingit.repository.MainRepository

class MainViewmodel(): ViewModel() {
    private val repository = MainRepository()

    fun loadDoctors(): LiveData<MutableList<DoctorModel>> {
        return repository.load()
    }
}