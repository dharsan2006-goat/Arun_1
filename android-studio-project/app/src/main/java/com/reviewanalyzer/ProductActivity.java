package com.reviewanalyzer;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import com.reviewanalyzer.adapters.ProductAdapter;
import com.reviewanalyzer.api.ApiService;
import com.reviewanalyzer.models.Product;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ProductActivity extends AppCompatActivity implements ProductAdapter.OnProductClickListener {
    
    private RecyclerView recyclerView;
    private ProgressBar progressBar;
    private EditText etSearch;
    private TextView tvTitle;
    private ProductAdapter productAdapter;
    private ApiService apiService;
    private String platformName;
    private String platformDisplayName;
    private List<Product> allProducts;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product);

        // Get platform info from intent
        platformName = getIntent().getStringExtra("platform_name");
        platformDisplayName = getIntent().getStringExtra("platform_display_name");

        // Initialize views
        initViews();
        
        // Set up toolbar
        setupToolbar();
        
        // Initialize API service
        apiService = ApiService.getClient();
        
        // Load products
        loadProducts();
    }

    private void initViews() {
        recyclerView = findViewById(R.id.recyclerView_products);
        progressBar = findViewById(R.id.progressBar);
        etSearch = findViewById(R.id.et_search);
        tvTitle = findViewById(R.id.tv_title);
        
        // Set title
        if (platformDisplayName != null) {
            tvTitle.setText(platformDisplayName + " Products");
        }
        
        // Set up RecyclerView
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        productAdapter = new ProductAdapter(this, new ArrayList<>(), this);
        recyclerView.setAdapter(productAdapter);
        
        // Set up search
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterProducts(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    private void setupToolbar() {
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
            getSupportActionBar().setTitle("Select Product");
        }
        
        toolbar.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });
    }

    private void loadProducts() {
        progressBar.setVisibility(View.VISIBLE);
        
        // Load demo products for now
        List<Product> demoProducts = getDemoProducts();
        allProducts = demoProducts;
        productAdapter.updateProducts(demoProducts);
        progressBar.setVisibility(View.GONE);
        
        // Uncomment below to use real API
        /*
        apiService.getProducts(platformName).enqueue(new Callback<List<Product>>() {
            @Override
            public void onResponse(Call<List<Product>> call, Response<List<Product>> response) {
                progressBar.setVisibility(View.GONE);
                if (response.isSuccessful() && response.body() != null) {
                    allProducts = response.body();
                    productAdapter.updateProducts(allProducts);
                } else {
                    showError("Failed to load products");
                }
            }

            @Override
            public void onFailure(Call<List<Product>> call, Throwable t) {
                progressBar.setVisibility(View.GONE);
                showError("Network error: " + t.getMessage());
            }
        });
        */
    }

    private List<Product> getDemoProducts() {
        List<Product> products = new ArrayList<>();
        
        if ("amazon".equals(platformName)) {
            Product iphone = new Product();
            iphone.setId("iphone15");
            iphone.setName("Apple iPhone 15");
            iphone.setPlatform("amazon");
            iphone.setReviewCount(1247);
            iphone.setAverageRating(4.2);
            products.add(iphone);
            
            Product samsung = new Product();
            samsung.setId("samsung_s23");
            samsung.setName("Samsung Galaxy S23");
            samsung.setPlatform("amazon");
            samsung.setReviewCount(892);
            samsung.setAverageRating(4.5);
            products.add(samsung);
            
            Product macbook = new Product();
            macbook.setId("macbook_air");
            macbook.setName("MacBook Air M2");
            macbook.setPlatform("amazon");
            macbook.setReviewCount(567);
            macbook.setAverageRating(4.7);
            products.add(macbook);
        } else if ("flipkart".equals(platformName)) {
            Product mi = new Product();
            mi.setId("mi_phone");
            mi.setName("Xiaomi Redmi Note 12");
            mi.setPlatform("flipkart");
            mi.setReviewCount(567);
            mi.setAverageRating(4.1);
            products.add(mi);
            
            Product realme = new Product();
            realme.setId("realme_phone");
            realme.setName("Realme GT 2");
            realme.setPlatform("flipkart");
            realme.setReviewCount(234);
            realme.setAverageRating(4.3);
            products.add(realme);
        } else {
            Product sample = new Product();
            sample.setId("sample1");
            sample.setName("Sample Product 1");
            sample.setPlatform("opspam");
            sample.setReviewCount(100);
            sample.setAverageRating(3.5);
            products.add(sample);
        }
        
        return products;
    }

    private void filterProducts(String searchTerm) {
        if (searchTerm == null || searchTerm.trim().isEmpty()) {
            productAdapter.updateProducts(allProducts);
            return;
        }
        
        List<Product> filteredProducts = new ArrayList<>();
        String term = searchTerm.toLowerCase().trim();
        
        for (Product product : allProducts) {
            if (product.getName().toLowerCase().contains(term)) {
                filteredProducts.add(product);
            }
        }
        
        productAdapter.updateProducts(filteredProducts);
    }

    @Override
    public void onProductClick(Product product) {
        Intent intent = new Intent(ProductActivity.this, AnalysisActivity.class);
        intent.putExtra("platform_name", platformName);
        intent.putExtra("product_id", product.getId());
        intent.putExtra("product_name", product.getName());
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
