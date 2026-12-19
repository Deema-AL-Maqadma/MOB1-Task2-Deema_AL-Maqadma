package com.example.mob1_task2_deema_al_maqadma.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mob1_task2_deema_al_maqadma.R;
import com.example.mob1_task2_deema_al_maqadma.model.Affirmation;

import java.util.List;

public class AffirmationsAdapter extends RecyclerView.Adapter<AffirmationsAdapter.ViewHolder> {

    private final List<Affirmation> dataset;

    public AffirmationsAdapter(List<Affirmation> dataset) {
        this.dataset = dataset;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView ivAffirmation;
        TextView tvAffirmation;

        public ViewHolder(View itemView) {
            super(itemView);
            ivAffirmation = itemView.findViewById(R.id.ivAffirmation);
            tvAffirmation = itemView.findViewById(R.id.tvAffirmation);
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_affirmation, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Affirmation item = dataset.get(position);
        holder.tvAffirmation.setText(item.getText());
        holder.ivAffirmation.setImageResource(item.getImageResId());
    }

    @Override
    public int getItemCount() {
        return dataset.size();
    }
}