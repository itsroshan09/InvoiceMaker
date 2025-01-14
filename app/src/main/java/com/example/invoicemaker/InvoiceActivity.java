package com.example.invoicemaker;



import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.print.PrintAttributes;
import android.print.PrintDocumentAdapter;
import android.print.PrintManager;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

        public class InvoiceActivity extends AppCompatActivity {

            @SuppressLint("SetTextI18n")
            @Override
            protected void onCreate(Bundle savedInstanceState) {
                super.onCreate(savedInstanceState);
                setContentView(R.layout.activity_invoice);

                Intent intent = getIntent();
                String customerName = intent.getStringExtra("customerName");
                String contactNo = intent.getStringExtra("contactNo");
                String projectName = intent.getStringExtra("projectName");
                String collegeName = intent.getStringExtra("collegeName");
                String totalAmount = intent.getStringExtra("totalAmount");
                String amountReceived = intent.getStringExtra("amountReceived");
                String date = intent.getStringExtra("date");

                TextView customerName2 = findViewById(R.id.customername2);
                TextView contact2 = findViewById(R.id.contact2);
                TextView topic2 = findViewById(R.id.topic2);
                TextView date2 = findViewById(R.id.date2);
                TextView total2 = findViewById(R.id.total2);
                TextView college2 = findViewById(R.id.college2);
                TextView received2 = findViewById(R.id.received2);
                TextView balance2 = findViewById(R.id.balance2);

                customerName2.setText(customerName);
                contact2.setText(contactNo);
                topic2.setText(projectName);
                date2.setText(date);
                total2.setText(String.format("₹%s", totalAmount));
                college2.setText(collegeName);
                received2.setText(String.format("₹%s", amountReceived));
                int totalAmount2 = Integer.parseInt(totalAmount);
                int amountReceived2 = Integer.parseInt(amountReceived);
                balance2.setText(String.format("₹%d", totalAmount2 - amountReceived2));

                // Assuming you have a Button in your layout with the ID "printButton"
                Button printButton = findViewById(R.id.printButton);

                printButton.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        printInvoice();
                    }
                });
            }

            private void printInvoice() {
                // Assuming you have a layout in your activity with the ID "invoiceLayout"
                View invoiceView = findViewById(R.id.invoicelayout);

                PrintManager printManager = (PrintManager) getSystemService(PRINT_SERVICE);
                String jobName = getString(R.string.app_name) + " Invoice Document";

                // Create a PrintDocumentAdapter
                PrintDocumentAdapter printAdapter = new MyPrintDocumentAdapter(invoiceView);

                // Start the print job
                printManager.print(jobName, printAdapter, new PrintAttributes.Builder().build());
            }
        }









