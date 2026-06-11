package com.project.livedata.ui

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.project.livedata.R
import com.project.livedata.adapter.ProjectAdapter
import com.project.livedata.viewmodel.ProjectViewModel

class MainActivity : AppCompatActivity() {
    private lateinit var viewModel: ProjectViewModel

    private lateinit var adapter: ProjectAdapter

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val edtName =
            findViewById<EditText>(R.id.editTextText)
        val btnAdd =
            findViewById<Button>(R.id.button)
        val recyclerView =
            findViewById<RecyclerView>(
                R.id.recyclerview
            )
        adapter = ProjectAdapter()
        recyclerView.layoutManager =
            LinearLayoutManager(this)
        recyclerView.adapter = adapter
        viewModel =
            ViewModelProvider(this)[ProjectViewModel::class.java]
        viewModel.students.observe(this) {
            adapter.setData(it)
        }

        btnAdd.setOnClickListener {
            val name =
                edtName.text.toString()
            if (name.isNotEmpty()) {
                viewModel.addStudent(name)
                edtName.text.clear()
            }
        }

        val input = findViewById<EditText>(R.id.editTextText2)
        val tombol = findViewById<Button>(R.id.button2)
        val hasil = findViewById<TextView>(R.id.textView4)

        tombol.setOnClickListener {

            val ekspresi = input.text.toString().replace(" ", "")

            var result = 0.0

            try {
                when {
                    ekspresi.contains("+") -> {
                        val parts = ekspresi.split("+")
                        result = parts[0].toDouble() + parts[1].toDouble()
                    }
                    ekspresi.contains("-") -> {
                        val parts = ekspresi.split("-")
                        result = parts[0].toDouble() - parts[1].toDouble()
                    }
                }

                hasil.text = "Hasil: $result"

            } catch (e: Exception) {
                hasil.text = "Input salah"
    }
}
    }
}