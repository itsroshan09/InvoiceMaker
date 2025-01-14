package com.example.invoicemaker;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText customerName = findViewById(R.id.customername);
        EditText contactNo = findViewById(R.id.contactno);
        EditText projectName = findViewById(R.id.projectname);
        EditText collegeName = findViewById(R.id.collegename);
        EditText totalAmount = findViewById(R.id.totalamount);
        EditText amountReceived = findViewById(R.id.amountreceived);
        EditText dateEdit = findViewById(R.id.date);

        Button generateButton = findViewById(R.id.generate);
        generateButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(customerName.getText().toString().equals("") | contactNo.getText().toString().equals("") | projectName.getText().toString().equals("") | collegeName.getText().toString().equals("") | totalAmount.getText().toString().equals("") | amountReceived.getText().toString().equals("") | dateEdit.getText().toString().equals("")){
                    Toast toast=Toast.makeText(getApplicationContext(),"Fill All Information...!!",Toast.LENGTH_SHORT);
                    toast.setMargin(50,50);
                    toast.show();
                }
                else {

                    Intent intent = new Intent(MainActivity.this, InvoiceActivity.class);
                    intent.putExtra("customerName", customerName.getText().toString());
                    intent.putExtra("contactNo", contactNo.getText().toString());
                    intent.putExtra("projectName", projectName.getText().toString());
                    intent.putExtra("collegeName", collegeName.getText().toString());
                    intent.putExtra("totalAmount", totalAmount.getText().toString());
                    intent.putExtra("amountReceived", amountReceived.getText().toString());
                    intent.putExtra("date", dateEdit.getText().toString());
                    startActivity(intent);
                }
            }
        });
    }
}
