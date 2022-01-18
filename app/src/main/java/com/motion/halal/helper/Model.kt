package com.motion.halal.helper

import android.graphics.drawable.Drawable
import android.media.Image
import com.bumptech.glide.load.resource.transcode.DrawableBytesTranscoder

data class Question(var id:Int = 0,val author:String,val question:String,val answer:String = "")

data class Certificate(val text: String,val image:String)



