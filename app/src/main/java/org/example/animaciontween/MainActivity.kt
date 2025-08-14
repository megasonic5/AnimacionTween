package org.example.animaciontween;

import android.animation.*
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val texto: TextView = findViewById(R.id.textView)

        val scaleX = ObjectAnimator.ofFloat(texto, "scaleX", 2f, 1f).setDuration(2000)
        val scaleY = ObjectAnimator.ofFloat(texto, "scaleY", 2f, 1f).setDuration(2000)

        val rotate = ObjectAnimator.ofFloat(texto, "rotation", 0f, 360f).setDuration(2000)
        rotate.startDelay = 2000

        val translateX = ObjectAnimator.ofFloat(texto, "translationX", 0f, 50f).setDuration(2000)
        val translateY = ObjectAnimator.ofFloat(texto, "translationY", 0f, 100f).setDuration(2000)
        val alpha = ObjectAnimator.ofFloat(texto, "alpha", 1f, 0f).setDuration(2000)

        translateX.startDelay = 4000
        translateY.startDelay = 4000
        alpha.startDelay = 4000

        val set = AnimatorSet()
        set.playTogether(scaleX, scaleY, rotate, translateX, translateY, alpha)
        set.addListener(object : AnimatorListenerAdapter() {
            override fun onAnimationEnd(animation: Animator) {
                animation.start() // loop infinito
            }
        })
        set.start()
    }
}
