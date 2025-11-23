package com.naffagames.fruit.knife.slicer;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

public class MainActivity extends AppCompatActivity {

    private EditText inputSeconds;
    private AppCompatButton btnCalculate, btnCopyResult, btnShareResult, btnReset;
    private CardView resultCardTimeBreak;
    private TextView textTimeResult;
    private String timeBreakResult = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputSeconds = findViewById(R.id.inputSeconds);
        btnCalculate = findViewById(R.id.btnCalculate);
        btnCopyResult = findViewById(R.id.btnCopyResult);
        btnShareResult = findViewById(R.id.btnShareResult);
        btnReset = findViewById(R.id.btnReset);
        resultCardTimeBreak = findViewById(R.id.resultCardTimeBreak);
        textTimeResult = findViewById(R.id.textTimeResult);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateTimeBreakdown();
            }
        });

        btnCopyResult.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                copyResult();
            }
        });

        btnShareResult.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                shareResult();
            }
        });

        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetAll();
            }
        });
    }

    private void calculateTimeBreakdown() {
        String secondsStr = inputSeconds.getText().toString().trim();
        if (TextUtils.isEmpty(secondsStr)) {
            Toast.makeText(this, "Please enter seconds!", Toast.LENGTH_SHORT).show();
            return;
        }
        int seconds;
        try {
            seconds = Integer.parseInt(secondsStr);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid number!", Toast.LENGTH_SHORT).show();
            return;
        }
        if (seconds < 0) {
            Toast.makeText(this, "Enter positive value.", Toast.LENGTH_SHORT).show();
            return;
        }
        int hours = seconds / 3600;
        int minutes = (seconds % 3600) / 60;
        int sec = seconds % 60;

        timeBreakResult = String.format(
                "Hour: %d\nMinute: %d\nSecond: %d\n\nHH:MM:SS = %02d:%02d:%02d",
                hours, minutes, sec, hours, minutes, sec
        );

        textTimeResult.setText(timeBreakResult);
        resultCardTimeBreak.setVisibility(View.VISIBLE);
    }

    private void copyResult() {
        if (TextUtils.isEmpty(timeBreakResult)) {
            Toast.makeText(this, "Nothing to copy", Toast.LENGTH_SHORT).show();
            return;
        }
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("TimeBreak Result", timeBreakResult);
        if (clipboard != null) {
            clipboard.setPrimaryClip(clip);
            Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
        }
    }

    private void shareResult() {
        if (TextUtils.isEmpty(timeBreakResult)) {
            Toast.makeText(this, "Nothing to share", Toast.LENGTH_SHORT).show();
            return;
        }
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, timeBreakResult + " (via TimeBreak!)");
        startActivity(Intent.createChooser(shareIntent, "Share TimeBreak Result"));
    }

    private void resetAll() {
        inputSeconds.setText("");
        timeBreakResult = "";
        textTimeResult.setText("Time will appear here");
        resultCardTimeBreak.setVisibility(View.GONE);
    }
}