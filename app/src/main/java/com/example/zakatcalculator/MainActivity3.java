package com.example.zakatcalculator;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

public class MainActivity3 extends AppCompatActivity {

    TextInputEditText inputCash,inputBank,inputGold,inputSilver,inputMobileBank,inputBusinessGoods,inputReceivable,inputDebt;
    MaterialButton calculateButton;
    TextView resultText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main3);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        inputCash = findViewById(R.id.inputCash);
        inputBank = findViewById(R.id.inputBank);
        inputGold = findViewById(R.id.inputGold);
        inputSilver = findViewById(R.id.inputSilver);
        inputMobileBank = findViewById(R.id.inputMobileBank);
        inputBusinessGoods = findViewById(R.id.inputBusinessGoods);
        inputReceivable = findViewById(R.id.inputReceivable);
        inputDebt = findViewById(R.id.inputDebt);
        calculateButton = findViewById(R.id.calculateButton);
        resultText = findViewById(R.id.resultText);

        calculateButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String Scash = inputCash.getText().toString();
                String Sbank = inputBank.getText().toString();
                String Sgold = inputGold.getText().toString();
                String Ssilver = inputSilver.getText().toString();
                String Smobilebank = inputMobileBank.getText().toString();
                String Sbusinessgoods = inputBusinessGoods.getText().toString();
                String Sreceivable  = inputReceivable.getText().toString();
                String Sdebt = inputDebt.getText().toString();


                if (Scash.length()>0 && Sbank.length()>0 && Sgold.length()>0 && Ssilver.length()>0 && Smobilebank.length()>0 && Sbusinessgoods.length()>0 && Sreceivable.length()>0 && Sdebt.length()>0 ){

                    float cash = Float.parseFloat(Scash);
                    float bank = Float.parseFloat(Sbank);
                    float gold = Float.parseFloat(Sgold);
                    float silver = Float.parseFloat(Ssilver);
                    float mobilebank = Float.parseFloat(Smobilebank);
                    float businessgoods = Float.parseFloat(Sbusinessgoods);
                    float receivable = Float.parseFloat(Sreceivable);
                    float debt = Float.parseFloat(Sdebt);

                    // Total wealth
                    float totalAssets = cash + bank + gold + silver + mobilebank + businessgoods + receivable;

                    // Subtract debt
                    float netWealth = totalAssets - debt;

                    // Zakat is 2.5%
                    float zakat = 0;
                    if (netWealth >= 87810)  {
                        zakat = netWealth * 0.025f;

                        resultText.setText("মোট যাকাতযোগ্য সম্পদ : ৳ " + netWealth+"\nযাকাত : "+zakat+"টাকা");
                    }else {
                        resultText.setText("আপনার যাকাতযোগ্য সম্পদ নেসাবের চেয়ে কম 'যাকাত আবশ্যক নয়'");
                    }

                }else {
                    resultText.setText("please input all fields");
                    inputCash.setError("Enter your Cash ৳");
                    inputBank.setError("Enter your Bank ৳");
                    inputGold.setError("Enter your Gold ৳");
                    inputSilver.setError("Enter your Silver ৳");
                    inputMobileBank.setError("Enter your MobileBank ৳");
                    inputBusinessGoods.setError("Enter your BusinessGoods ৳");
                    inputReceivable.setError("Enter your Receivable ৳");
                    inputDebt.setError("Enter your Debt ৳");
                    Toast.makeText(MainActivity3.this,"Please Enter a Number",Toast.LENGTH_LONG).show();
                }


            }
        });
    }
}