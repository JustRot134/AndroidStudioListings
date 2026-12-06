package com.example.shoppinglist

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.shoppinglist.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    private val items = mutableListOf<ShoppingItem>()
    private var nextId = 1L

    private val adapter = ShoppingAdapter(
        onToggle = { item -> toggleItem(item)},
        onPlus = { item -> plusItem(item) },
        onMinus = { item -> minusItem(item) },
        onDelete = { item -> deleteItem(item) }
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.rvItems.layoutManager = LinearLayoutManager(this)
        binding.rvItems.adapter = adapter

        binding.etItem.setOnEditorActionListener { _, _, _ -> binding.btnAdd.performClick(); true }

        binding.btnAdd.setOnClickListener {
            val name = binding.etItem.text.toString().trim()
            if (name.isEmpty()) {
                Toast.makeText(this, "Введи название", Toast.LENGTH_SHORT).show()
            } else {
                items.add(ShoppingItem(nextId, name, 1, false))
                nextId++
                binding.etItem.text.clear()
                updateList()

            }
        }

        binding.btnClearBought.setOnClickListener {
            items.removeAll { it.bought }
            updateList()
        }

        updateList()
    }

    private fun plusItem(item: ShoppingItem) {
        val index = items.indexOf(item)

        if (index != -1) {
            val newItem = item.copy(quantity = item.quantity + 1)
            items[index] = newItem

            updateList()
            Log.d("items", "id:${item.id} plus, result: ${newItem.quantity}")
        } else { Log.d("items", "Out of bounds") }
    }

    private fun minusItem(item: ShoppingItem) {
        val index = items.indexOf(item)

        if (index != -1) {
            if (item.quantity > 1) {
                val newItem = item.copy(quantity = item.quantity - 1)
                items[index] = newItem

                updateList()
                Log.d("items", "id:${item.id} minus, result: ${newItem.quantity}")
            }
        } else { Log.d("items", "Out of bounds") }
    }

    private fun toggleItem(item: ShoppingItem) {
        val index = items.indexOf(item)

        if (index != -1) {
            items[index] = item.copy(bought = !item.bought)

            updateList()
        } else { Log.d("items", "Out of bounds") }
    }

    private fun deleteItem(item: ShoppingItem) {
        items.remove(item)
        updateList()
    }

    private fun updateList() {
        adapter.submitList(items.toList())
        binding.tvEmpty.visibility = if (items.isEmpty()) View.VISIBLE else View.GONE

        val boughtCount = items.count { it.bought }
        binding.tvStats.text = "Куплено $boughtCount из ${items.size}"
    }
}