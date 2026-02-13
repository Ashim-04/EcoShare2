package com.ecoshare.utils;

import java.util.ArrayList;
import java.util.List;

public class BadgeUtils {
    public static List<String> badgesForDonations(int itemsDonated) {
        List<String> badges = new ArrayList<>();
        if (itemsDonated >= 1) badges.add("Starter Donor");
        if (itemsDonated >= 5) badges.add("Community Helper");
        if (itemsDonated >= 10) badges.add("Reuse Champion");
        if (itemsDonated >= 25) badges.add("Eco Hero");
        return badges;
    }

    public static double estimateCo2SavedKg(int reusedItems) {
        return reusedItems * 1.8; // Simplified estimate
    }
}
