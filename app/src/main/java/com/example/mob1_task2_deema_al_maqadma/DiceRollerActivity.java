package com.example.mob1_task2_deema_al_maqadma;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import java.util.Random;

public class DiceRollerActivity extends AppCompatActivity {

    private ImageView ivDice;
    private final Random random = new Random();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dice_roller);

        ivDice = findViewById(R.id.ivDice);
        Button btnRoll = findViewById(R.id.btnRoll);

        btnRoll.setOnClickListener(v -> rollDice());
    }

    private void rollDice() {
        int diceNumber = random.nextInt(6) + 1; // توليد رقم من 1 إلى 6
        int drawableResource;

        switch (diceNumber) {
            case 1: drawableResource = R.drawable.dice_1; break;
            case 2: drawableResource = R.drawable.dice_2; break;
            case 3: drawableResource = R.drawable.dice_3; break;
            case 4: drawableResource = R.drawable.dice_4; break;
            case 5: drawableResource = R.drawable.dice_5; break;
            default: drawableResource = R.drawable.dice_6; break;
        }

        ivDice.setImageResource(drawableResource);
    }
}