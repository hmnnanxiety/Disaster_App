package com.example.disasterapp

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.disasterapp.databinding.ItemDisasterBinding

typealias OnClickDisaster = (Disaster) -> Unit
class DisasterAdapter(private val listDisaster: List<Disaster>, private val onClickDisaster: OnClickDisaster): RecyclerView.Adapter<DisasterAdapter.ItemDisasterViewHolder>() {
    inner class ItemDisasterViewHolder(private val binding: ItemDisasterBinding) :
        RecyclerView.ViewHolder(binding.root) {

            //create function to handle
            // how to bind data
            fun bind(data: Disaster) {
                with(binding) {
                    txtDisasterName.setText(data.Disastername)
                    txtDisasterType.setText(data.type)
                    itemView.setOnClickListener {
                        onClickDisaster(data)
                    }
                }
            }

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ItemDisasterViewHolder {
        //bikin biding dari context parent
        val binding = ItemDisasterBinding.inflate(
            LayoutInflater.from(parent.context),
            parent, false)

        // return viewholder untuk setiap item
        return ItemDisasterViewHolder(binding)
    }
    // panggil bind
    override fun onBindViewHolder(holder: ItemDisasterViewHolder, position: Int) {
        holder.bind(this.listDisaster[position])
    }

    //kembalikan jumlah item
    override fun getItemCount(): Int {
        return listDisaster.count()
    }

}