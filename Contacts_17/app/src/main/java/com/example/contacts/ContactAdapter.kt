package com.example.contacts

import android.graphics.Color
import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.contacts.databinding.ItemContactBinding

class ContactAdapter(private val contacts: List<Contact>) : RecyclerView.Adapter<ContactAdapter.ContactViewHolder>() {
    class ContactViewHolder(val binding: ItemContactBinding) : RecyclerView.ViewHolder(binding.root)

    private val colors = listOf(
        Color.BLUE,
        Color.DKGRAY,
        Color.CYAN,
        Color.GRAY,
        Color.BLACK
    )

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ContactViewHolder {
        val binding = ItemContactBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        Log.d("Adapter", "create")
        return ContactViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ContactViewHolder, position: Int) {
        val contact = contacts[position]
        val color = colors[position % colors.size]
        holder.binding.tvInitial.text = contact.name.first().toString()
        holder.binding.tvInitial.background.setTint(color)
        holder.binding.tvName.text = contact.name
        holder.binding.tvPhone.text = contact.phone
        Log.d("Adapter", "bind $position")
    }

    override fun getItemCount(): Int {
        return contacts.size
    }
}