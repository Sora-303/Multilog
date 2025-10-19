package com.example.multilog;

import android.net.Uri;
import android.os.Bundle;
import android.widget.MediaController;
import android.widget.VideoView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Video extends AppCompatActivity {

    private VideoView Viewpro;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_video);

        Viewpro = findViewById(R.id.Viewpro);

        // Ruta del video en la carpeta raw
        Uri videoUri = Uri.parse("android.resource://" + getPackageName() + "/" + R.raw.mapache);

        // Controlador de reproducción
        MediaController mediaController = new MediaController(this);
        mediaController.setAnchorView(Viewpro);

        Viewpro.setMediaController(mediaController);
        Viewpro.setVideoURI(videoUri);
        Viewpro.start();



    }
}