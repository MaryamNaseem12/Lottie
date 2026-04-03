package com.example.lottie;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieDrawable;
import com.example.lottie.R;

public class MainActivity extends AppCompatActivity {

    LottieAnimationView laView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        laView = findViewById(R.id.lottie);

        // Java se animation set karna (raw folder me lottie.json hona chahiye)
        laView.setAnimation(R.raw.lottie);

        // Play + Loop enable
        laView.playAnimation();
        laView.setRepeatCount(LottieDrawable.INFINITE);
    }
}
