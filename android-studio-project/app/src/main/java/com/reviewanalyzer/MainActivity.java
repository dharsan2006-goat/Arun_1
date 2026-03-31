package com.reviewanalyzer;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class MainActivity extends AppCompatActivity {
    
    private Button btnPlatformSelection;
    private Button btnCustomReview;
    private TextView tvAppTitle;
    private TextView tvAppSubtitle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize views
        initViews();
        
        // Set up click listeners
        setupClickListeners();
    }

    private void initViews() {
        btnPlatformSelection = findViewById(R.id.btn_platform_selection);
        btnCustomReview = findViewById(R.id.btn_custom_review);
        tvAppTitle = findViewById(R.id.tv_app_title);
        tvAppSubtitle = findViewById(R.id.tv_app_subtitle);
        
        // Set toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("");
        }
    }

    private void setupClickListeners() {
        btnPlatformSelection.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, PlatformActivity.class);
                startActivity(intent);
            }
        });

        btnCustomReview.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, CustomReviewActivity.class);
                startActivity(intent);
            }
        });
    }
}
