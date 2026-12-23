package edu.gvsu.cis.dulimarta.vmfactory

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class MainActivityViewModel(val countryCode: String): ViewModel() {
    init {
        println("Country code for ViewModel is ${countryCode}")
    }
    fun doNothing() {

    }
}


class VMFactory(val code:String): ViewModelProvider.NewInstanceFactory() {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return MainActivityViewModel(code) as T
    }
}