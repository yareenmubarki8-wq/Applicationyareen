package y.mubarki.applicationyareen.ViewPkg;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import y.mubarki.applicationyareen.R;

public class YourTaskActivity extends AppCompatActivity {

    private TextView tvWelcomeUser;
    private Button btnAddNewTask2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_yourtask);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        tvWelcomeUser = findViewById(R.id.tvWelcomeUser);
        btnAddNewTask2 = findViewById(R.id.btnAddNewTask2);

        // Retrieve user name passed from SignUpActivity or SignInActivity
        String userName = getIntent().getStringExtra("userName");
        if (userName != null && !userName.isEmpty()) {
            tvWelcomeUser.setText("Welcome, " + userName + "!");
        }

        // Plan Your Travel Button
        if (btnAddNewTask2 != null) {
            btnAddNewTask2.setOnClickListener(v -> {
                Intent intent = new Intent(YourTaskActivity.this, YourTravelActivity.class);
                startActivity(intent);
            });
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.itmsSettings) {
            Intent intent = new Intent(YourTaskActivity.this, SettingsActivity.class);
            startActivity(intent);
            return true;
        } else if (id == R.id.itmsSignout) {
            Toast.makeText(this, "Logged out successfully", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(YourTaskActivity.this, SignInActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
            return true;
        } else if (id == R.id.itmsHistory) {
            Intent intent = new Intent(YourTaskActivity.this, HistoryActivity.class);
            startActivity(intent);
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}



