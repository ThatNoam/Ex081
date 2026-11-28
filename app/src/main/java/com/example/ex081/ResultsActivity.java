package com.example.ex081;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.content.Intent;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ResultsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_results);

        TextView txtRed = findViewById(R.id.txtRed);
        TextView txtBlue = findViewById(R.id.txtBlue);
        TextView txtWinner = findViewById(R.id.txtWinner);
        Button backBtn = findViewById(R.id.BackBtn);

        Intent intent = getIntent();
        int red = intent.getIntExtra("red", 0);
        int blue = intent.getIntExtra("blue", 0);

        txtRed.setText(String.valueOf(red));
        txtBlue.setText(String.valueOf(blue));

        if (red > blue) {
            txtWinner.setText("Winner: Red");
        } else if (blue > red) {
            txtWinner.setText("Winner: Blue");
        } else {
            txtWinner.setText("Tie");
        }

        backBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                setResult(RESULT_OK);
                finish();
            }
        });
    }
}