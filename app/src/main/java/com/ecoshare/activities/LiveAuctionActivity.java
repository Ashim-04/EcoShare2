package com.ecoshare.activities;

import android.os.Bundle;
import android.os.CountDownTimer;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.ecoshare.R;
import com.ecoshare.models.Auction;
import com.ecoshare.utils.FirebaseManager;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.MutableData;
import com.google.firebase.database.Transaction;

import java.util.Locale;

public class LiveAuctionActivity extends AppCompatActivity {
    private TextView bidText, bidderText, timerText, biddersText;
    private Auction currentAuction;
    private String auctionId;
    private CountDownTimer countDownTimer;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_live_auction);

        bidText = findViewById(R.id.tvCurrentBid);
        bidderText = findViewById(R.id.tvHighestBidder);
        timerText = findViewById(R.id.tvTimer);
        biddersText = findViewById(R.id.tvBiddersList);
        EditText bidInput = findViewById(R.id.etBidAmount);
        Button placeBid = findViewById(R.id.btnPlaceBid);

        String itemId = getIntent().getStringExtra("itemId");
        findAuctionForItem(itemId);

        placeBid.setOnClickListener(v -> {
            if (currentAuction == null) return;
            double amount = Double.parseDouble(bidInput.getText().toString().trim());
            submitBid(amount);
            bidInput.setText("");
        });
    }

    private void findAuctionForItem(String itemId) {
        FirebaseManager.auctions().orderByChild("itemID").equalTo(itemId)
                .addValueEventListener(new com.google.firebase.database.ValueEventListener() {
                    @Override
                    public void onDataChange(DataSnapshot snapshot) {
                        for (DataSnapshot child : snapshot.getChildren()) {
                            auctionId = child.getKey();
                            currentAuction = child.getValue(Auction.class);
                            renderAuction();
                            startTimer();
                            return;
                        }
                    }

                    @Override
                    public void onCancelled(com.google.firebase.database.DatabaseError error) { }
                });
    }

    private void renderAuction() {
        if (currentAuction == null) return;
        bidText.setText("Current Bid: $" + currentAuction.getCurrentBid());
        bidderText.setText("Highest Bidder: " + (currentAuction.getCurrentBidderID() == null ? "None" : currentAuction.getCurrentBidderID()));
        biddersText.setText("Bidders: " + currentAuction.getBidders().toString());
    }

    private void startTimer() {
        if (currentAuction == null) return;
        if (countDownTimer != null) countDownTimer.cancel();
        long millis = currentAuction.getEndTime() - System.currentTimeMillis();
        if (millis < 0) {
            completeAuction();
            return;
        }
        countDownTimer = new CountDownTimer(millis, 1000) {
            @Override
            public void onTick(long ms) {
                long sec = ms / 1000;
                timerText.setText(String.format(Locale.getDefault(), "%02d:%02d", sec / 60, sec % 60));
            }

            @Override
            public void onFinish() {
                completeAuction();
            }
        }.start();
    }

    private void submitBid(double amount) {
        FirebaseManager.auctions().child(auctionId).runTransaction(new Transaction.Handler() {
            @Override
            public Transaction.Result doTransaction(MutableData currentData) {
                Auction auction = currentData.getValue(Auction.class);
                if (auction == null || !auction.isActive() || amount <= auction.getCurrentBid()) {
                    return Transaction.abort();
                }
                String uid = FirebaseManager.user().getUid();
                auction.setCurrentBid(amount);
                auction.setCurrentBidderID(uid);
                auction.getBidders().put(uid, amount);
                currentData.setValue(auction);
                return Transaction.success(currentData);
            }

            @Override
            public void onComplete(com.google.firebase.database.DatabaseError error, boolean committed, DataSnapshot currentData) {
                if (!committed) Toast.makeText(LiveAuctionActivity.this, "Bid must be higher than current bid.", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void completeAuction() {
        if (currentAuction == null || !currentAuction.isActive()) return;
        currentAuction.setActive(false);
        FirebaseManager.auctions().child(auctionId).setValue(currentAuction);
        String message = currentAuction.getCurrentBidderID() == null
                ? "Auction ended with no bids."
                : "Winner: " + currentAuction.getCurrentBidderID() + " with $" + currentAuction.getCurrentBid();
        timerText.setText(message);
    }
}
