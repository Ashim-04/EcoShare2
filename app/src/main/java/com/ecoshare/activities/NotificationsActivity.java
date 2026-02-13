package com.ecoshare.activities;

import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.ecoshare.R;
import com.ecoshare.adapters.NotificationAdapter;
import com.ecoshare.models.AppNotification;
import com.ecoshare.utils.FirebaseManager;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class NotificationsActivity extends AppCompatActivity {
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notifications);

        RecyclerView recyclerView = findViewById(R.id.rvNotifications);
        NotificationAdapter adapter = new NotificationAdapter();
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        FirebaseManager.notifications().whereEqualTo("userId", FirebaseManager.user().getUid()).get().addOnSuccessListener(snapshot -> {
            List<AppNotification> list = new ArrayList<>();
            for (var doc : snapshot.getDocuments()) {
                AppNotification notification = doc.toObject(AppNotification.class);
                if (notification != null) list.add(notification);
            }
            list.sort(Comparator.comparingLong(AppNotification::getTimestamp).reversed());
            adapter.setNotifications(list);
        });
    }
}
