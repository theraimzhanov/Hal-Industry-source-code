package com.motion.halal.ui.main.e_code.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.motion.halal.R
import com.motion.halal.data_gson.CodeItem


class E_Code_Adapter() : RecyclerView.Adapter<E_Code_Adapter.ECodeViewHolder>() {

    private var list: List<CodeItem> = emptyList()

    fun setList(list: List<CodeItem>) {
        this.list = list
        notifyDataSetChanged()
    }

    fun getList(): List<CodeItem> {
        return list
    }

    private lateinit var click: ItemClickListener


    fun setItemClickListener(clickListener: ItemClickListener) {
        click = clickListener
    }

    interface ItemClickListener {
        fun onItemClick(position: Int)
    }

    class ECodeViewHolder(itemView: View, clickListener: ItemClickListener) :
        RecyclerView.ViewHolder(itemView) {
        val textViewECode = itemView.findViewById<TextView>(R.id.e_code_text)
        val text_description = itemView.findViewById<TextView>(R.id.code_description)

        init {
            itemView.setOnClickListener {

                clickListener.onItemClick(adapterPosition)

            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ECodeViewHolder {
        val itemView: View = LayoutInflater.from(parent.context)
            .inflate(R.layout.list_e_code, parent, false)
        return ECodeViewHolder(itemView, click)
    }

    override fun onBindViewHolder(holder: ECodeViewHolder, position: Int) {
        val code = list[position]
        holder.textViewECode.text = code.code
        holder.text_description.text = code.damage_description_ky

    }

    override fun getItemCount() = list.size


}

