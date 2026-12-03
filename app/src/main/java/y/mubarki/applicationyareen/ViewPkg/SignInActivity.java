package y.mubarki.applicationyareen.ViewPkg;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;

import y.mubarki.applicationyareen.Model.AppDatabase;
import y.mubarki.applicationyareen.Model.MyUserTable.MyUser;
import y.mubarki.applicationyareen.Model.MyUserTable.MyUserQuery;
import y.mubarki.applicationyareen.R;
import y.mubarki.applicationyareen.viewmodel.UserViewModel;

public class SignInActivity extends AppCompatActivity {

    private EditText etEmail, etPassword;
    private Button btnSignIn, btnGoogleSignIn, btnAppleSignIn;
    private CheckBox cbRememberMe;
    private TextView tvForgotPassword;
    private MyUserQuery userQuery;
    private UserViewModel userViewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_signin);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        AppDatabase db = AppDatabase.getDB(getApplicationContext());
        userQuery = db.getMyUserQuery();

        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        btnSignIn = findViewById(R.id.btnSignIn);
        cbRememberMe = findViewById(R.id.cbRememberMe);
        tvForgotPassword = findViewById(R.id.tvForgotPassword);
        btnGoogleSignIn = findViewById(R.id.btnGoogleSignIn);
        btnAppleSignIn = findViewById(R.id.btnAppleSignIn);

        btnSignIn.setOnClickListener(v -> {
              signInUser();
        });

        tvForgotPassword.setOnClickListener(v -> {
            Toast.makeText(this, "Proceeding to reset password..", Toast.LENGTH_SHORT).show();
        });

        btnGoogleSignIn.setOnClickListener(v -> {
            Toast.makeText(this, "جاري تسجيل الدخول بواسطة Google...", Toast.LENGTH_SHORT).show();
        });

        btnAppleSignIn.setOnClickListener(v -> {
            Toast.makeText(this, "جاري تسجيل الدخول بواسطة Apple...", Toast.LENGTH_SHORT).show();
        });
    }
    private void signInUser() {
        // 1. جلب المدخلات من الحقول
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();
        if (email.isEmpty()){
            etEmail.setError("Email is requierd");
            etEmail.requestFocus();
            return;
        }
        if (password.isEmpty()){

            etPassword.setError("password is required");
            etPassword.requestFocus();
        }
     else {
Intent intent= new Intent(SignInActivity.this , YourTaskActivity.class);
  startActivity(intent);
  finish();
    }
}}

