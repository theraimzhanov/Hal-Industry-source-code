package com.motion.halal.ui.main.fragment.adapter

import android.content.Context
import android.media.Image
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager.widget.PagerAdapter
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.motion.halal.R
import com.motion.halal.data_gson.BannerId
import com.motion.halal.data_gson.BannersItem
import com.squareup.picasso.Picasso
import kotlinx.coroutines.NonDisposableHandle.parent

class BannerAdapter(val context: Context) : PagerAdapter() {

    private var list: List<BannersItem> = emptyList()


    fun setList(list: List<BannersItem>) {
        this.list = list
        notifyDataSetChanged()
    }

    override fun getCount(): Int {
        return list.size
    }

    override fun isViewFromObject(view: View, `object`: Any): Boolean {
        return view == `object`
    }

    override fun instantiateItem(container: ViewGroup, position: Int): Any {
        val view =
            LayoutInflater.from(container.context).inflate(R.layout.list_banner, container, false)
        val imageView = view.findViewById<ImageView>(R.id.imageViewBanner)
        Glide.with(context).load(list[position].banner).
        into(imageView)
        container.addView(view)
        return view
    }

    override fun destroyItem(container: ViewGroup, position: Int, `object`: Any) {
       container.removeView(`object` as View?)
    }

}