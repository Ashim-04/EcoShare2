package com.ecoshare.activities;

import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.ecoshare.R;
import com.ecoshare.adapters.LeaderboardAdapter;
import com.ecoshare.models.User;
import com.ecoshare.utils.FirebaseManager;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class LeaderboardActivity extends AppCompatActivity {
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_leaderboard);

        RecyclerView recyclerView = findViewById(R.id.rvLeaderboard);
        LeaderboardAdapter adapter = new LeaderboardAdapter();
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        FirebaseManager.users().get().addOnSuccessListener(snapshot -> {
            List<User> users = new ArrayList<>();
            for (var doc : snapshot.getDocuments()) {
                User user = doc.toObject(User.class);
                if (user != null) users.add(user);
            }
            users.sort(Comparator.comparingInt(User::getItemsDonated).reversed());
            adapter.setUsers(users);
        });
    }
}
