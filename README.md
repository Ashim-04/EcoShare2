# EcoShare (Android + Java + Firebase)

EcoShare is a clean, modern Android app for sharing unwanted items via **donation**, **exchange**, and **auction**.

## Implemented features

- Firebase Authentication login/register flow.
- Firestore user profiles (`users` collection):
  - name
  - email
  - profileImageUrl
  - itemsListed
  - itemsDonated
  - badges
- Firestore item listing (`items` collection) with Firebase Storage image upload.
- Home feed with category filter and detailed item pages.
- Full live auction flow using Realtime Database (`auctions` node):
  - `auctionID`
  - `itemID`
  - `startPrice`
  - `currentBid`
  - `currentBidderID`
  - `bidders`
  - `startTime`
  - `endTime`
  - `isActive`
- Realtime bid updates, highest bidder view, bidder list, and countdown timer.
- Automatic auction completion/winner rendering at timer end.
- Badge-based gamification (no eco-points).
- Leaderboard ranked by donated item count.
- Eco-impact dashboard with reused item count + estimated CO₂ saved.
- Notifications screen backed by Firestore `notifications` collection.
- Firebase Cloud Messaging service integration for push alerts:
  - outbid alerts
  - auction ending soon
  - auction results
  - new badge earned
  - item activity
- Optional in-app chat using Firestore `chats` collection.

## Screens included

- Splash
- Login
- Register
- Home Feed
- Item Details
- Add Item
- Live Auction
- User Profile
- Leaderboard
- Eco-impact Dashboard
- Notifications
- Settings

## Firebase data model

### Firestore collections
- `users/{userId}`
- `items/{itemId}`
- `notifications/{notificationId}`
- `chats/{chatMessageId}` (optional)

### Realtime Database node
- `auctions/{auctionID}` with fields above.

## Setup and run in Android Studio

1. Open this folder in Android Studio.
2. Create a Firebase project in Firebase Console.
3. Add an Android app with package name `com.ecoshare`.
4. Download `google-services.json` and place it in `app/google-services.json`.
5. In Firebase Console, enable:
   - Authentication (Email/Password)
   - Cloud Firestore
   - Realtime Database
   - Cloud Storage
   - Cloud Messaging
6. Set test rules during development, then lock down before production.
7. Sync Gradle and run on emulator/device.

## Suggested Firestore security rules (development only)

```txt
service cloud.firestore {
  match /databases/{database}/documents {
    match /{document=**} {
      allow read, write: if request.auth != null;
    }
  }
}
```

## Suggested Realtime Database rules (development only)

```json
{
  "rules": {
    ".read": "auth != null",
    ".write": "auth != null"
  }
}
```

## Notes

- Replace placeholder icons/layout polish with your own brand assets.
- For production:
  - add image picker permissions and runtime handling,
  - use Cloud Functions for authoritative auction finalization and FCM fan-out,
  - secure rules with ownership and validation checks.
