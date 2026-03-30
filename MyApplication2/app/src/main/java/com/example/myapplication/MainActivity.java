package com.example.myapplication;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
public class MainActivity extends AppCompatActivity {
    EditText num1, num2;
    Button btnAdd, btnSub, btnMul, btnDiv;
    TextView result;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        num1 = findViewById(R.id.Num1);
        num2 = findViewById(R.id.Num2);
        btnAdd = findViewById(R.id.btnAdd);
        btnSub = findViewById(R.id.btnSub);
        btnMul = findViewById(R.id.btnMul);
        btnDiv = findViewById(R.id.btnDiv);
        result = findViewById(R.id.result);
        btnAdd.setOnClickListener(v -> calculate("+"));
        btnSub.setOnClickListener(v -> calculate("-"));
        btnMul.setOnClickListener(v -> calculate("*"));
        btnDiv.setOnClickListener(v -> calculate("/"));
    }
    private void calculate(String operator) {
        String n1 = num1.getText().toString().trim();
        String n2 = num2.getText().toString().trim();
        if (n1.isEmpty() || n2.isEmpty()) {
            result.setText("Please enter both numbers");
            return;
        }
        try {
            int number1 = Integer.parseInt(n1);
            int number2 = Integer.parseInt(n2);
            int output = 0;
            switch (operator) {
                case "+":
                    output = number1 + number2;
                    break;
                case "-":
                    output = number1 - number2;
                    break;
                case "*":
                    output = number1 * number2;
                    break;
                case "/":
                    output = number1 / number2;
                    break;
            }
            result.setText("Result : " + output);
        } catch (NumberFormatException e) {
            result.setText("Invalid input");
        }
    }
}
