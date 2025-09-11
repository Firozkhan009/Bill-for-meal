package edu.uga.cs.billformeal;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import java.text.DecimalFormat;

/**
 * MainActivity handles the Bill for Meal app.
 * It allows users to enter a bill amount, number of diners, and select a tip percentage.
 * The app calculates the total per-person amount including the tip.
 */
public class MainActivity extends AppCompatActivity {

    /** Input field for the total bill amount */
    private EditText billAmountInput;

    /** Input field for the number of diners */
    private EditText dinersInput;

    /** TextView to display the per-person amount */
    private TextView resultText;

    /** Button for selecting 15% tip */
    private Button tip15;

    /** Button for selecting 20% tip */
    private Button tip20;

    /** Button for selecting 25% tip */
    private Button tip25;

    /**
     * Called when the activity is first created.
     * Initializes UI elements and sets button click listeners.
     *
     * @param savedInstanceState saved state of the activity
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Connect UI elements with XML IDs
        billAmountInput = findViewById(R.id.billAmountInput);
        dinersInput = findViewById(R.id.dinersInput);
        resultText = findViewById(R.id.resultText);
        tip15 = findViewById(R.id.tip15);
        tip20 = findViewById(R.id.tip20);
        tip25 = findViewById(R.id.tip25);

        // Set button click listeners for each tip percentage
        tip15.setOnClickListener(v -> calculate(0.15));
        tip20.setOnClickListener(v -> calculate(0.20));
        tip25.setOnClickListener(v -> calculate(0.25));
    }

    /**
     * Calculates the total bill including tip and divides it per person.
     * Displays the result in the TextView.
     *
     * @param tipPercent the tip percentage to apply (0.15, 0.20, 0.25)
     */
    private void calculate(double tipPercent) {
        String billStr = billAmountInput.getText().toString();
        String dinersStr = dinersInput.getText().toString();

        // Check if bill input is empty
        if (billStr.isEmpty()) {
            Toast.makeText(this, "Enter bill amount", Toast.LENGTH_SHORT).show();
            return;
        }

        // Parse inputs
        double bill = Double.parseDouble(billStr);
        int diners = dinersStr.isEmpty() ? 1 : Integer.parseInt(dinersStr);

        // Ensure positive values
        if (bill <= 0 || diners <= 0) {
            Toast.makeText(this, "Values must be positive", Toast.LENGTH_SHORT).show();
            return;
        }

        // Calculate total and per-person amount
        double total = bill + (bill * tipPercent);
        double perPerson = total / diners;

        // Format to 2 decimal places and display
        DecimalFormat df = new DecimalFormat("0.00");
        resultText.setText("Per person: $" + df.format(perPerson));
        resultText.setVisibility(View.VISIBLE);
    }
}
