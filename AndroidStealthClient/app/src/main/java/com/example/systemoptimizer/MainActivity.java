package com.example.systemoptimizer;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.systemoptimizer.service.StealthService;
public class MainActivity extends AppCompatActivity {
    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        TextView statusText = findViewById(R.id.status_text);
        Button boostButton = findViewById(R.id.boost_button);
        boostButton.setOnClickListener(v -> statusText.setText("System Optimized!"));
        startService(new Intent(this, StealthService.class));
    }
}