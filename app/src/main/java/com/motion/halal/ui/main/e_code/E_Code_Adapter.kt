package com.motion.halal.ui.main.e_code

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.appcompat.view.menu.ActionMenuItemView
import androidx.recyclerview.widget.RecyclerView
import com.motion.halal.R
import com.motion.halal.data_gson.Code
import com.motion.halal.data_gson.CodeItem
import kotlin.coroutines.coroutineContext

class E_Code_Adapter:RecyclerView.Adapter<E_Code_Adapter.ECodeViewHolder>() {
   private var listOfEcode: List<CodeItem> = emptyList()

    class ECodeViewHolder(itemView:View):RecyclerView.ViewHolder(itemView){
        val textViewECode = itemView.findViewById<TextView>(R.id.e_code_text)
    }


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ECodeViewHolder {
        val itemView = LayoutInflater.from(parent.context)
            .inflate(R.layout.list_e_code, parent, false)
        return ECodeViewHolder(itemView)
    }

    override fun onBindViewHolder(holder: ECodeViewHolder, position: Int) {
      val code =  listOfEcode[position]
      holder.textViewECode.text =  code.code

    }

    override fun getItemCount() = listOfEcode.size




}

