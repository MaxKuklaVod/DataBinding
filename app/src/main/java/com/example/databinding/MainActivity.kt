package com.example.databinding

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.ViewModelProvider
import com.example.databinding.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    lateinit var binding: ActivityMainBinding
    lateinit var viewModel: MainViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 1. Инфлейтим макет через DataBindingUtil
        binding = DataBindingUtil.setContentView(this, R.layout.activity_main)

        // 2. Создаем ViewModel
        viewModel = ViewModelProvider(this)[MainViewModel::class.java]

        // 3. Связываем XML и ViewModel
        binding.vm = viewModel

        // 4. Разрешаем обновление LiveData
        binding.lifecycleOwner = this
    }
}