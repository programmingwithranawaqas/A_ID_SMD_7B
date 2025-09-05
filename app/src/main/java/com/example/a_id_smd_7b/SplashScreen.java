package com.example.a_id_smd_7b;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SplashScreen extends AppCompatActivity {

    // Hooks
    ImageView ivLogo;
    TextView tvSlogan;

    Animation bouncing_ball_animation, slogan_animation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_splash_screen);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        init();
        ivLogo.setAnimation(bouncing_ball_animation);
        tvSlogan.setAnimation(slogan_animation);


        new Handler().postDelayed(()->{
            Intent i = new Intent(SplashScreen.this, TaskCreator.class);
            startActivity(i);
        }, 5000);


    }

    private void init()
    {
        ivLogo = findViewById(R.id.ivLogo);
        tvSlogan = findViewById(R.id.tvSlogan);
        bouncing_ball_animation = AnimationUtils.loadAnimation(this, R.anim.bouncing_ball_animation);
        slogan_animation = AnimationUtils.loadAnimation(this, R.anim.slogan_animation);

    }
}