package com.example.recyclerviewrepeat

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.recyclerview.widget.GridLayoutManager
import com.example.recyclerviewrepeat.databinding.ActivityMainBinding
import java.util.Objects

class MainActivity : AppCompatActivity(), ObjectsAdapter.Listener {

    private lateinit var binding: ActivityMainBinding
    private val adapter = ObjectsAdapter(this)
    private var editLauncher: ActivityResultLauncher<Intent>? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        init()
        editLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()){
            if(it.resultCode == RESULT_OK) {
                adapter.addObject(it.data?.getSerializableExtra("object") as com.example.recyclerviewrepeat.Objects)
            }
        }
    }

    private fun init() {
        binding.apply {
            rcView.layoutManager = GridLayoutManager(this@MainActivity, 3)
            rcView.adapter = adapter
            btnAdd.setOnClickListener{
                editLauncher?.launch(Intent(this@MainActivity, EditActivity::class.java))
            }
        }
    }

    override fun onClick(objects: com.example.recyclerviewrepeat.Objects) {
        Toast.makeText(this, "test", Toast.LENGTH_LONG).show()
    }
}