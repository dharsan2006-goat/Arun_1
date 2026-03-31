package com.reviewanalyzer;

import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import com.reviewanalyzer.adapters.ReviewAnalysisAdapter;
import com.reviewanalyzer.api.ApiService;
import com.reviewanalyzer.models.ReviewAnalysis;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AnalysisActivity extends AppCompatActivity {
    
    private RecyclerView recyclerView;
    private ProgressBar progressBar;
    private TextView tvTitle;
    private TextView tvTotalReviews;
    private TextView tvFakeCount;
    private TextView tvRealCount;
    private ReviewAnalysisAdapter reviewAdapter;
    private ApiService apiService;
    private String platformName;
    private String productId;
    private String productName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_analysis);

        // Get product info from intent
        platformName = getIntent().getStringExtra("platform_name");
        productId = getIntent().getStringExtra("product_id");
        productName = getIntent().getStringExtra("product_name");

        // Initialize views
        initViews();
        
        // Set up toolbar
        setupToolbar();
        
        // Initialize API service
        apiService = ApiService.getClient();
        
        // Load and analyze reviews
        loadAndAnalyzeReviews();
    }

    private void initViews() {
        recyclerView = findViewById(R.id.recyclerView_reviews);
        progressBar = findViewById(R.id.progressBar);
        tvTitle = findViewById(R.id.tv_title);
        tvTotalReviews = findViewById(R.id.tv_total_reviews);
        tvFakeCount = findViewById(R.id.tv_fake_count);
        tvRealCount = findViewById(R.id.tv_real_count);
        
        // Set title
        if (productName != null) {
            tvTitle.setText(productName + " Reviews");
        }
        
        // Set up RecyclerView
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        reviewAdapter = new ReviewAnalysisAdapter(this, new ArrayList<>());
        recyclerView.setAdapter(reviewAdapter);
    }

    private void setupToolbar() {
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
            getSupportActionBar().setTitle("Review Analysis");
        }
        
        toolbar.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });
    }

    private void loadAndAnalyzeReviews() {
        progressBar.setVisibility(View.VISIBLE);
        
        // Load demo reviews for now
        List<String> demoReviews = getDemoReviews();
        analyzeReviews(demoReviews);
        
        // Uncomment below to use real API
        /*
        apiService.getProductReviews(platformName, productId).enqueue(new Callback<ReviewResponse>() {
            @Override
            public void onResponse(Call<ReviewResponse> call, Response<ReviewResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    analyzeReviews(response.body().getReviews());
                } else {
                    progressBar.setVisibility(View.GONE);
                    showError("Failed to load reviews");
                }
            }

            @Override
            public void onFailure(Call<ReviewResponse> call, Throwable t) {
                progressBar.setVisibility(View.GONE);
                showError("Network error: " + t.getMessage());
            }
        });
        */
    }

    private List<String> getDemoReviews() {
        List<String> reviews = new ArrayList<>();
        
        reviews.add("This product is absolutely amazing! Best purchase ever! Everyone should buy it!");
        reviews.add("Good quality but a bit expensive. The battery lasts about 8 hours with heavy use.");
        reviews.add("Worst product ever! Broke after one week. Don't waste your money.");
        reviews.add("Average product. Does what it's supposed to do. Nothing special but works fine.");
        reviews.add("I love this so much! Perfect! Amazing! Wonderful! Best thing I've ever bought!");
        reviews.add("The camera quality is decent but the battery life could be better. Lasts about 6 hours.");
        reviews.add("Excellent build quality and fast performance. However, the screen could be brighter.");
        reviews.add("Perfect product! Amazing quality! Best buy ever! Everyone needs this!");
        reviews.add("Good value for money. Works as expected. Nothing extraordinary but reliable.");
        reviews.add("Terrible experience! Broke after 3 days. Customer service is horrible.");
        
        return reviews;
    }

    private void analyzeReviews(List<String> reviews) {
        // For demo, create mock analyses
        List<ReviewAnalysis> analyses = createMockAnalyses(reviews);
        
        // Update UI
        reviewAdapter.updateAnalyses(analyses);
        updateSummaryStats(analyses);
        progressBar.setVisibility(View.GONE);
        
        // Uncomment below to use real API
        /*
        apiService.batchAnalyze(reviews).enqueue(new Callback<List<ReviewAnalysis>>() {
            @Override
            public void onResponse(Call<List<ReviewAnalysis>> call, Response<List<ReviewAnalysis>> response) {
                progressBar.setVisibility(View.GONE);
                if (response.isSuccessful() && response.body() != null) {
                    List<ReviewAnalysis> analyses = response.body();
                    reviewAdapter.updateAnalyses(analyses);
                    updateSummaryStats(analyses);
                } else {
                    showError("Failed to analyze reviews");
                }
            }

            @Override
            public void onFailure(Call<List<ReviewAnalysis>> call, Throwable t) {
                progressBar.setVisibility(View.GONE);
                showError("Analysis error: " + t.getMessage());
            }
        });
        */
    }

    private List<ReviewAnalysis> createMockAnalyses(List<String> reviews) {
        List<ReviewAnalysis> analyses = new ArrayList<>();
        
        for (int i = 0; i < reviews.size(); i++) {
            String review = reviews.get(i);
            ReviewAnalysis analysis = new ReviewAnalysis();
            
            analysis.setReview(review);
            analysis.setReviewNumber(i + 1);
            
            // Simple demo logic for classification
            if (review.toLowerCase().contains("amazing") || 
                review.toLowerCase().contains("perfect") || 
                review.toLowerCase().contains("best") ||
                review.toLowerCase().contains("everyone")) {
                analysis.setPrediction("Fake");
                analysis.setConfidence(0.89);
                analysis.setReasoning("Highly likely to be fake due to overly enthusiastic language and lack of specific details.");
                analysis.setKeyIndicators(new String[]{"Excessive positive sentiment", "Lack of specific product details", "Generic promotional language"});
            } else if (review.toLowerCase().contains("hours") || 
                      review.toLowerCase().contains("battery") ||
                      review.toLowerCase().contains("however")) {
                analysis.setPrediction("Gold");
                analysis.setConfidence(0.92);
                analysis.setReasoning("Highly likely to be genuine review with specific details and natural language.");
                analysis.setKeyIndicators(new String[]{"Specific product details mentioned", "Balanced language", "Natural writing style"});
            } else {
                analysis.setPrediction("Fake");
                analysis.setConfidence(0.75);
                analysis.setReasoning("Probably fake due to generic language and suspicious patterns.");
                analysis.setKeyIndicators(new String[]{"Generic language", "Lack of specific details"});
            }
            
            analyses.add(analysis);
        }
        
        return analyses;
    }

    private void updateSummaryStats(List<ReviewAnalysis> analyses) {
        int totalReviews = analyses.size();
        int fakeCount = 0;
        int realCount = 0;
        
        for (ReviewAnalysis analysis : analyses) {
            if ("Fake".equals(analysis.getPrediction())) {
                fakeCount++;
            } else {
                realCount++;
            }
        }
        
        tvTotalReviews.setText(String.valueOf(totalReviews));
        tvFakeCount.setText(String.valueOf(fakeCount));
        tvRealCount.setText(String.valueOf(realCount));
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
