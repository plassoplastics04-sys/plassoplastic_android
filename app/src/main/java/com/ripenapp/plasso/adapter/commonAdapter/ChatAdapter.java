package com.ripenapp.plasso.adapter.commonAdapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.ripenapp.plasso.R;
import com.ripenapp.plasso.modelClass.buyerChatDetails.response.BuyerChatResponseData;
import com.ripenapp.plasso.modelClass.chatDetails.response.ChatDetailResponseData;
import com.ripenapp.plasso.preferences.PrefEntity;
import com.ripenapp.plasso.preferences.Preferences;

import java.util.List;

public class ChatAdapter extends RecyclerView.Adapter<ChatAdapter.ViewHolderChat> {
    private Context context;
    private List<ChatDetailResponseData> list;
    private List<BuyerChatResponseData> buyerList;
    public ChatAdapter(Context context, List<BuyerChatResponseData> buyerChat, List<ChatDetailResponseData> sellerChat) {
        this.list = sellerChat;
        this.buyerList = buyerChat;
        this.context = context;
    }


    @NonNull
    @Override
    public ViewHolderChat onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.chat_card,parent,false);
        return new ChatAdapter.ViewHolderChat(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolderChat holder, int position) {
        if (Preferences.getStringPreference(context, PrefEntity.LOGIN_AS).equals("1")) {
            ChatDetailResponseData current = list.get(position);
            if (list.size() > 0) {
                if (current.getIsSender() == 0 && current.getMessage() != null && !current.getMessage().trim().isEmpty()) {
                    holder.admin.setVisibility(View.VISIBLE);
                    holder.receiverMessage.setText(current.getMessage());
                    holder.receiverTime.setText(current.getTime());
                } else {
                    holder.admin.setVisibility(View.GONE);
                }
                if (current.getIsSender() == 1 && current.getMessage() != null && !current.getMessage().trim().isEmpty()) {
                    holder.user.setVisibility(View.VISIBLE);
                    holder.senderMessage.setText(current.getMessage());
                    holder.senderTime.setText(current.getTime());
                } else {
                    holder.user.setVisibility(View.GONE);
                }
            }
        }
        else if (Preferences.getStringPreference(context, PrefEntity.LOGIN_AS).equals("2")){
            BuyerChatResponseData current = buyerList.get(position);
            if (buyerList.size() > 0) {
                if (current.getIsSender() == 0) {
                    holder.admin.setVisibility(View.VISIBLE);
                    holder.receiverMessage.setText(current.getMessage());
                    holder.receiverTime.setText(current.getTime());
                } else {
                    holder.admin.setVisibility(View.GONE);
                }
                if (current.getIsSender() == 1) {
                    holder.user.setVisibility(View.VISIBLE);
                    holder.senderMessage.setText(current.getMessage());
                    holder.senderTime.setText(current.getTime());
                } else {
                    holder.user.setVisibility(View.GONE);
                }
            }
        }
    }

    @Override
    public int getItemCount() {
        int size=0;
        if (Preferences.getStringPreference(context,PrefEntity.LOGIN_AS).equals("1"))
            size = list.size();
        else if (Preferences.getStringPreference(context,PrefEntity.LOGIN_AS).equals("2"))
            size = buyerList.size();
        return size;
    }

    @Override
    public int getItemViewType(int position) {
        return super.getItemViewType(position);
    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    public class ViewHolderChat extends RecyclerView.ViewHolder {
        RelativeLayout senderLayout, receiverLayout,admin,user;
        TextView senderMessage, receiverMessage,senderTime, receiverTime;
        public ViewHolderChat(@NonNull View itemView) {
            super(itemView);
            senderLayout = itemView.findViewById(R.id.senderLayout);
            senderTime = itemView.findViewById(R.id.senderTime);
            senderMessage = itemView.findViewById(R.id.senderMessage);
            receiverLayout = itemView.findViewById(R.id.receiverLayout);
            receiverMessage = itemView.findViewById(R.id.recieverMessage);
            receiverTime = itemView.findViewById(R.id.receiverTime);
            admin =itemView.findViewById(R.id.adminLayout);
            user = itemView.findViewById(R.id.userLayout);
        }
    }
}
