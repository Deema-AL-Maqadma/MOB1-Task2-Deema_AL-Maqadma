package com.example.mob1_task2_deema_al_maqadma;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mob1_task2_deema_al_maqadma.adapter.CoursesAdapter;
import com.example.mob1_task2_deema_al_maqadma.model.Course;

import java.util.ArrayList;
import java.util.List;

public class CoursesActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_courses);

        RecyclerView rv = findViewById(R.id.rvCourses);
        // شبكة من عمودين
        rv.setLayoutManager(new GridLayoutManager(this, 2));

        List<Course> data = new ArrayList<>();
        data.add(new Course("Architecture", 58, R.drawable.image1));
        data.add(new Course("Automotive", 30, R.drawable.image2));
        data.add(new Course("Biology", 90, R.drawable.image3));
        data.add(new Course("Crafts", 121, R.drawable.image1));
        data.add(new Course("Business", 78, R.drawable.image2));
        data.add(new Course("Culinary", 118, R.drawable.image3));
        data.add(new Course("Design", 423, R.drawable.image1));
        data.add(new Course("Ecology", 28, R.drawable.image2));
        data.add(new Course("Engineering", 67, R.drawable.image3));
        data.add(new Course("Fashion", 92, R.drawable.image1));
        data.add(new Course("Finance", 100, R.drawable.image1));
        data.add(new Course("Film", 165, R.drawable.image2));
        data.add(new Course("Gaming", 37, R.drawable.image3));
        data.add(new Course("Geology", 290, R.drawable.image1));
        data.add(new Course("Architecture", 58, R.drawable.image1));
        data.add(new Course("Automotive", 30, R.drawable.image2));
        data.add(new Course("Biology", 90, R.drawable.image3));
        data.add(new Course("Crafts", 121, R.drawable.image1));

        rv.setAdapter(new CoursesAdapter(data));
    }
}