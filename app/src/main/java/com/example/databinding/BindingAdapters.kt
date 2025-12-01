package com.example.databinding

import android.view.View
import android.widget.ImageView
import androidx.databinding.BindingAdapter
import com.bumptech.glide.Glide

object BindingAdapters {

    // Адаптер для загрузки картинки по URL (используем Glide)
    @JvmStatic
    @BindingAdapter("imageUrl")
    fun loadImage(view: ImageView, url: String?) {
        if (!url.isNullOrEmpty()) {
            Glide.with(view.context)
                .load(url)
                .into(view)
        } else {
            // Можно поставить картинку-заглушку
            view.setImageDrawable(null)
        }
    }

    // Адаптер для вращения View (используем для стрелки ветра)
    @JvmStatic
    @BindingAdapter("rotationAngle")
    fun setRotation(view: View, angle: Float) {
        view.rotation = angle
    }
}