
package com.example.labwork12and13;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    ListView listView;
    Spinner spinner;
    TextView selectedText;

    String[] fruits = {
            "Crekit",
            "Banana",
            "Mango",
            "Orange",
            "Grapes",
            "Pineapple"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize UI components
        listView = findViewById(R.id.listView);
        spinner = findViewById(R.id.spinner);
        selectedText = findViewById(R.id.selectedText);

        // Create adapter for ListView
        ArrayAdapter<String> listAdapter =
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_list_item_1,
                        fruits
                );

        // Set adapter to ListView
        listView.setAdapter(listAdapter);

        // Handle ListView item click
        listView.setOnItemClickListener(
                new AdapterView.OnItemClickListener() {
                    @Override
                    public void onItemClick(
                            AdapterView<?> parent,
                            View view,
                            int position,
                            long id) {

                        String item = fruits[position];

                        Toast.makeText(
                                MainActivity.this,
                                "Selected: " + item,
                                Toast.LENGTH_SHORT
                        ).show();
                    }
                });

        // Create adapter for Spinner
        ArrayAdapter<String> spinnerAdapter =
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_spinner_item,
                        fruits
                );

        spinnerAdapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        // Set adapter to Spinner
        spinner.setAdapter(spinnerAdapter);

        // Handle Spinner selection
        spinner.setOnItemSelectedListener(
                new AdapterView.OnItemSelectedListener() {

                    @Override
                    public void onItemSelected(
                            AdapterView<?> parent,
                            View view,
                            int position,
                            long id) {

                        String item = fruits[position];

                        selectedText.setText(
                                "Selected Fruit: " + item
                        );
                    }

                    @Override
                    public void onNothingSelected(
                            AdapterView<?> parent) {
                    }
                });
    }
}
