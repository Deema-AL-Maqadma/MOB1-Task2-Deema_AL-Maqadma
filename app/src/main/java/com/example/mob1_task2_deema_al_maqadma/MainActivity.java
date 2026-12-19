package com.example.mob1_task2_deema_al_maqadma;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // فتح التطبيق الأول (Dice Roller)
        findViewById(R.id.btnDice).setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, DiceRollerActivity.class))
        );

        // فتح التطبيق الثاني (Lemonade)
        findViewById(R.id.btnLemonade).setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, LemonadeActivity.class))
        );

//        // فتح التطبيق الثالث (Tip Calculator)
//        findViewById(R.id.btnTip).setOnClickListener(v ->
//                startActivity(new Intent(MainActivity.this, TipCalculatorActivity.class))
//        );
//
//        // فتح التطبيق الرابع (Affirmations)
//        findViewById(R.id.btnAffirmations).setOnClickListener(v ->
//                startActivity(new Intent(MainActivity.this, AffirmationsActivity.class))
//        );
//
//        // فتح التطبيق الخامس (Courses List)
//        findViewById(R.id.btnCourses).setOnClickListener(v ->
//                startActivity(new Intent(MainActivity.this, CoursesActivity.class))
//        );
    }
}