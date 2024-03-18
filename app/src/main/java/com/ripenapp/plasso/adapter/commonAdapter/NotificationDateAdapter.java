package com.ripenapp.plasso.adapter.commonAdapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.ripenapp.plasso.R;
import com.ripenapp.plasso.adapter.commonAdapter.NotificationAdapter;
import com.ripenapp.plasso.modelClass.notification.buyer.BuyerNotificationNotification;
import com.ripenapp.plasso.utils.CommonUtils;

import java.util.List;

public class NotificationDateAdapter extends RecyclerView.Adapter<NotificationDateAdapter.ViewDate> {
    private Context context;
    private List<BuyerNotificationNotification> dateList;
    private NotificationAdapter adapter;

    public NotificationDateAdapter(Context context, List<BuyerNotificationNotification> list) {
        this.context = context;
        this.dateList = list;
    }

    @NonNull
    @Override
    public ViewDate onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.notification_date_card,parent,false);
        return new ViewDate(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewDate holder, int position) {
        if (dateList.size()>0){
            holder.date.setText(CommonUtils.formatDateToTodayYesterday( dateList.get(position).getDate()));

            if (dateList.get(position).getList().size()>0){
                adapter = new NotificationAdapter(context,dateList.get(position).getList());
                holder.recyclerView.setLayoutManager(new LinearLayoutManager(context));
                holder.recyclerView.setAdapter(adapter);
            }
        }
    }

    @Override
    public int getItemCount() {
        return dateList.size();
    }

    public class ViewDate extends RecyclerView.ViewHolder {
        TextView date;
        RecyclerView recyclerView;
        public ViewDate(@NonNull View itemView) {
            super(itemView);
            date = itemView.findViewById(R.id.recent);
            recyclerView = itemView.findViewById(R.id.notificationRecycler);
        }
    }
}
