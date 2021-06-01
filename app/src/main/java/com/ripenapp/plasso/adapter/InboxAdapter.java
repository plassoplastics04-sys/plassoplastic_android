package com.ripenapp.plasso.adapter;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.google.gson.Gson;
import com.ripenapp.plasso.R;
import com.ripenapp.plasso.activity.ChatActivity;
import com.ripenapp.plasso.modelClass.buyerInbox.BuyerInboxData;
import com.ripenapp.plasso.modelClass.sellerInboxList.InboxResponseData;
import com.ripenapp.plasso.preferences.PrefEntity;
import com.ripenapp.plasso.preferences.Preferences;
import com.ripenapp.plasso.utils.CommonUtils;

import java.util.List;

public class InboxAdapter extends RecyclerView.Adapter<InboxAdapter.ViewHolderChat> {
    private Context context;
    private List<InboxResponseData> list;
    private List<BuyerInboxData> buyerList;
    private String productId ="",type ="",productType="";

    public InboxAdapter(Context context, List<BuyerInboxData> buyerList, List<InboxResponseData> data) {
        this.context = context;
        this.list = data;
        this.buyerList = buyerList;
    }

    @NonNull
    @Override
    public ViewHolderChat onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.inbox_card,parent,false);
        return new ViewHolderChat(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolderChat holder, int position) {
        if (Preferences.getStringPreference(context, PrefEntity.LOGIN_AS).equals("1")) {
            holder.message.setText(list.get(position).getMessage());
            holder.orderId.setText(context.getString(R.string.order_id_lowercase) + " " + list.get(position).getSeller_product_id());
            holder.scrapType.setText(list.get(position).getScrap_type());
            if (list.get(position).getProduct_image().getImage() != null && !list.get(position).getProduct_image().getImage().equals(""))
                Glide.with(context).load(list.get(position).getProduct_image().getImage()).placeholder(R.mipmap.placeholder).into(holder.image);
            holder.date.setText(CommonUtils.formatDateToTodayYesterday(context, list.get(position).getMessage_date()));

        }
        else if (Preferences.getStringPreference(context, PrefEntity.LOGIN_AS).equals("2")){
            holder.message.setText(buyerList.get(position).getMessage());
            holder.orderId.setText(context.getString(R.string.order_id_lowercase) + " " + buyerList.get(position).getOrder_id());
            holder.scrapType.setText(buyerList.get(position).getScrap_type());
            if (buyerList.get(position).getProduct_image()!= null && !buyerList.get(position).getProduct_image().getImage().equals(""))
                Glide.with(context).load(buyerList.get(position).getProduct_image().getImage()).placeholder(R.mipmap.placeholder).into(holder.image);
            else if (buyerList.get(position).getOrder_image()!=null && !buyerList.get(position).getOrder_image().getImage().equals(""))
                Glide.with(context).load(buyerList.get(position).getOrder_image().getImage()).placeholder(R.mipmap.placeholder).into(holder.image);
            else
                Glide.with(context).load(R.mipmap.placeholder).into(holder.image);
            holder.date.setText(CommonUtils.formatDateToTodayYesterday(context, buyerList.get(position).getMessage_date()));
        }
    }

    @Override
    public int getItemCount() {
        int size =0;
        if (Preferences.getStringPreference(context,PrefEntity.LOGIN_AS).equals("2"))
            size = buyerList.size();
        else if (Preferences.getStringPreference(context,PrefEntity.LOGIN_AS).equals("1"))
            size = list.size();
        return size;
    }

    public void update(List<InboxResponseData> sellerList,List<BuyerInboxData> buyerList) {
        this.list = sellerList;
        this.buyerList = buyerList;
        notifyDataSetChanged();
    }

    public class ViewHolderChat extends RecyclerView.ViewHolder {
        CardView inboxCard;
        ImageView image;
        TextView scrapType,orderId,message,date;
        public ViewHolderChat(@NonNull View itemView) {
            super(itemView);
            inboxCard = itemView.findViewById(R.id.inboxCard);
            image = itemView.findViewById(R.id.image);
            scrapType = itemView.findViewById(R.id.scrapType);
            orderId = itemView.findViewById(R.id.orderNumber);
            message = itemView.findViewById(R.id.message);
            date = itemView.findViewById(R.id.date);

            inboxCard.setOnClickListener(view -> {
                Intent intent = new Intent(context, ChatActivity.class);
                if (Preferences.getStringPreference(context,PrefEntity.LOGIN_AS).equals("2")) {
                    intent.putExtra("id", buyerList.get(getAdapterPosition()).getOrder_id());
                    intent.putExtra("type", buyerList.get(getAdapterPosition()).getIsCompleted());
                    intent.putExtra("productType", buyerList.get(getAdapterPosition()).getScrap_type());
                }else if (Preferences.getStringPreference(context,PrefEntity.LOGIN_AS).equals("1")) {
                    intent.putExtra("id", list.get(getAdapterPosition()).getSeller_product_id());
                    intent.putExtra("type", list.get(getAdapterPosition()).getIsCompleted());
                    intent.putExtra("productType", list.get(getAdapterPosition()).getScrap_type());
                }
                intent.setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP | Intent.FLAG_ACTIVITY_CLEAR_TOP);
                context.startActivity(intent);
            });
        }
    }
}
