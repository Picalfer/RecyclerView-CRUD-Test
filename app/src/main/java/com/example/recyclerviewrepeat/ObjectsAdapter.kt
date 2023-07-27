package com.example.recyclerviewrepeat

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.recyclerviewrepeat.databinding.ObjectItemBinding

class ObjectsAdapter(private val listener: Listener): RecyclerView.Adapter<ObjectsAdapter.ObjectsHolder>() {

    private val objectList = ArrayList<Objects>()

    class ObjectsHolder(item: View): RecyclerView.ViewHolder(item) {
        private val binding = ObjectItemBinding.bind(item)

        fun bind(objects: Objects, listener: Listener) = with(binding){
            im.setImageResource(objects.imageId)
            tvTitle.text = objects.title

            itemView.setOnClickListener {
                listener.onClick(objects)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ObjectsHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.object_item, parent, false)
        return ObjectsHolder(view)
    }

    override fun onBindViewHolder(holder: ObjectsHolder, position: Int) {
        holder.bind(objectList[position], listener)
    }

    override fun getItemCount(): Int {
        return objectList.size
    }

    fun addObject(objects: Objects) {
        objectList.add(objects)
        notifyDataSetChanged()
    }

    interface Listener {
        fun onClick(objects: Objects)
    }
}