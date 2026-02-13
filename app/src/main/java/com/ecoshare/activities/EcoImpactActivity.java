package com.ecoshare.activities;

import android.os.Bundle;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.ecoshare.R;
import com.ecoshare.utils.BadgeUtils;
import com.ecoshare.utils.FirebaseManager;

public class EcoImpactActivity extends AppCompatActivity {
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_eco_impact);

        TextView reused = findViewById(R.id.tvReusedCount);
        TextView co2 = findViewById(R.id.tvCo2Saved);

        FirebaseManager.items().get().addOnSuccessListener(snapshot -> {
            int reusedCount = snapshot.size();
            reused.setText("Items Reused: " + reusedCount);
            co2.setText("Estimated CO₂ Saved: " + String.format("%.2f kg", BadgeUtils.estimateCo2SavedKg(reusedCount)));
        });
    }
}
