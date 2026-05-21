package com.example.svetofor;

import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.constraintlayout.widget.ConstraintLayout;

import android.widget.Button;
import android.widget.TextView;
import androidx.core.content.ContextCompat;


public class MainActivity extends AppCompatActivity {

    private ConstraintLayout myConstraintLayout;
    private TextView myTextView;
    private Button redButton;
    private Button greenButton;
    private Button yellowButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        myConstraintLayout = findViewById(R.id.root_layout);
        myTextView = findViewById(R.id.textView);
        redButton = findViewById(R.id.button_red);
        greenButton = findViewById(R.id.button_green);
        yellowButton = findViewById(R.id.button_yellow);


        Button yellowButton = findViewById(R.id.button_yellow);
        Button redButton = findViewById(R.id.button_red);
        Button greenButton = findViewById(R.id.button_green);
        yellowButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                myTextView.setText(R.string.yellow);
                myConstraintLayout.setBackgroundColor(ContextCompat
                        .getColor(MainActivity.this, R.color.yellow));
                yellowButton.setBackgroundColor(ContextCompat
                        .getColor(MainActivity.this, R.color.yellow));
                redButton.setBackgroundColor(ContextCompat
                        .getColor(MainActivity.this, R.color.d));
                greenButton.setBackgroundColor(ContextCompat
                        .getColor(MainActivity.this, R.color.d));

            }
        });

    }

    public void onRedButtonClick(View view) {
        myTextView.setText(R.string.red);
        myConstraintLayout.setBackgroundColor(ContextCompat.getColor(this, R.color.red));
        redButton.setBackgroundColor(ContextCompat.getColor(this, R.color.red));
        greenButton.setBackgroundColor(ContextCompat.getColor(this, R.color.d));
        yellowButton.setBackgroundColor(ContextCompat.getColor(MainActivity.this, R.color.d));
    }

    public void onGreenButtonClick(View view) {
        myTextView.setText(R.string.green);
        myConstraintLayout.setBackgroundColor(ContextCompat.getColor(this, R.color.green));
        greenButton.setBackgroundColor(ContextCompat.getColor(this, R.color.green));
        yellowButton.setBackgroundColor(ContextCompat.getColor(MainActivity.this, R.color.d));
        redButton.setBackgroundColor(ContextCompat.getColor(this, R.color.d));
    }
}
