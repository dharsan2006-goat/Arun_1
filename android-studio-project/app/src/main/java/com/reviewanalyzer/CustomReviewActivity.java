package com.reviewanalyzer;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.reviewanalyzer.api.ApiService;
import com.reviewanalyzer.models.ReviewAnalysis;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class CustomReviewActivity extends AppCompatActivity {
    
    private EditText etReviewText;
    private Button btnAnalyze;
    private ProgressBar progressBar;
    private TextView tvResult;
    private TextView tvPrediction;
    private TextView tvConfidence;
    private TextView tvReasoning;
    private ApiService apiService;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_custom_review);

        // Initialize views
        initViews();
        
        // Set up toolbar
        setupToolbar();
        
        // Initialize API service
        apiService = ApiService.getClient();
        
        // Set up click listener
        btnAnalyze.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                analyzeReview();
            }
        });
    }

    private void initViews() {
        etReviewText = findViewById(R.id.et_review_text);
        btnAnalyze = findViewById(R.id.btn_analyze);
        progressBar = findViewById(R.id.progressBar);
        tvResult = findViewById(R.id.tv_result);
        tvPrediction = findViewById(R.id.tv_prediction);
        tvConfidence = findViewById(R.id.tv_confidence);
        tvReasoning = findViewById(R.id.tv_reasoning);
        
        // Hide result initially
        tvResult.setVisibility(View.GONE);
    }

    private void setupToolbar() {
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
            getSupportActionBar().setTitle("Custom Review Analysis");
        }
        
        toolbar.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });
    }

    private void analyzeReview() {
        String reviewText = etReviewText.getText().toString().trim();
        
        if (reviewText.isEmpty()) {
            Toast.makeText(this, "Please enter a review to analyze", Toast.LENGTH_SHORT).show();
            return;
        }
        
        progressBar.setVisibility(View.VISIBLE);
        btnAnalyze.setEnabled(false);
        
        // Create mock analysis for demo
        ReviewAnalysis analysis = createMockAnalysis(reviewText);
        displayAnalysisResult(analysis);
        
        // Uncomment below to use real API
        /*
        apiService.analyzeDetailed(reviewText).enqueue(new Callback<ReviewAnalysis>() {
            @Override
            public void onResponse(Call<ReviewAnalysis> call, Response<ReviewAnalysis> response) {
                progressBar.setVisibility(View.GONE);
                btnAnalyze.setEnabled(true);
                
                if (response.isSuccessful() && response.body() != null) {
                    displayAnalysisResult(response.body());
                } else {
                    showError("Failed to analyze review");
                }
            }

            @Override
            public void onFailure(Call<ReviewAnalysis> call, Throwable t) {
                progressBar.setVisibility(View.GONE);
                btnAnalyze.setEnabled(true);
                showError("Network error: " + t.getMessage());
            }
        });
        */
    }

    private ReviewAnalysis createMockAnalysis(String review) {
        ReviewAnalysis analysis = new ReviewAnalysis();
        analysis.setReview(review);
        
        // Simple demo logic for classification
        String lowerReview = review.toLowerCase();
        if (lowerReview.contains("amazing") || 
            lowerReview.contains("perfect") || 
            lowerReview.contains("best") ||
            lowerReview.contains("everyone") ||
            lowerReview.contains("love")) {
            analysis.setPrediction("Fake");
            analysis.setConfidence(0.89);
            analysis.setReasoning("Highly likely to be fake due to overly enthusiastic language and lack of specific details.");
            analysis.setKeyIndicators(new String[]{
                "Excessive positive sentiment", 
                "Lack of specific product details", 
                "Generic promotional language"
            });
        } else if (lowerReview.contains("hours") || 
                  lowerReview.contains("battery") ||
                  lowerReview.contains("however") ||
                  lowerReview.contains("but")) {
            analysis.setPrediction("Gold");
            analysis.setConfidence(0.92);
            analysis.setReasoning("Highly likely to be genuine review with specific details and natural language.");
            analysis.setKeyIndicators(new String[]{
                "Specific product details mentioned", 
                "Balanced language", 
                "Natural writing style"
            });
        } else {
            analysis.setPrediction("Fake");
            analysis.setConfidence(0.75);
            analysis.setReasoning("Probably fake due to generic language and suspicious patterns.");
            analysis.setKeyIndicators(new String[]{
                "Generic language", 
                "Lack of specific details"
            });
        }
        
        return analysis;
    }

    private void displayAnalysisResult(ReviewAnalysis analysis) {
        progressBar.setVisibility(View.GONE);
        btnAnalyze.setEnabled(true);
        
        // Show result container
        tvResult.setVisibility(View.VISIBLE);
        
        // Set prediction with color
        tvPrediction.setText(analysis.getPrediction());
        if ("Fake".equals(analysis.getPrediction())) {
            tvPrediction.setTextColor(getResources().getColor(android.R.color.holo_red_dark));
        } else {
            tvPrediction.setTextColor(getResources().getColor(android.R.color.holo_green_dark));
        }
        
        // Set confidence
        tvConfidence.setText(String.format("Confidence: %.1f%%", analysis.getConfidence() * 100));
        
        // Set reasoning
        tvReasoning.setText(analysis.getReasoning());
        
        // Scroll to result
        tvResult.getParent().requestChildFocus(tvResult, tvResult);
    }

    private void showError(String message) {
        Toast.makeText(this, message, Toast.LENGTH_LONG).show();
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}
