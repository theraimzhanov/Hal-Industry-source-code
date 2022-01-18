package com.motion.halal.ui.main.menu.certificate

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.motion.halal.R
import com.motion.halal.ext.ItemClickListener
import com.motion.halal.helper.Certificate
import kotlinx.android.synthetic.main.list_certificates.view.*

class CertificateAdapter(private val list:List<Certificate>,val context: Context): RecyclerView.Adapter<CertificateAdapter.ViewHolder>() {


    class ViewHolder(val view: View): RecyclerView.ViewHolder(view) {

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
       val layoutView = LayoutInflater.from(parent.context).inflate(R.layout.list_certificates,parent,false)
        return  ViewHolder(layoutView)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
      val certificate = list[position]
        holder.view.txt_theme.text =certificate.text
        Glide.with(context).load(certificate.image).into(holder.view.logo_certificate)
    }

    override fun getItemCount(): Int {
       return list.size
    }
}