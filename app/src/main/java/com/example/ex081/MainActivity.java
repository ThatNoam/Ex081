package com.example.ex081;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity implements View.OnClickListener{

    Button redBtn, blueBtn, resultsBtn;
    int rScore, bScore;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        redBtn = (Button) findViewById(R.id.RedBtn);
        blueBtn = (Button) findViewById(R.id.BlueBtn);
        resultsBtn = (Button) findViewById(R.id.ResultsBtn);

        blueBtn.setOnClickListener(this);

        redBtn.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {
                rScore += 2;
                return true;
            }
        });
    }

    @Override
    public void onClick(View v) {
        if (v == blueBtn){
            bScore++;
        }
    }
}