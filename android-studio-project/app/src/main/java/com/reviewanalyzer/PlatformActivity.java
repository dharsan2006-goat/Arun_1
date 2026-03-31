package com.reviewanalyzer;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import com.reviewanalyzer.adapters.PlatformAdapter;
import com.reviewanalyzer.api.ApiService;
import com.reviewanalyzer.models.Platform;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class PlatformActivity extends AppCompatActivity implements PlatformAdapter.OnPlatformClickListener {
    
    private RecyclerView recyclerView;
    private ProgressBar progressBar;
    private TextView tvTitle;
    private PlatformAdapter platformAdapter;
    private ApiService apiService;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_platform);

        // Initialize views
        initViews();
        
        // Set up toolbar
        setupToolbar();
        
        // Initialize API service
        apiService = ApiService.getClient();
        
        // Load platforms
        loadPlatforms();
    }

    private void initViews() {
        recyclerView = findViewById(R.id.recyclerView_platforms);
        progressBar = findViewById(R.id.progressBar);
        tvTitle = findViewById(R.id.tv_title);
        
        // Set up RecyclerView
        recyclerView.setLayoutManager(new GridLayoutManager(this, 2));
        platformAdapter = new PlatformAdapter(this, new ArrayList<>(), this);
        recyclerView.setAdapter(platformAdapter);
    }

    private void setupToolbar() {
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
            getSupportActionBar().setTitle("Select Platform");
        }
        
        toolbar.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });
    }

    private void loadPlatforms() {
        progressBar.setVisibility(View.VISIBLE);
        
        // Load demo platforms for now
        List<Platform> demoPlatforms = getDemoPlatforms();
        platformAdapter.updatePlatforms(demoPlatforms);
        progressBar.setVisibility(View.GONE);
        
        // Uncomment below to use real API
        /*
        apiService.getPlatforms().enqueue(new Callback<List<Platform>>() {
            @Override
            public void onResponse(Call<List<Platform>> call, Response<List<Platform>> response) {
                progressBar.setVisibility(View.GONE);
                if (response.isSuccessful() && response.body() != null) {
                    platformAdapter.updatePlatforms(response.body());
                } else {
                    showError("Failed to load platforms");
                }
            }

            @Override
            public void onFailure(Call<List<Platform>> call, Throwable t) {
                progressBar.setVisibility(View.GONE);
                showError("Network error: " + t.getMessage());
            }
        });
        */
    }

    private List<Platform> getDemoPlatforms() {
        List<Platform> platforms = new ArrayList<>();
        
        Platform amazon = new Platform();
        amazon.setName("amazon");
        amazon.setDisplayName("Amazon");
        amazon.setLogo("🛒");
        amazon.setDescription("World's largest online marketplace");
        platforms.add(amazon);
        
        Platform flipkart = new Platform();
        flipkart.setName("flipkart");
        flipkart.setDisplayName("Flipkart");
        flipkart.setLogo("🛍️");
        flipkart.setDescription("India's leading e-commerce platform");
        platforms.add(flipkart);
        
        Platform opspam = new Platform();
        opspam.setName("opspam");
        opspam.setDisplayName("OpSpam Dataset");
        opspam.setLogo("📊");
        opspam.setDescription("Deceptive opinion spam corpus");
        platforms.add(opspam);
        
        return platforms;
    }

    @Override
    public void onPlatformClick(Platform platform) {
        Intent intent = new Intent(PlatformActivity.this, ProductActivity.class);
        intent.putExtra("platform_name", platform.getName());
        intent.putExtra("platform_display_name", platform.getDisplayName());
        startActivity(intent);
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
