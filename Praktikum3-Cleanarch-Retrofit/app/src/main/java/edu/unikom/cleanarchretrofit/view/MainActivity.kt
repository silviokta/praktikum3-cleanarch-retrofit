/*
NIM : 10122902
NAMA: Silvi Oktaviani
Tanggal Pengerjaan Terakhir: 23 Oktober 2025
*/

package edu.unikom.cleanarchretrofit.view

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import dagger.hilt.android.AndroidEntryPoint
import edu.unikom.cleanarchretrofit.adapter.UserAdapter
import edu.unikom.cleanarchretrofit.databinding.ActivityMainBinding
import edu.unikom.cleanarchretrofit.viewModel.UserViewModel
import androidx.recyclerview.widget.LinearLayoutManager

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private val viewModel: UserViewModel by viewModels()
    private val adapter = UserAdapter(mutableListOf())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)


        // Fetch data dari halaman 2
        binding.rvUsers.layoutManager = LinearLayoutManager(this)
        binding.rvUsers.adapter = adapter

        viewModel.fetchUsers("2")

        viewModel.users.observe(this) { userList ->
            userList?.let {
                adapter.updateData(it)
            }
        }
    }
}
