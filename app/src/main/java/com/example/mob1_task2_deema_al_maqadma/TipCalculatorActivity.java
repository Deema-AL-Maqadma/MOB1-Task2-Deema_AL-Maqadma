package com.example.mob1_task2_deema_al_maqadma;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.switchmaterial.SwitchMaterial;
import java.util.Locale;

public class TipCalculatorActivity extends AppCompatActivity {

    private EditText etBillAmount, etTipPercentage;
    private SwitchMaterial switchRoundUp;
    private TextView tvTipResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tip_calculator);

        etBillAmount = findViewById(R.id.etBillAmount);
        etTipPercentage = findViewById(R.id.etTipPercentage);
        switchRoundUp = findViewById(R.id.switchRoundUp);
        tvTipResult = findViewById(R.id.tvTipResult);

        // مراقبة التعديل الفوري عند الكتابة
        TextWatcher watcher = new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int count, int after) {
                calculateTip();
            }
            @Override public void afterTextChanged(Editable s) {}
        };

        etBillAmount.addTextChangedListener(watcher);
        etTipPercentage.addTextChangedListener(watcher);
        switchRoundUp.setOnCheckedChangeListener((buttonView, isChecked) -> calculateTip());
    }

    private void calculateTip() {
        String billStr = etBillAmount.getText().toString();
        String tipStr = etTipPercentage.getText().toString();

        if (billStr.isEmpty()) {
            tvTipResult.setText("Tip Amount: $0.00");
            return;
        }

        double bill = Double.parseDouble(billStr);
        double tipPercent = tipStr.isEmpty() ? 0 : Double.parseDouble(tipStr);

        double tip = (bill * tipPercent) / 100.0;

        if (switchRoundUp.isChecked()) {
            tip = Math.ceil(tip);
        }

        tvTipResult.setText(String.format(Locale.US, "Tip Amount: $%.2f", tip));
    }
}