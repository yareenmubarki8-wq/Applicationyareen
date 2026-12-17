package y.mubarki.applicationyareen.ViewPkg;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.datepicker.MaterialDatePicker;
import com.google.android.material.textfield.TextInputLayout;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

import y.mubarki.applicationyareen.Model.AppDatabase;
import y.mubarki.applicationyareen.Model.mytasksTable.MyTask;
import y.mubarki.applicationyareen.R;

public class YourTravelActivity extends AppCompatActivity {

    private EditText etBudget, etNumDays, etNumTravelers, etTravelDate;
    private TextInputLayout tilTravelDate;
    private AutoCompleteTextView spCurrency;
    private CheckBox cbRelaxation, cbAdventure, cbCulture, cbFood;
    private Button btnSavePreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_your_travel);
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
        tilTravelDate = findViewById(R.id.tilTravelDate);
        cbRelaxation = findViewById(R.id.cbRelaxation);
        cbAdventure = findViewById(R.id.cbAdventure);
        cbCulture = findViewById(R.id.cbCulture);
        cbFood = findViewById(R.id.cbFood);
        btnSavePreferences = findViewById(R.id.btnSavePreferences);

        // Setup Comprehensive World Currencies List Adapter
        String[] currencies = new String[]{
                "USD ($) - دولار أمريكي",
                "EUR (€) - يورو أوروبي",
                "SAR (ر.س) - ريال سعودي",
                "AED (د.إ) - درهم إماراتي",
                "KWD (د.ك) - دينار كويتي",
                "QAR (ر.ق) - ريال قطري",
                "BHD (د.ب) - دينار بحريني",
                "OMR (ر.ع) - ريال عماني",
                "JOD (د.أ) - دينار أردني",
                "EGP (ج.م) - جنيه مصري",
                "GBP (£) - جنيه إسترليني",
                "CAD ($) - دولار كندي",
                "AUD ($) - دولار أسترالي",
                "CHF (CHF) - فرنك سويسري",
                "JPY (¥) - ين ياباني",
                "CNY (¥) - يوان صيني",
                "INR (₹) - روبية هندية",
                "TRY (₺) - ليرة تركية",
                "MAD (د.م) - درهم مغربي",
                "TND (د.ت) - دينار تونسي",
                "DZD (د.ج) - دينار جزائري",
                "IQD (ع.د) - دينار عراقي",
                "LBP (ل.ل) - ليرة لبنانية",
                "LYD (د.ل) - دينار ليبي",
                "SDG (ج.س) - جنيه سوداني",
                "YER (ر.ي) - ريال يمني",
                "SGD ($) - دولار سنغافوري",
                "NZD ($) - دولار نيوزيلندي",
                "KRW (₩) - وون كوري جنوبي",
                "THB (฿) - بات تايلاندي",
                "MYR (RM) - رينغيت ماليزي",
                "IDR (Rp) - روبية إندونيسية",
                "BRL (R$) - ريال البرازيل",
                "MXN ($) - بيزو مكسيكي",
                "ZAR (R) - راند جنوب أفريقي"
        };
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_dropdown_item_1line, currencies);
        if (spCurrency != null) {
            spCurrency.setAdapter(adapter);
        }

        // Trigger Calendar DatePicker when tapping the text field or calendar icon
        if (etTravelDate != null) {
            etTravelDate.setOnClickListener(v -> showMaterialDatePicker());
        }
        if (tilTravelDate != null) {
            tilTravelDate.setEndIconOnClickListener(v -> showMaterialDatePicker());
        }

        // Save Preferences Button Click
        if (btnSavePreferences != null) {
            btnSavePreferences.setOnClickListener(v -> savePreferences());
        }

        // Setup Theme-Styled Bottom Navigation Listener
        BottomNavigationView bottomNavigationView = findViewById(R.id.bottom_navigation);
        if (bottomNavigationView != null) {
            bottomNavigationView.setSelectedItemId(R.id.nav_dashboard);
            bottomNavigationView.setOnItemSelectedListener(item -> {
                int itemId = item.getItemId();
                if (itemId == R.id.nav_home) {
                    Intent intent = new Intent(YourTravelActivity.this, YourTaskActivity.class);
                    startActivity(intent);
                    finish();
                    return true;
                } else if (itemId == R.id.nav_dashboard) {
                    return true;
                } else if (itemId == R.id.nav_settings) {
                    Intent intent = new Intent(YourTravelActivity.this, SettingsActivity.class);
                    startActivity(intent);
                    return true;
                } else if (itemId == R.id.ic_favorites) {
                    Toast.makeText(YourTravelActivity.this, "Favorites", Toast.LENGTH_SHORT).show();
                    return true;
                }
                return false;
            });
        }
    }

    private void showMaterialDatePicker() {
        MaterialDatePicker<Long> datePicker = MaterialDatePicker.Builder.datePicker()
                .setTitleText("اختر تاريخ السفر")
                .setSelection(MaterialDatePicker.todayInUtcMilliseconds())
                .build();

        datePicker.addOnPositiveButtonClickListener(selection -> {
            TimeZone timeZone = TimeZone.getDefault();
            long offset = timeZone.getOffset(selection);
            Date date = new Date(selection - offset);

            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
            String formattedDate = sdf.format(date);
            if (etTravelDate != null) {
                etTravelDate.setText(formattedDate);
            }
        });

        datePicker.show(getSupportFragmentManager(), "MATERIAL_DATE_PICKER");
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.itmsSettings) {
            Intent i = new Intent(this, SettingsActivity.class);
            startActivity(i);
            return true;
        }

        if (item.getItemId() == R.id.itmsHistory) {
            Toast.makeText(this, "History", Toast.LENGTH_SHORT).show();
            Intent i = new Intent(this, HistoryActivity.class);
            startActivity(i);
            return true;
        }

        return super.onOptionsItemSelected(item);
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
            showMaterialDatePicker();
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
