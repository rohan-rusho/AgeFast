package com.examples.agefast;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import java.util.Calendar;

public class MainActivity extends AppCompatActivity {

    private EditText editTextBirthYear;
    private AppCompatButton btnCalc, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textAgeFastResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextBirthYear = findViewById(R.id.editTextBirthYear);
        btnCalc = findViewById(R.id.btnCalculateAgeFast);
        btnCopy = findViewById(R.id.btnCopyAgeFast);
        btnShare = findViewById(R.id.btnShareAgeFast);
        btnReset = findViewById(R.id.btnResetAgeFast);
        resultCard = findViewById(R.id.resultCardAgeFast);
        textAgeFastResult = findViewById(R.id.textAgeFastResult);

        resultCard.setVisibility(View.VISIBLE);
        textAgeFastResult.setText("Current age will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateAge();
            }
        });

        btnCopy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                copyResult();
            }
        });

        btnShare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                shareResult();
            }
        });

        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetFields();
            }
        });
    }

    private void calculateAge() {
        String yearStr = editTextBirthYear.getText().toString().trim();
        if (yearStr.isEmpty()) {
            Toast.makeText(this, "Enter your birth year.", Toast.LENGTH_SHORT).show();
            return;
        }
        try {
            int birthYear = Integer.parseInt(yearStr);
            int currentYear = Calendar.getInstance().get(Calendar.YEAR);
            if (birthYear > currentYear || birthYear <= 1900) {
                Toast.makeText(this, "Enter a valid birth year.", Toast.LENGTH_SHORT).show();
                return;
            }
            int age = currentYear - birthYear;
            resultText = "Current age: " + age;
            textAgeFastResult.setText(resultText);
            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Enter a valid year.", Toast.LENGTH_SHORT).show();
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("AgeFast Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextBirthYear.setText("");
        resultText = "";
        textAgeFastResult.setText("Current age will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}