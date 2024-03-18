package com.ripenapp.plasso.bindingMethods

import android.widget.ImageView
import android.widget.RatingBar
import androidx.databinding.BindingAdapter
import com.bumptech.glide.Glide
import com.bumptech.glide.request.RequestOptions
import com.ripenapp.plasso.R

@BindingAdapter("android:set_rating")
fun setRating(ratingView: RatingBar, rating: Float) {
    if (ratingView.rating != rating) {
        ratingView.rating = rating
    }
}

@BindingAdapter("android:setImage")
fun loadImage(view: ImageView?, image_url: String?) {
    Glide.with(view!!).load(image_url).apply(
        RequestOptions.placeholderOf(R.mipmap.placeholder).dontAnimate().error(R.mipmap.placeholder)
    ).into(view)
}

@BindingAdapter("android:imageSrc")
fun setImageViewResource(imageView: ImageView, resource: Int) {
    imageView.setImageResource(resource)
}

