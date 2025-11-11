package com.example.zadanie_9;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText weight;
    private EditText height;
    private Button button;
    private TextView result;
    private TextView bmi_category;

    private Button reset;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        weight = findViewById(R.id.weight);
        height = findViewById(R.id.height);
        button = findViewById(R.id.button);
        result = findViewById(R.id.result);
        bmi_category = findViewById(R.id.bmi_category);
        reset = findViewById(R.id.reset);

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateBmi();
            }
        });

        reset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                height.setText("");
                weight.setText("");
                bmi_category.setText("");
                result.setText("");
            }
        });
    }

    private void calculateBmi() {
        String weightStr = weight.getText().toString();
        String heightStr = height.getText().toString();


        if (weightStr.isEmpty() || heightStr.isEmpty()) {
            AlertDialog.Builder alertDialog = new AlertDialog.Builder(MainActivity.this);
            alertDialog.setTitle("Błąd walidacji");
            alertDialog.setMessage(R.string.error_empty_fields);

            alertDialog.setNegativeButton("OK", new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which) {
                    dialog.dismiss();
                }
            });

            AlertDialog dialog = alertDialog.create();
            dialog.show();
            return;
        }

        float weight = Float.parseFloat(weightStr);
        float heightCm = Float.parseFloat(heightStr);

        if (weight <= 0 || heightCm <= 0) {
            AlertDialog.Builder alertDialog = new AlertDialog.Builder(MainActivity.this);
            alertDialog.setTitle("Błąd walidacji");
            alertDialog.setMessage(R.string.error_zero_values);

            alertDialog.setNegativeButton("OK", new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which) {
                    dialog.dismiss();
                }
            });
            AlertDialog dialog = alertDialog.create();
            dialog.show();
            return;
        }

        float heightM = heightCm / 100.0f;
        float bmi = weight / (heightM * heightM);


        String bmiCategoryString;
        if (bmi < 18.5f) {
            bmiCategoryString = getString(R.string.bmi_under);
            bmi_category.setTextColor(getResources().getColor(R.color.orange));
        } else if (bmi < 25f) {
            bmiCategoryString = getString(R.string.bmi_normal);
            bmi_category.setTextColor(getResources().getColor(R.color.green));
        } else if (bmi < 30f) {
            bmiCategoryString = getString(R.string.bmi_above);
            bmi_category.setTextColor(getResources().getColor(R.color.orange));
        } else {
            bmiCategoryString = getString(R.string.bmi_above_plus);
            bmi_category.setTextColor(getResources().getColor(R.color.red));
        }


        Toast.makeText(this, bmiCategoryString, Toast.LENGTH_SHORT).show();
        bmi_category.setText(bmiCategoryString);

        String bmiResultString = String.format("%.2f", bmi);
        String resultPrefix = getResources().getString(R.string.bmi_result_prefix);
        result.setText(resultPrefix + " " + bmiResultString);
    }


}