package edu.project.counterapps.view

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import dagger.hilt.android.AndroidEntryPoint
import edu.project.counterapps.R
import edu.project.counterapps.databinding.ActivityMainBinding
import edu.project.counterapps.viewmodel.CounterViewModel

@AndroidEntryPoint

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: CounterViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel.counter.observe(this) {count ->
            binding.txtViewCounter.text = count.toString()
        }

        binding.btnIncrement.setOnClickListener{
            //diisi
            viewModel.increment()
        }

        binding.btnDecrement.setOnClickListener {
            //diisi
            viewModel.decrement()
        }

    }
}
//Nama: Rucita
//NIM: 10122199
//Kelas: PA3