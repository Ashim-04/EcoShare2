package com.ecoshare.adapters;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.ecoshare.R;
import com.ecoshare.activities.ItemDetailsActivity;
import com.ecoshare.models.Item;

import java.util.ArrayList;
import java.util.List;

public class ItemAdapter extends RecyclerView.Adapter<ItemAdapter.ItemVH> {
    private final List<Item> items = new ArrayList<>();
    private final Context context;

    public ItemAdapter(Context context) {
        this.context = context;
    }

    public void setItems(List<Item> newItems) {
        items.clear();
        items.addAll(newItems);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ItemVH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.row_item, parent, false);
        return new ItemVH(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ItemVH holder, int position) {
        Item item = items.get(position);
        holder.title.setText(item.getTitle());
        holder.category.setText(item.getCategory() + " • " + item.getMode());
        Glide.with(context).load(item.getImageUrl()).placeholder(android.R.drawable.ic_menu_gallery).into(holder.image);
        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, ItemDetailsActivity.class);
            intent.putExtra("itemId", item.getId());
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() { return items.size(); }

    static class ItemVH extends RecyclerView.ViewHolder {
        TextView title, category;
        ImageView image;
        ItemVH(@NonNull View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.tvItemTitle);
            category = itemView.findViewById(R.id.tvItemCategory);
            image = itemView.findViewById(R.id.ivItem);
        }
    }
}
