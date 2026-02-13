package com.ecoshare.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;
import com.ecoshare.R;
import com.ecoshare.models.ChatMessage;
import com.ecoshare.models.Item;
import com.ecoshare.utils.FirebaseManager;
import com.google.android.material.textfield.TextInputEditText;

public class ItemDetailsActivity extends AppCompatActivity {
    private String itemId;
    private Item item;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_item_details);

        itemId = getIntent().getStringExtra("itemId");
        TextView title = findViewById(R.id.tvTitle);
        TextView description = findViewById(R.id.tvDescription);
        TextView category = findViewById(R.id.tvCategory);
        ImageView image = findViewById(R.id.ivDetail);
        Button openAuction = findViewById(R.id.btnOpenAuction);

        TextInputEditText chatInput = findViewById(R.id.etChatMessage);
        Button send = findViewById(R.id.btnSendMessage);

        FirebaseManager.items().document(itemId).get().addOnSuccessListener(doc -> {
            item = doc.toObject(Item.class);
            if (item == null) return;
            title.setText(item.getTitle());
            description.setText(item.getDescription());
            category.setText(item.getCategory() + " • " + item.getMode());
            Glide.with(this).load(item.getImageUrl()).into(image);
            openAuction.setEnabled("auction".equals(item.getMode()));
        });

        openAuction.setOnClickListener(v -> {
            Intent intent = new Intent(this, LiveAuctionActivity.class);
            intent.putExtra("itemId", itemId);
            startActivity(intent);
        });

        send.setOnClickListener(v -> {
            if (item == null || chatInput.getText() == null) return;
            ChatMessage chat = new ChatMessage();
            chat.setSenderId(FirebaseManager.user().getUid());
            chat.setReceiverId(item.getOwnerId());
            chat.setItemId(itemId);
            chat.setMessage(chatInput.getText().toString());
            chat.setTimestamp(System.currentTimeMillis());
            FirebaseManager.chats().add(chat);
            chatInput.setText("");
        });
    }
}
