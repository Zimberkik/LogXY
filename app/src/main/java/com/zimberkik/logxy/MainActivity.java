package com.zimberkik.logxy;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private static final int ACCENT = 0xFF2F6FED;
    private static final int MUTED = 0xFF5A6070;
    private static final int ORANGE = 0xFFEB7A2F;

    // Для чисел до 5 знаков максимум возможного показателя — 16 (2^16 = 65536)
    private static final int MAX_FIND_EXP = 16;

    private LinearLayout panelFinder, panelVisual;
    private TextView tabFinder, tabVisual, resultFinder, resultVisual;
    private EditText inputNumber, inputBase, inputPower;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        panelFinder = findViewById(R.id.panelFinder);
        panelVisual = findViewById(R.id.panelVisual);
        tabFinder = findViewById(R.id.tabFinder);
        tabVisual = findViewById(R.id.tabVisual);
        resultFinder = findViewById(R.id.resultFinder);
        resultVisual = findViewById(R.id.resultVisual);
        inputNumber = findViewById(R.id.inputNumber);
        inputBase = findViewById(R.id.inputBase);
        inputPower = findViewById(R.id.inputPower);

        tabFinder.setOnClickListener(v -> setMode(true));
        tabVisual.setOnClickListener(v -> setMode(false));

        findViewById(R.id.btnFind).setOnClickListener(v -> find());
        findViewById(R.id.btnVisual).setOnClickListener(v -> visualize());

        setMode(true);
    }

    private void setMode(boolean finder) {
        panelFinder.setVisibility(finder ? LinearLayout.VISIBLE : LinearLayout.GONE);
        panelVisual.setVisibility(finder ? LinearLayout.GONE : LinearLayout.VISIBLE);
        tabFinder.setBackgroundResource(finder ? R.drawable.bg_tab_selected : 0);
        tabVisual.setBackgroundResource(finder ? 0 : R.drawable.bg_tab_selected);
        tabFinder.setTextColor(finder ? Color.WHITE : MUTED);
        tabVisual.setTextColor(finder ? MUTED : Color.WHITE);
    }

    private void find() {
        String raw = inputNumber.getText().toString().trim();
        if (raw.isEmpty()) {
            showFinder("Enter a number", MUTED, 20);
            return;
        }

        long n;
        try {
            n = Long.parseLong(raw);
        } catch (NumberFormatException e) {
            showFinder("Enter a number", MUTED, 20);
            return;
        }

        if (n < 4) {
            showFinder("not a power", ORANGE, 26);
            return;
        }

        StringBuilder sb = new StringBuilder();

        for (int exp = MAX_FIND_EXP; exp >= 2; exp--) {
            long approx = (long) Math.round(Math.pow(n, 1.0 / exp));
            for (long base = Math.max(2, approx - 2); base <= approx + 2; base++) {
                if (powEquals(base, exp, n)) {
                    if (sb.length() > 0) sb.append("\n");
                    sb.append(base).append("^").append(exp);
                    break;
                }
            }
        }

        if (sb.length() == 0) {
            showFinder("not a power", ORANGE, 26);
        } else {
            showFinder(sb.toString(), ACCENT, 30);
        }
    }

    private boolean powEquals(long base, int exp, long target) {
        long value = 1;
        for (int i = 0; i < exp; i++) {
            value *= base;
            if (value > target) return false;
        }
        return value == target;
    }

    private void showFinder(String text, int color, float sizeSp) {
        resultFinder.setText(text);
        resultFinder.setTextColor(color);
        resultFinder.setTextSize(sizeSp);
    }

    private void visualize() {
        int base, power;
        try {
            base = Integer.parseInt(inputBase.getText().toString().trim());
            power = Integer.parseInt(inputPower.getText().toString().trim());
        } catch (NumberFormatException e) {
            showVisual("Enter base and power", ORANGE);
            return;
        }

        if (base < 2 || base > 9) {
            showVisual("Base must be 2-9", ORANGE);
            return;
        }
        if (power < 1 || power > 6) {
            showVisual("Power must be 1-6", ORANGE);
            return;
        }

        long value = 1;
        StringBuilder product = new StringBuilder();
        for (int i = 0; i < power; i++) {
            value *= base;
            if (i > 0) product.append("·");
            product.append(base);
        }

        long count = value / base;
        StringBuilder sum = new StringBuilder();
        long shown = Math.min(count, 12);
        for (long i = 0; i < shown; i++) {
            if (i > 0) sum.append("+");
            sum.append(base);
        }
        if (count > shown) sum.append("+…");

        String text = base + "^" + power + " = " + value + "\n"
                + product + "\n"
                + sum + "\n"
                + "Count: " + count + " times";

        showVisual(text, 0xFF1B1D22);
    }

    private void showVisual(String text, int color) {
        resultVisual.setText(text);
        resultVisual.setTextColor(color);
    }
}
