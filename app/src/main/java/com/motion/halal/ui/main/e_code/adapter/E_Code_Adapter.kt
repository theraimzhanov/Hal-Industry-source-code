package com.motion.halal.ui.main.e_code.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.motion.halal.R
import com.motion.halal.data_gson.CodeItem
import com.motion.halal.ext.ItemClickListener
import kotlinx.android.synthetic.main.fragment_e__code__text.*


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





    class ECodeViewHolder(itemView: View, clickListener: ItemClickListener) :
        RecyclerView.ViewHolder(itemView) {
        val textViewECode = itemView.findViewById<TextView>(R.id.e_code_text)
        val text_description = itemView.findViewById<TextView>(R.id.code_description)
        val text_kumona = itemView.findViewById<TextView>(R.id.text_k)
        val tv_hala_texta = itemView.findViewById<TextView>(R.id.tv_gr)
        val text_haram_reda = itemView.findViewById<TextView>(R.id.text_red)
        init {
            itemView.setOnClickListener {

                clickListener.onItemClick(adapterPosition,)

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
        if(code.type == "good"){
           changeBckGround(2,holder.tv_hala_texta)
        } else if (code.type =="doubt"){
            changeBckGround(1,holder.text_kumona)
        } else{
            changeBckGround(3,holder.text_haram_reda)
        }

    /*    when(code.type){

            "doubt"->holder.text_kumona.setBackgroundResource(R.drawable.yellowbacr)
            "good"->holder.tv_hala_texta.setBackgroundResource(R.drawable.greenbacr)
            "harm "->holder.text_haram_reda.setBackgroundResource(R.drawable.redbacr)
        }*/

    }
    override fun getItemCount() = list.size-1

     fun changeBckGround(count:Int,textView: TextView){
          when(count){
              1->textView.setBackgroundResource(R.drawable.yellowbacr)
                  2->textView.setBackgroundResource(R.drawable.greenbacr)
              else->textView.setBackgroundResource(R.drawable.redbacr)
          }
     }
}

