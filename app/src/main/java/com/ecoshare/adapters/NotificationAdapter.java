package com.ecoshare.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.ecoshare.R;
import com.ecoshare.models.AppNotification;

import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class NotificationAdapter extends RecyclerView.Adapter<NotificationAdapter.VH> {
    private final List<AppNotification> notifications = new ArrayList<>();

    public void setNotifications(List<AppNotification> list) {
        notifications.clear();
        notifications.addAll(list);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.row_notification, parent, false);
        return new VH(view);
    }

    @Override
    public void onBindViewHolder(@NonNull VH holder, int position) {
        AppNotification notification = notifications.get(position);
        holder.message.setText(notification.getMessage());
        holder.type.setText(notification.getType());
        holder.time.setText(DateFormat.getDateTimeInstance().format(new Date(notification.getTimestamp())));
    }

    @Override
    public int getItemCount() { return notifications.size(); }

    static class VH extends RecyclerView.ViewHolder {
        TextView message, type, time;
        VH(@NonNull View itemView) {
            super(itemView);
            message = itemView.findViewById(R.id.tvNotificationMessage);
            type = itemView.findViewById(R.id.tvNotificationType);
            time = itemView.findViewById(R.id.tvNotificationTime);
        }
    }
}
