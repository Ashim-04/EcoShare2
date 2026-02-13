package com.ecoshare.activities;

import android.os.Bundle;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.ecoshare.R;
import com.ecoshare.models.User;
import com.ecoshare.utils.BadgeUtils;
import com.ecoshare.utils.FirebaseManager;

public class ProfileActivity extends AppCompatActivity {
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        TextView name = findViewById(R.id.tvName);
        TextView email = findViewById(R.id.tvEmail);
        TextView stats = findViewById(R.id.tvStats);
        TextView badges = findViewById(R.id.tvBadges);

        FirebaseManager.users().document(FirebaseManager.user().getUid()).get().addOnSuccessListener(doc -> {
            User user = doc.toObject(User.class);
            if (user == null) return;
            user.setBadges(BadgeUtils.badgesForDonations(user.getItemsDonated()));
            name.setText(user.getName());
            email.setText(user.getEmail());
            stats.setText("Listed: " + user.getItemsListed() + " | Donated: " + user.getItemsDonated());
            badges.setText("Badges: " + user.getBadges());
            FirebaseManager.users().document(user.getId()).update("badges", user.getBadges());
        });
    }
}
