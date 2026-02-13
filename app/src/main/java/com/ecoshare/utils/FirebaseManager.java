package com.ecoshare.utils;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;

public class FirebaseManager {
    private static final FirebaseAuth auth = FirebaseAuth.getInstance();
    private static final FirebaseFirestore firestore = FirebaseFirestore.getInstance();
    private static final FirebaseDatabase realtimeDatabase = FirebaseDatabase.getInstance();
    private static final FirebaseStorage storage = FirebaseStorage.getInstance();

    public static FirebaseAuth auth() { return auth; }
    public static FirebaseUser user() { return auth.getCurrentUser(); }
    public static FirebaseFirestore firestore() { return firestore; }
    public static CollectionReference users() { return firestore.collection("users"); }
    public static CollectionReference items() { return firestore.collection("items"); }
    public static CollectionReference notifications() { return firestore.collection("notifications"); }
    public static CollectionReference chats() { return firestore.collection("chats"); }
    public static DatabaseReference auctions() { return realtimeDatabase.getReference("auctions"); }
    public static StorageReference itemImages() { return storage.getReference("item_images"); }
}
