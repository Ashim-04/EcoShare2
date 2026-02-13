package com.ecoshare.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Spinner;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.ecoshare.R;
import com.ecoshare.adapters.ItemAdapter;
import com.ecoshare.models.Item;
import com.ecoshare.utils.FirebaseManager;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

public class HomeActivity extends AppCompatActivity {
    private final List<Item> allItems = new ArrayList<>();
    private ItemAdapter adapter;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        RecyclerView recycler = findViewById(R.id.rvFeed);
        Spinner spinner = findViewById(R.id.spinnerCategory);
        FloatingActionButton fab = findViewById(R.id.fabAdd);

        adapter = new ItemAdapter(this);
        recycler.setLayoutManager(new LinearLayoutManager(this));
        recycler.setAdapter(adapter);

        String[] categories = {"All", "Electronics", "Clothing", "Books", "Home"};
        spinner.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, categories));
        spinner.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(android.widget.AdapterView<?> parent, android.view.View view, int position, long id) {
                filter(categories[position]);
            }

            @Override
            public void onNothingSelected(android.widget.AdapterView<?> parent) { }
        });

        fab.setOnClickListener(v -> startActivity(new Intent(this, AddItemActivity.class)));
        findViewById(R.id.btnProfile).setOnClickListener(v -> startActivity(new Intent(this, ProfileActivity.class)));
        findViewById(R.id.btnLeaderboard).setOnClickListener(v -> startActivity(new Intent(this, LeaderboardActivity.class)));
        findViewById(R.id.btnImpact).setOnClickListener(v -> startActivity(new Intent(this, EcoImpactActivity.class)));
        findViewById(R.id.btnNotifications).setOnClickListener(v -> startActivity(new Intent(this, NotificationsActivity.class)));
        findViewById(R.id.btnSettings).setOnClickListener(v -> startActivity(new Intent(this, SettingsActivity.class)));

        loadItems();
    }

    private void loadItems() {
        FirebaseManager.items().addSnapshotListener((value, error) -> {
            if (value == null) return;
            allItems.clear();
            for (var doc : value.getDocuments()) {
                Item item = doc.toObject(Item.class);
                if (item != null) {
                    item.setId(doc.getId());
                    allItems.add(item);
                }
            }
            adapter.setItems(allItems);
        });
    }

    private void filter(String category) {
        if ("All".equals(category)) {
            adapter.setItems(allItems);
            return;
        }
        List<Item> filtered = new ArrayList<>();
        for (Item item : allItems) {
            if (category.equalsIgnoreCase(item.getCategory())) filtered.add(item);
        }
        adapter.setItems(filtered);
    }
}
