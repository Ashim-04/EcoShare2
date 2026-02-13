package com.ecoshare.models;

import java.util.HashMap;
import java.util.Map;

public class Auction {
    private String auctionID;
    private String itemID;
    private double startPrice;
    private double currentBid;
    private String currentBidderID;
    private Map<String, Double> bidders;
    private long startTime;
    private long endTime;
    private boolean isActive;

    public Auction() {
        bidders = new HashMap<>();
    }

    public String getAuctionID() { return auctionID; }
    public void setAuctionID(String auctionID) { this.auctionID = auctionID; }
    public String getItemID() { return itemID; }
    public void setItemID(String itemID) { this.itemID = itemID; }
    public double getStartPrice() { return startPrice; }
    public void setStartPrice(double startPrice) { this.startPrice = startPrice; }
    public double getCurrentBid() { return currentBid; }
    public void setCurrentBid(double currentBid) { this.currentBid = currentBid; }
    public String getCurrentBidderID() { return currentBidderID; }
    public void setCurrentBidderID(String currentBidderID) { this.currentBidderID = currentBidderID; }
    public Map<String, Double> getBidders() { return bidders; }
    public void setBidders(Map<String, Double> bidders) { this.bidders = bidders; }
    public long getStartTime() { return startTime; }
    public void setStartTime(long startTime) { this.startTime = startTime; }
    public long getEndTime() { return endTime; }
    public void setEndTime(long endTime) { this.endTime = endTime; }
    public boolean isActive() { return isActive; }
    public void setActive(boolean active) { isActive = active; }
}
