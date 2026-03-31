package com.reviewanalyzer.adapters;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import com.reviewanalyzer.R;
import com.reviewanalyzer.models.ReviewAnalysis;

public class ReviewAnalysisAdapter extends RecyclerView.Adapter<ReviewAnalysisAdapter.ReviewViewHolder> {
    
    private Context context;
    private List<ReviewAnalysis> analyses;

    public ReviewAnalysisAdapter(Context context, List<ReviewAnalysis> analyses) {
        this.context = context;
        this.analyses = analyses;
    }

    @NonNull
    @Override
    public ReviewViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_review_analysis, parent, false);
        return new ReviewViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ReviewViewHolder holder, int position) {
        ReviewAnalysis analysis = analyses.get(position);
        
        // Set review text
        holder.tvReviewText.setText("Review #" + analysis.getReviewNumber() + ": " + analysis.getReview());
        
        // Set prediction with color
        holder.tvPrediction.setText(analysis.getPrediction());
        holder.tvConfidence.setText(String.format("%.1f%%", analysis.getConfidence() * 100));
        
        if ("Fake".equals(analysis.getPrediction())) {
            holder.tvPrediction.setTextColor(Color.parseColor("#DC2626"));
            holder.cardContainer.setBackgroundColor(Color.parseColor("#FEF2F2"));
        } else {
            holder.tvPrediction.setTextColor(Color.parseColor("#16A34A"));
            holder.cardContainer.setBackgroundColor(Color.parseColor("#F0FDF4"));
        }
        
        // Set reasoning
        holder.tvReasoning.setText("Analysis: " + analysis.getReasoning());
        
        // Set key indicators
        if (analysis.getKeyIndicators() != null && analysis.getKeyIndicators().length > 0) {
            StringBuilder indicators = new StringBuilder("Key Indicators: ");
            for (int i = 0; i < analysis.getKeyIndicators().length; i++) {
                if (i > 0) indicators.append(" • ");
                indicators.append(analysis.getKeyIndicators()[i]);
            }
            holder.tvIndicators.setText(indicators.toString());
        } else {
            holder.tvIndicators.setText("Key Indicators: None detected");
        }
    }

    @Override
    public int getItemCount() {
        return analyses.size();
    }

    public void updateAnalyses(List<ReviewAnalysis> newAnalyses) {
        this.analyses = newAnalyses;
        notifyDataSetChanged();
    }

    static class ReviewViewHolder extends RecyclerView.ViewHolder {
        LinearLayout cardContainer;
        TextView tvReviewText;
        TextView tvPrediction;
        TextView tvConfidence;
        TextView tvReasoning;
        TextView tvIndicators;

        public ReviewViewHolder(@NonNull View itemView) {
            super(itemView);
            cardContainer = itemView.findViewById(R.id.card_container);
            tvReviewText = itemView.findViewById(R.id.tv_review_text);
            tvPrediction = itemView.findViewById(R.id.tv_prediction);
            tvConfidence = itemView.findViewById(R.id.tv_confidence);
            tvReasoning = itemView.findViewById(R.id.tv_reasoning);
            tvIndicators = itemView.findViewById(R.id.tv_indicators);
        }
    }
}
