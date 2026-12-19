package com.example.mob1_task2_deema_al_maqadma.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mob1_task2_deema_al_maqadma.R;
import com.example.mob1_task2_deema_al_maqadma.model.Course;

import java.util.List;

public class CoursesAdapter extends RecyclerView.Adapter<CoursesAdapter.ViewHolder> {

    private final List<Course> dataset;

    public CoursesAdapter(List<Course> dataset) {
        this.dataset = dataset;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView ivCourse;
        TextView tvCourseName, tvCourseCount;

        public ViewHolder(View itemView) {
            super(itemView);
            ivCourse = itemView.findViewById(R.id.ivCourse);
            tvCourseName = itemView.findViewById(R.id.tvCourseName);
            tvCourseCount = itemView.findViewById(R.id.tvCourseCount);
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_course, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Course item = dataset.get(position);
        holder.tvCourseName.setText(item.getName());
        holder.tvCourseCount.setText(String.valueOf(item.getCount()));
        holder.ivCourse.setImageResource(item.getImageResId());
    }

    @Override
    public int getItemCount() {
        return dataset.size();
    }
}