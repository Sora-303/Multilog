package com.example.multilog;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.res.Resources;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class Animacion extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_animacion);



    ImageView ImgMove = findViewById(R.id.ImgMove);
        float centerX = Resources.getSystem().getDisplayMetrics().widthPixels / 2f;
        float centerY = Resources.getSystem().getDisplayMetrics().heightPixels / 2f;
        float radio = 200f; // tamaño de la estrella

        float[][] puntosEstrella = {
                {centerX, centerY - radio},                  // Punta superior
                {centerX + radio * 0.5f, centerY + radio * 0.3f},
                {centerX - radio * 0.9f, centerY - radio * 0.3f},
                {centerX + radio * 0.9f, centerY - radio * 0.3f},
                {centerX - radio * 0.5f, centerY + radio * 0.3f},
                {centerX, centerY}
        };

        AnimatorSet animSet = new AnimatorSet();
        List<Animator> animaciones = new ArrayList<>();

        for (float[] punto : puntosEstrella) {
            ObjectAnimator moverX = ObjectAnimator.ofFloat(ImgMove, "x", punto[0]);
            ObjectAnimator moverY = ObjectAnimator.ofFloat(ImgMove, "y", punto[1]);
            AnimatorSet paso = new AnimatorSet();
            paso.playTogether(moverX, moverY);
            paso.setDuration(1000);
            animaciones.add(paso);
        }

        animSet.playSequentially(animaciones);
        animSet.start();


        Button btnReiniciar = findViewById(R.id.btnStart);

        btnReiniciar.setOnClickListener(v -> {
            ImgMove.setX(centerX);
            ImgMove.setY(centerY);


            for (float[] punto : puntosEstrella) {
                ObjectAnimator moverX = ObjectAnimator.ofFloat(ImgMove, "x", punto[0]);
                ObjectAnimator moverY = ObjectAnimator.ofFloat(ImgMove, "y", punto[1]);
                AnimatorSet paso = new AnimatorSet();
                paso.playTogether(moverX, moverY);
                paso.setDuration(1000);
                animaciones.add(paso);
            }

            animSet.playSequentially(animaciones);
            animSet.start();
        });

    }
}