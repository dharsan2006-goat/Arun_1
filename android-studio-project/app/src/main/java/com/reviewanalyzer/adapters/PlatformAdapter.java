package com.reviewanalyzer.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import com.reviewanalyzer.R;
import com.reviewanalyzer.models.Platform;

public class PlatformAdapter extends RecyclerView.Adapter<PlatformAdapter.PlatformViewHolder> {
    
    private Context context;
    private List<Platform> platforms;
    private OnPlatformClickListener listener;

    public interface OnPlatformClickListener {
        void onPlatformClick(Platform platform);
    }

    public PlatformAdapter(Context context, List<Platform> platforms, OnPlatformClickListener listener) {
        this.context = context;
        this.platforms = platforms;
        this.listener = listener;
    }

    @NonNull
    @Override
    public PlatformViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_platform, parent, false);
        return new PlatformViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PlatformViewHolder holder, int position) {
        Platform platform = platforms.get(position);
        
        holder.tvLogo.setText(platform.getLogo());
        holder.tvName.setText(platform.getDisplayName());
        holder.tvDescription.setText(platform.getDescription());
        
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (listener != null) {
                    listener.onPlatformClick(platform);
                }
            }
        });
    }

    @Override
    public int getItemCount() {
        return platforms.size();
    }

    public void updatePlatforms(List<Platform> newPlatforms) {
        this.platforms = newPlatforms;
        notifyDataSetChanged();
    }

    static class PlatformViewHolder extends RecyclerView.ViewHolder {
        TextView tvLogo;
        TextView tvName;
        TextView tvDescription;

        public PlatformViewHolder(@NonNull View itemView) {
            super(itemView);
            tvLogo = itemView.findViewById(R.id.tv_platform_logo);
            tvName = itemView.findViewById(R.id.tv_platform_name);
            tvDescription = itemView.findViewById(R.id.tv_platform_description);
        }
    }
}
