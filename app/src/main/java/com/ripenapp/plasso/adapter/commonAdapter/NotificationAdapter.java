package com.ripenapp.plasso.adapter.commonAdapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.ripenapp.plasso.R;
import com.ripenapp.plasso.modelClass.notification.buyer.BuyerNotificationList;

import java.util.List;

public class NotificationAdapter extends RecyclerView.Adapter<NotificationAdapter.ViewNotification> {
    private Context context;
    private List<BuyerNotificationList> list;
    public NotificationAdapter(Context context, List<BuyerNotificationList> list) {
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public ViewNotification onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.notification_card,parent,false);
        return new ViewNotification(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewNotification holder, int position) {
        holder.notification.setText(list.get(position).getMessage());
        holder.time.setText(list.get(position).getTime());
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public class ViewNotification extends RecyclerView.ViewHolder {
        TextView notification,time;
        View line;
        public ViewNotification(@NonNull View itemView) {
            super(itemView);
            notification = itemView.findViewById(R.id.notificationMessage);
            time = itemView.findViewById(R.id.time);
            line = itemView.findViewById(R.id.line);

            if (getAdapterPosition()==1)
                line.setVisibility(View.GONE);
            else
                line.setVisibility(View.VISIBLE);
        }
    }
}
