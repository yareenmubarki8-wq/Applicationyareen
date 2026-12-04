package y.mubarki.applicationyareen.ViewPkg;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Calendar;
import java.util.Locale;

import y.mubarki.applicationyareen.R;

public class AddTaskActivity extends AppCompatActivity {

    private EditText etBudget, etNumDays, etNumTravelers, etTravelDate;
    private AutoCompleteTextView spCurrency;
    private CheckBox cbRelaxation, cbAdventure, cbCulture, cbFood;
    private Button btnSavePreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_task);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // View Bindings
        etBudget = findViewById(R.id.etBudget);
        spCurrency = findViewById(R.id.spCurrency);
        etNumDays = findViewById(R.id.etNumDays);
        etNumTravelers = findViewById(R.id.etNumTravelers);
        etTravelDate = findViewById(R.id.etTravelDate);
        cbRelaxation = findViewById(R.id.cbRelaxation);
        cbAdventure = findViewById(R.id.cbAdventure);
        cbCulture = findViewById(R.id.cbCulture);
        cbFood = findViewById(R.id.cbFood);
        btnSavePreferences = findViewById(R.id.btnSavePreferences);

        // Setup Currency Dropdown Adapter
        String[] currencies = new String[]{"USD ($)", "EUR (€)", "SAR (ر.س)", "AED (د.إ)", "JOD (د.أ)"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_dropdown_item_1line, currencies);
        if (spCurrency != null) {
            spCurrency.setAdapter(adapter);
        }

        // Calendar DatePicker Dialog for Travel Date
        if (etTravelDate != null) {
            etTravelDate.setOnClickListener(v -> showDatePicker());
        }

        // Save Preferences Button Click
        if (btnSavePreferences != null) {
            btnSavePreferences.setOnClickListener(v -> savePreferences());
        }
    }

    private void showDatePicker() {
        Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(this, (view, selectedYear, selectedMonth, selectedDay) -> {
            String selectedDate = String.format(Locale.getDefault(), "%04d-%02d-%02d", selectedYear, selectedMonth + 1, selectedDay);
            etTravelDate.setText(selectedDate);
        }, year, month, day);

        datePickerDialog.show();
    }

    private void savePreferences() {
        String budget = etBudget.getText().toString().trim();
        String currency = spCurrency.getText().toString().trim();
        String days = etNumDays.getText().toString().trim();
        String travelers = etNumTravelers.getText().toString().trim();
        String travelDate = etTravelDate.getText().toString().trim();

        if (budget.isEmpty()) {
            etBudget.setError("الميزانية مطلوب");
            etBudget.requestFocus();
            return;
        }
        if (days.isEmpty()) {
            etNumDays.setError("عدد الأيام مطلوب");
            etNumDays.requestFocus();
            return;
        }
        if (travelers.isEmpty()) {
            etNumTravelers.setError("عدد المسافرين مطلوب");
            etNumTravelers.requestFocus();
            return;
        }
        if (travelDate.isEmpty()) {
            Toast.makeText(this, "يرجى تحديد موعد السفر", Toast.LENGTH_SHORT).show();
            return;
        }

        StringBuilder interests = new StringBuilder();
        if (cbRelaxation != null && cbRelaxation.isChecked()) interests.append("استرخاء ");
        if (cbAdventure != null && cbAdventure.isChecked()) interests.append("مغامرة ");
        if (cbCulture != null && cbCulture.isChecked()) interests.append("ثقافة ");
        if (cbFood != null && cbFood.isChecked()) interests.append("طعام ");

        String message = "تم حفظ تفضيلات السفر بنجاح!\nالميزانية: " + budget + " " + currency + "\nالأيام: " + days + " | المسافرين: " + travelers;
        Toast.makeText(this, message, Toast.LENGTH_LONG).show();

        finish();
    }
}
