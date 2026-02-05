package com.example.calculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.w3c.dom.Text;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        calculator();
    }

    public void calculator() {


        Button button1 = findViewById(R.id.button1);
        button1.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {

                TextView textView1 = findViewById(R.id.textView1);
                TextView textView2 = findViewById(R.id.textView2);
                TextView answer = findViewById(R.id.answer);

                double num1 = Double.parseDouble(String.valueOf(textView1.getText()));
                double num2 = Double.parseDouble(String.valueOf(textView2.getText()));

                double result = num1 + num2;
                answer.setText(String.valueOf(result));
            }
        });

        Button button2 = findViewById(R.id.button2);
        button2.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {

                TextView textView1 = findViewById(R.id.textView1);
                TextView textView2 = findViewById(R.id.textView2);
                TextView answer = findViewById(R.id.answer);

                double num1 = Double.parseDouble(String.valueOf(textView1.getText()));
                double num2 = Double.parseDouble(String.valueOf(textView2.getText()));

                double result = num1 - num2;
                answer.setText(String.valueOf(result));
            }
        });

        Button button3 = findViewById(R.id.button3);
        button3.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                TextView textView1 = findViewById(R.id.textView1);
                TextView textView2 = findViewById(R.id.textView2);
                TextView answer = findViewById(R.id.answer);

                double num1 = Double.parseDouble(String.valueOf(textView1.getText()));
                double num2 = Double.parseDouble(String.valueOf(textView2.getText()));

                double result = num1 * num2;
                answer.setText(String.valueOf(result));
            }


        });

        Button button4 = findViewById(R.id.button4);
        button4.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                TextView textView1 = findViewById(R.id.textView1);
                TextView textView2 = findViewById(R.id.textView2);
                TextView answer = findViewById(R.id.answer);

                double num1 = Double.parseDouble(String.valueOf(textView1.getText()));
                double num2 = Double.parseDouble(String.valueOf(textView2.getText()));

                if (num2 == 0) {
                    answer.setText("Cant do that");
                } else {
                    double result = num1 / num2;
                    answer.setText(String.valueOf(result));
                }

            }

        });

        Button button5 = findViewById(R.id.button5);
        button5.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                TextView textView1 = findViewById(R.id.textView1);
                TextView textView2 = findViewById(R.id.textView2);
                TextView answer = findViewById(R.id.answer);

                double num1 = Double.parseDouble(String.valueOf(textView1.getText()));
                double num2 = Double.parseDouble(String.valueOf(textView2.getText()));

                if (num2 == 0) {
                    answer.setText("Cant mod");
                } else {
                    double result = num1 % num2;
                    answer.setText(String.valueOf(result));
                }
            }


        }

        );

    }
}

