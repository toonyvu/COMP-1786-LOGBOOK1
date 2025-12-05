package com.example.calculator;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;

import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {


    // DEFINING THE ELEMENTS INSIDE THE LAYOUT.
    protected static final char ADD = '+';
    protected static final char MINUS = '-';
    protected static final char DIV = '/';
    protected static final char MUL = 'X';
    protected static final char PERCENT = '%';

    private char currentSymbol;

    private double firstValue = Double.NaN;
    private double secondValue;

    private TextView inputDisplay, outputDisplay;
    private DecimalFormat decimalFormat;
    private MaterialButton button_0, button_1, button_2, button_3, button_4, button_5, button_6, button_7, button_8, button_9,
    button_dot, button_add, button_sub, button_mul, button_div, button_percent, button_clear, button_off, button_equal;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // WHEN APP OPENS, DEFINE THE DECIMAL FORMAT.
        decimalFormat = new DecimalFormat();


        // USING FINDVIEWBYID TO DEFINE THE ELEMENTS INSIDE THE LAYOUTS.
        inputDisplay = findViewById(R.id.input);
        outputDisplay = findViewById(R.id.output);

        button_0 = findViewById(R.id.btn_0);
        button_1 = findViewById(R.id.btn_1);
        button_2 = findViewById(R.id.btn_2);
        button_3 = findViewById(R.id.btn_3);
        button_4 = findViewById(R.id.btn_4);
        button_5 = findViewById(R.id.btn_5);
        button_6 = findViewById(R.id.btn_6);
        button_7 = findViewById(R.id.btn_7);
        button_8 = findViewById(R.id.btn_8);
        button_9 = findViewById(R.id.btn_9);

        button_add = findViewById(R.id.plus);
        button_sub = findViewById(R.id.minus);
        button_mul = findViewById(R.id.multiply);
        button_div = findViewById(R.id.division);
        button_clear = findViewById(R.id.clear);
        button_off = findViewById(R.id.off);
        button_equal = findViewById(R.id.equals);
        button_dot = findViewById(R.id.dot);
        button_percent = findViewById(R.id.percent);

        // IN EACH BUTTON, ADD A CLICK LISTENER TO CHECK WHEN A BUTTON IS PRESSED.
        // NUMBER BUTTONS:
        button_0.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("SetTextI18n")
            @Override
            public void onClick(View view) {
                // ADD THE CURRENT NUMBER TO THE INPUT DISPLAY.
                inputDisplay.setText(inputDisplay.getText() + "0");
            }
        });

        button_1.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("SetTextI18n")
            @Override
            public void onClick(View view) {
                inputDisplay.setText(inputDisplay.getText() + "1");
            }
        });

        button_2.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("SetTextI18n")
            @Override
            public void onClick(View view) {
                inputDisplay.setText(inputDisplay.getText() + "2");
            }
        });

        button_3.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("SetTextI18n")
            @Override
            public void onClick(View view) {
                inputDisplay.setText(inputDisplay.getText() + "3");
            }
        });

        button_4.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("SetTextI18n")
            @Override
            public void onClick(View view) {
                inputDisplay.setText(inputDisplay.getText() + "4");
            }
        });

        button_5.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("SetTextI18n")
            @Override
            public void onClick(View view) {
                inputDisplay.setText(inputDisplay.getText() + "5");
            }
        });

        button_6.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("SetTextI18n")
            @Override
            public void onClick(View view) {
                inputDisplay.setText(inputDisplay.getText() + "6");
            }
        });

        button_7.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("SetTextI18n")
            @Override
            public void onClick(View view) {
                inputDisplay.setText(inputDisplay.getText() + "7");
            }
        });

        button_8.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("SetTextI18n")
            @Override
            public void onClick(View view) {
                inputDisplay.setText(inputDisplay.getText() + "8");
            }
        });

        button_9.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("SetTextI18n")
            @Override
            public void onClick(View view) {
                inputDisplay.setText(inputDisplay.getText() + "9");
            }
        });


        // ARITHMETIC BUTTONS:
        button_add.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("SetTextI18n")
            @Override
            public void onClick(View view) {
                // SETTING THE CURRENT SYMBOL TO WHAT THE USER TYPED IN
                currentSymbol = ADD;
                // PERFORMS THE ALLCALCULATIONS FUNCTION
                allCalculations();
                //Setting the output display to the value typed in + arithmetic
                outputDisplay.setText(decimalFormat.format(firstValue) + "+");
                //Setting the input display to null to make space for the second value.
                inputDisplay.setText(null);
            }
        });

        button_sub.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("SetTextI18n")
            @Override
            public void onClick(View view) {
                currentSymbol = MINUS;
                allCalculations();
                outputDisplay.setText(decimalFormat.format(firstValue) + "-");
                inputDisplay.setText(null);
            }
        });

        button_mul.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("SetTextI18n")
            @Override
            public void onClick(View view) {
                currentSymbol = MUL;
                allCalculations();
                outputDisplay.setText(decimalFormat.format(firstValue) + "x");
                inputDisplay.setText(null);
            }
        });

        button_div.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("SetTextI18n")
            @Override
            public void onClick(View view) {
                currentSymbol = DIV;
                allCalculations();
                outputDisplay.setText(decimalFormat.format(firstValue) + "/");
                inputDisplay.setText(null);
            }
        });

        button_percent.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("SetTextI18n")
            @Override
            public void onClick(View view) {
                currentSymbol = PERCENT;
                allCalculations();
                outputDisplay.setText(decimalFormat.format(firstValue) + "%");
                inputDisplay.setText(null);
            }
        });

        button_dot.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("SetTextI18n")
            @Override
            public void onClick(View view) {
                inputDisplay.setText(inputDisplay.getText() + ".");
            }
        });

        button_clear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (inputDisplay.getText().length() > 0) {
                    CharSequence currentText = inputDisplay.getText();
                    inputDisplay.setText(currentText.subSequence(0, currentText.length() - 1));
                } else {
                    firstValue = Double.NaN;
                    secondValue = Double.NaN;
                    inputDisplay.setText("");
                    outputDisplay.setText("");
                }
            }
        });

        button_off.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });

        button_equal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                allCalculations();
                outputDisplay.setText(decimalFormat.format(firstValue));
                firstValue = Double.NaN;
                inputDisplay.setText("");
                currentSymbol = '0';
            }
        });
    }

    private void allCalculations() {
        try {
            if (Double.isNaN(firstValue)) {
                // first time: store the first value
                String inputText = inputDisplay.getText().toString();
                if (!inputText.isEmpty()) {
                    firstValue = Double.parseDouble(inputText);
                }
            } else {
                // second value for calculation
                String inputText = inputDisplay.getText().toString();
                if (!inputText.isEmpty()) {
                    secondValue = Double.parseDouble(inputText);

                    switch (currentSymbol) {
                        case ADD:
                            firstValue = firstValue + secondValue;
                            break;
                        case MINUS:
                            firstValue = firstValue - secondValue;
                            break;
                        case MUL:
                            firstValue = firstValue * secondValue;
                            break;
                        case DIV:
                            if (secondValue == 0) {
                                outputDisplay.setText("Error");
                                firstValue = Double.NaN;
                                return;
                            }
                            firstValue = firstValue / secondValue;
                            break;
                        case PERCENT:
                            firstValue = (firstValue * secondValue) / 100;
                            break;
                    }
                }
            }
        } catch (NumberFormatException e) {
            // Prevent crashing due to invalid input
            inputDisplay.setText("");
        }
    }

}