package com.example.arplacementapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    Spinner spinnerDrills;
    ImageView imageDrill;
    TextView tvDescription, tvTips;
    Button btnStartAR;

    String selectedDrill = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        spinnerDrills = findViewById(R.id.spinnerDrills);
        imageDrill = findViewById(R.id.imageDrill);
        tvDescription = findViewById(R.id.tvDescription);
        tvTips = findViewById(R.id.tvTips);
        btnStartAR = findViewById(R.id.btnStartAR);

        // Setup Spinner values
        String[] drills = {"Select Drill","Drill 1", "Drill 2", "Drill 3"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, drills);
        spinnerDrills.setAdapter(adapter);

        // When user selects a drill
        spinnerDrills.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                switch (position) {
                    case 1:
                        selectedDrill = "DRILL_1";
                        imageDrill.setImageResource(R.drawable.ic_investment);
                        tvDescription.setText("Drill 1: Standard drill for basic tasks.");
                        tvTips.setText("Tip: Use in small areas for best tracking.");
                        break;
                    case 2:
                        selectedDrill = "DRILL_2";
                        imageDrill.setImageResource(R.drawable.ic_business);
                        tvDescription.setText("Drill 2: Heavy duty drill for tough surfaces.");
                        tvTips.setText("Tip: Ensure your space is clear of obstacles.");
                        break;
                    case 3:
                        selectedDrill = "DRILL_3";
                        imageDrill.setImageResource(R.drawable.ic_loan);
                        tvDescription.setText("Drill 3: Compact drill for tight spaces.");
                        tvTips.setText("Tip: Hold your device steady during placement.");
                        break;
                    default:
                        selectedDrill = "";
                        imageDrill.setImageResource(R.mipmap.ic_launcher);
                        tvDescription.setText("Description: ");
                        tvTips.setText("Tip: ");
                        break;
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

        // Start AR button
        btnStartAR.setOnClickListener(v -> {
            if (selectedDrill.isEmpty()) {
                Toast.makeText(this, "Please select a drill first!", Toast.LENGTH_SHORT).show();
                return;
            }

            Intent intent = new Intent(MainActivity.this, ARActivity.class);
            intent.putExtra("selected_drill", selectedDrill);
            startActivity(intent);
        });
    }
}
