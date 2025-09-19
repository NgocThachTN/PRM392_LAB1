package com.example.prm;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.snackbar.Snackbar;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.instagram_loginpage);

        EditText usernameEditText = findViewById(R.id.username_input);
        EditText passwordEditText = findViewById(R.id.password_input);
        Button loginButton = findViewById(R.id.login_button);

        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String username = usernameEditText.getText().toString();
                String password = passwordEditText.getText().toString();

                if (testLogin(username, password)) {
                    // Đăng nhập thành công
                    Snackbar.make(view, "Login successful!", Snackbar.LENGTH_LONG).show();
                    setContentView(R.layout.activity_main);
                } else {
                    // Đăng nhập thất bại
                    Snackbar.make(view, "Invalid username or password.", Snackbar.LENGTH_LONG).show();
                }
            }
        });
    }

    private boolean testLogin(String username, String password) {
        // Kiểm tra thông tin đăng nhập với tài khoản "admin" và mật khẩu "123456"
        return "admin".equals(username) && "123456".equals(password);
    }
}