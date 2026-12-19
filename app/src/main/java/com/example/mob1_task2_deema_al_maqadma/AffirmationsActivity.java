package com.example.mob1_task2_deema_al_maqadma;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mob1_task2_deema_al_maqadma.adapter.AffirmationsAdapter;
import com.example.mob1_task2_deema_al_maqadma.model.Affirmation;

import java.util.ArrayList;
import java.util.List;

public class AffirmationsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_affirmations);

        RecyclerView rv = findViewById(R.id.rvAffirmations);
        rv.setLayoutManager(new LinearLayoutManager(this));

        List<Affirmation> data = new ArrayList<>();
        data.add(new Affirmation("I am strong.", R.drawable.image1));
        data.add(new Affirmation("I believe in myself.", R.drawable.image2));
        data.add(new Affirmation("Each day is a new opportunity.", R.drawable.image3));
        data.add(new Affirmation("I can achieve greatness.", R.drawable.image1));
        data.add(new Affirmation("I am resilient.", R.drawable.image2));

        rv.setAdapter(new AffirmationsAdapter(data));
    }
}