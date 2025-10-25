package edu.unikom.cleanarchretrofit.viewModel

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import edu.unikom.cleanarchretrofit.model.DataItem
import edu.unikom.cleanarchretrofit.repository.UserRepository
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class UserViewModel @Inject constructor(
    private val repository: UserRepository //1. Hei Hilt! aku butuh UserRepository dong di ViewModel ini.
) : ViewModel() {
    val users = MutableLiveData<List<DataItem>?>()

    fun fetchUsers(page: String) {
        viewModelScope.launch {
            try {
                val result = repository.getUsers(page)
                result.data?.let {
                    users.postValue(it)
                }
            } catch (e: Exception) {
                Log.e("UserViewModel", e.message ?: "Unknown error")
            }
        }
    }
}
