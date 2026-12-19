package com.example.mob1_task2_deema_al_maqadma;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import java.util.Random;

public class LemonadeActivity extends AppCompatActivity {

    // الحالات الأربع للعبة الليمونادة
    private static final int SELECT = 1;
    private static final int SQUEEZE = 2;
    private static final int DRINK = 3;
    private static final int RESTART = 4;

    private int lemonadeState = SELECT;
    private int squeezeCount = 0;
    private final Random random = new Random();

    private ImageView ivLemon;
    private TextView tvLemonStep;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lemonade);

        ivLemon = findViewById(R.id.ivLemon);
        tvLemonStep = findViewById(R.id.tvLemonStep);
        CardView cardLemon = findViewById(R.id.cardLemon);

        // جعل الضغط على البطاقة أو الصورة يغير الحالة
        cardLemon.setOnClickListener(v -> handleLemonadeClick());
        ivLemon.setOnClickListener(v -> handleLemonadeClick());

        updateUI();
    }

    private void handleLemonadeClick() {
        switch (lemonadeState) {
            case SELECT:
                lemonadeState = SQUEEZE;
                // توليد عدد ضغطات عشوائي لعصر الليمونة (بين 2 إلى 4 مرات)
                squeezeCount = random.nextInt(3) + 2;
                break;

            case SQUEEZE:
                squeezeCount--;
                if (squeezeCount == 0) {
                    lemonadeState = DRINK;
                }
                break;

            case DRINK:
                lemonadeState = RESTART;
                break;

            case RESTART:
                lemonadeState = SELECT;
                break;
        }
        updateUI();
    }

    private void updateUI() {
        switch (lemonadeState) {
            case SELECT:
                ivLemon.setImageResource(R.drawable.lemon_tree);
                tvLemonStep.setText("Tap the lemon tree to select a lemon");
                break;
            case SQUEEZE:
                ivLemon.setImageResource(R.drawable.lemon_squeeze);
                tvLemonStep.setText("Keep tapping the lemon to squeeze it");
                break;
            case DRINK:
                ivLemon.setImageResource(R.drawable.lemon_drink);
                tvLemonStep.setText("Tap the lemonade to drink it");
                break;
            case RESTART:
                ivLemon.setImageResource(R.drawable.lemon_restart);
                tvLemonStep.setText("Tap the empty glass to start again");
                break;
        }
    }
}