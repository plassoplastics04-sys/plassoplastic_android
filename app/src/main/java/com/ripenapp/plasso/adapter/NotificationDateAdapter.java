package com.ripenapp.plasso.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.ripenapp.plasso.R;

public class NotificationDateAdapter extends RecyclerView.Adapter<NotificationDateAdapter.ViewDate> {
    private Context context;

    public NotificationDateAdapter(Context context) {
        this.context = context;
    }

    @NonNull
    @Override
    public ViewDate onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.notification_date_card,parent,false);
        return new ViewDate(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewDate holder, int position) {

    }

    @Override
    public int getItemCount() {
        return 4;
    }

    public class ViewDate extends RecyclerView.ViewHolder {
        TextView date;
        RecyclerView recyclerView;
        public ViewDate(@NonNull View itemView) {
            super(itemView);
            date = itemView.findViewById(R.id.recent);
            recyclerView = itemView.findViewById(R.id.notificationRecycler);

            NotificationAdapter adapter = new NotificationAdapter(context);
            recyclerView.setLayoutManager(new LinearLayoutManager(context));
            recyclerView.setAdapter(adapter);
        }
    }
}
