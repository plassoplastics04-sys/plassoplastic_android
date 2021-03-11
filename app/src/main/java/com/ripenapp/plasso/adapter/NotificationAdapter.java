package com.ripenapp.plasso.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.ripenapp.plasso.R;

public class NotificationAdapter extends RecyclerView.Adapter<NotificationAdapter.ViewNotification> {
    private Context context;
    public NotificationAdapter(Context context) {
        this.context = context;
    }

    @NonNull
    @Override
    public ViewNotification onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.notification_card,parent,false);
        return new ViewNotification(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewNotification holder, int position) {

    }

    @Override
    public int getItemCount() {
        return 2;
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
