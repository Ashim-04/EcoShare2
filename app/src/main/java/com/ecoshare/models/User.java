package com.ecoshare.models;

import java.util.ArrayList;
import java.util.List;

public class User {
    private String id;
    private String name;
    private String email;
    private String profileImageUrl;
    private int itemsListed;
    private int itemsDonated;
    private List<String> badges;

    public User() {
        badges = new ArrayList<>();
    }

    public User(String id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.badges = new ArrayList<>();
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getProfileImageUrl() { return profileImageUrl; }
    public void setProfileImageUrl(String profileImageUrl) { this.profileImageUrl = profileImageUrl; }
    public int getItemsListed() { return itemsListed; }
    public void setItemsListed(int itemsListed) { this.itemsListed = itemsListed; }
    public int getItemsDonated() { return itemsDonated; }
    public void setItemsDonated(int itemsDonated) { this.itemsDonated = itemsDonated; }
    public List<String> getBadges() { return badges; }
    public void setBadges(List<String> badges) { this.badges = badges; }
}
