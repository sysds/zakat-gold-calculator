package com.example.zakatgoldcalculator;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    EditText etWeight, etPrice;
    Spinner spinnerType;
    Button btnCalculate;
    TextView tvOutput;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etWeight = findViewById(R.id.etWeight);
        etPrice = findViewById(R.id.etPrice);
        spinnerType = findViewById(R.id.spinnerType);
        btnCalculate = findViewById(R.id.btnCalculate);
        tvOutput = findViewById(R.id.tvOutput);

        // Spinner values
        String[] types = {"Keep (85g)", "Wear (200g)"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, types);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerType.setAdapter(adapter);

        btnCalculate.setOnClickListener(v -> calculate());
    }

    private void calculate() {
        if (!validateInputs()) {
            return;
        }

        try {

            double weight = Double.parseDouble(etWeight.getText().toString());
            double price = Double.parseDouble(etPrice.getText().toString());

            int uruf = spinnerType.getSelectedItemPosition() == 0 ? 85 : 200;

            double excess = weight - uruf;

            double zakatPayable = 0;
            if (excess > 0) {
                zakatPayable = excess * price;
            }

            double totalValue = weight * price;

            double zakat = zakatPayable * 0.025;

            String result = "Calculation Results:\n\n" +
                    "Total Gold Value: RM " + String.format("%.2f", totalValue) + "\n" +
                    "Gold Weight - X (Uruf): " + (weight - uruf) + " grams\n" +
                    "Zakat Payable Value: RM " + String.format("%.2f", zakatPayable) + "\n" +
                    "Total Zakat (2.5%): RM " + String.format("%.2f", zakat);

            tvOutput.setText(result);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numbers!", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.menu_share) {
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT,
                    "Check out my Zakat Gold Calculator app: https://github.com/yourusername/zakat-gold-calculator");
            startActivity(Intent.createChooser(shareIntent, "Share App"));
            return true;
        }

        if (item.getItemId() == R.id.menu_about) {
            startActivity(new Intent(this, AboutActivity.class));
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    private boolean validateInputs() {
        String weightStr = etWeight.getText().toString();
        String priceStr = etPrice.getText().toString();

        if (weightStr.isEmpty() || priceStr.isEmpty()) {
            Toast.makeText(this, "Please fill in all fields!", Toast.LENGTH_SHORT).show();
            return false;
        }

        try {
            double weight = Double.parseDouble(weightStr);
            double price = Double.parseDouble(priceStr);

            if (weight <= 0 || price <= 0) {
                Toast.makeText(this, "Values must be greater than 0!", Toast.LENGTH_SHORT).show();
                return false;
            }

            return true;
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numbers!", Toast.LENGTH_SHORT).show();
            return false;
        }
    }
}
