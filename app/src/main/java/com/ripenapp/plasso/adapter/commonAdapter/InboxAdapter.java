package com.ripenapp.plasso.adapter.commonAdapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.ripenapp.plasso.R;
import com.ripenapp.plasso.activity.commonActivity.ChatActivity;
import com.ripenapp.plasso.databinding.InboxCardBinding;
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
    private String productId = "", type = "", productType = "";//120

    public InboxAdapter(Context context, List<BuyerInboxData> buyerList, List<InboxResponseData> data) {
        this.context = context;
        this.list = data;
        this.buyerList = buyerList;
    }

    @NonNull
    @Override
    public ViewHolderChat onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.inbox_card, parent, false);
        return new ViewHolderChat(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolderChat holder, int position) {
        if (Preferences.getStringPreference(context, PrefEntity.LOGIN_AS).equals("1")) {
            holder.binding.setSellerData(list.get(position));

        } else if (Preferences.getStringPreference(context, PrefEntity.LOGIN_AS).equals("2")) {
            holder.binding.setBuyerData(buyerList.get(position));
        }
    }

    @Override
    public int getItemCount() {
        int size = 0;
        if (Preferences.getStringPreference(context, PrefEntity.LOGIN_AS).equals("2"))
            size = buyerList.size();
        else if (Preferences.getStringPreference(context, PrefEntity.LOGIN_AS).equals("1"))
            size = list.size();
        return size;
    }

    public void update(List<InboxResponseData> sellerList, List<BuyerInboxData> buyerList) {
        this.list = sellerList;
        this.buyerList = buyerList;
        notifyDataSetChanged();
    }

    public class ViewHolderChat extends RecyclerView.ViewHolder {
        private InboxCardBinding binding;

        public ViewHolderChat(@NonNull View itemView) {
            super(itemView);

            binding = DataBindingUtil.bind(itemView);

            binding.inboxCard.setOnClickListener(view -> {
                Intent intent = new Intent(context, ChatActivity.class);
                if (Preferences.getStringPreference(context, PrefEntity.LOGIN_AS).equals("2")) {
                    intent.putExtra("id", buyerList.get(getAdapterPosition()).getRequest_id());
                    intent.putExtra("type", buyerList.get(getAdapterPosition()).getIsCompleted());
                    intent.putExtra("productType", buyerList.get(getAdapterPosition()).getScrap_type());
                } else if (Preferences.getStringPreference(context, PrefEntity.LOGIN_AS).equals("1")) {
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
