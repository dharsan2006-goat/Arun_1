package com.reviewanalyzer.api;

import java.util.List;
import java.util.Map;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;
import com.reviewanalyzer.models.Platform;
import com.reviewanalyzer.models.Product;
import com.reviewanalyzer.models.ReviewAnalysis;

public interface ApiService {

    // Base URL - change to your server IP when deploying
    String BASE_URL = "http://10.0.2.2:8000/"; // For Android emulator
    // String BASE_URL = "http://localhost:8000/"; // For testing
    // String BASE_URL = "http://YOUR_SERVER_IP:8000/"; // For real device

    @GET("platforms")
    Call<List<Platform>> getPlatforms();

    @GET("platforms/{platform}/products")
    Call<List<Product>> getProducts(@Path("platform") String platform);

    @GET("platforms/{platform}/products/{product_id}/reviews")
    Call<Map<String, Object>> getProductReviews(@Path("platform") String platform, @Path("product_id") String productId);

    @POST("analyze-detailed")
    Call<ReviewAnalysis> analyzeDetailed(@Body Map<String, String> request);

    @POST("batch-analyze")
    Call<List<ReviewAnalysis>> batchAnalyze(@Body Map<String, Object> request);

    class ApiClient {
        private static Retrofit retrofit = null;

        public static Retrofit getClient() {
            if (retrofit == null) {
                retrofit = new Retrofit.Builder()
                        .baseUrl(BASE_URL)
                        .addConverterFactory(GsonConverterFactory.create())
                        .build();
            }
            return retrofit;
        }
    }

    // Static method to get API service
    static ApiService getClient() {
        return ApiClient.getClient().create(ApiService.class);
    }

    // Helper method for demo analysis
    static ReviewAnalysis createDemoAnalysis(String review) {
        ReviewAnalysis analysis = new ReviewAnalysis();
        analysis.setReview(review);
        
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
}
