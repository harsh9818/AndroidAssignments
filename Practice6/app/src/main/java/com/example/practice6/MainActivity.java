package com.example.practice6;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.viewpager2.widget.ViewPager2;

public class ImageAdapter extends AppCompatActivity {
    int[] images = {R.drawable.image1 , R.drawable.image2 , R.drawable.image3 , R.drawable.image4} ;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ViewPager2 viewPager = findViewById(R.id.viewPager) ;
        TextView tvPage = findViewById(R.id.tvPage) ;

        viewPager.setAdapter(new ImageAdapter(images)) ;

        viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                tvPage.setText((position + 1) + " / " + images.length) ;
            }
        }) ;
    }
}