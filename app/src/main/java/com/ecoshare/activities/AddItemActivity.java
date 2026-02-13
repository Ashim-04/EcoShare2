package com.ecoshare.activities;

import android.net.Uri;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.ecoshare.R;
import com.ecoshare.models.Auction;
import com.ecoshare.models.Item;
import com.ecoshare.utils.FirebaseManager;
import com.google.firebase.storage.StorageReference;

import java.util.UUID;

public class AddItemActivity extends AppCompatActivity {
    private Uri selectedImageUri;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_item);

        EditText title = findViewById(R.id.etTitle);
        EditText desc = findViewById(R.id.etDescription);
        Spinner category = findViewById(R.id.spinnerCategory);
        Spinner mode = findViewById(R.id.spinnerMode);
        EditText startPrice = findViewById(R.id.etStartPrice);
        EditText durationMinutes = findViewById(R.id.etDurationMinutes);
        Button publish = findViewById(R.id.btnPublish);

        category.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item,
                new String[]{"Electronics", "Clothing", "Books", "Home"}));
        mode.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item,
                new String[]{"donate", "exchange", "auction"}));

        selectedImageUri = Uri.parse("android.resource://" + getPackageName() + "/" + android.R.drawable.ic_menu_gallery);

        publish.setOnClickListener(v -> {
            String modeValue = mode.getSelectedItem().toString();
            uploadItem(title.getText().toString(), desc.getText().toString(), category.getSelectedItem().toString(), modeValue,
                    startPrice.getText().toString(), durationMinutes.getText().toString());
        });
    }

    private void uploadItem(String title, String desc, String category, String mode, String startPrice, String durationMinutes) {
        String imageId = UUID.randomUUID().toString();
        StorageReference ref = FirebaseManager.itemImages().child(imageId + ".jpg");
        ref.putFile(selectedImageUri).continueWithTask(task -> ref.getDownloadUrl()).addOnSuccessListener(uri -> {
            Item item = new Item();
            item.setOwnerId(FirebaseManager.user().getUid());
            item.setTitle(title);
            item.setDescription(desc);
            item.setCategory(category);
            item.setMode(mode);
            item.setImageUrl(uri.toString());
            item.setCreatedAt(System.currentTimeMillis());

            FirebaseManager.items().add(item).addOnSuccessListener(docRef -> {
                if ("auction".equals(mode)) {
                    createAuction(docRef.getId(), startPrice, durationMinutes);
                }
                finish();
            });
        }).addOnFailureListener(e -> Toast.makeText(this, e.getMessage(), Toast.LENGTH_LONG).show());
    }

    private void createAuction(String itemId, String startPrice, String durationMinutes) {
        Auction auction = new Auction();
        auction.setAuctionID(FirebaseManager.auctions().push().getKey());
        auction.setItemID(itemId);
        auction.setStartPrice(Double.parseDouble(startPrice.isEmpty() ? "1" : startPrice));
        auction.setCurrentBid(auction.getStartPrice());
        auction.setStartTime(System.currentTimeMillis());
        long minutes = Long.parseLong(durationMinutes.isEmpty() ? "60" : durationMinutes);
        auction.setEndTime(System.currentTimeMillis() + (minutes * 60_000));
        auction.setActive(true);
        FirebaseManager.auctions().child(auction.getAuctionID()).setValue(auction);
    }
}
