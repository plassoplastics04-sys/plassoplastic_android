package com.ripenapp.plasso.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.ripenapp.plasso.R;
import com.ripenapp.plasso.activity.ChatActivity;

public class ChatAdapter extends RecyclerView.Adapter<ChatAdapter.ViewHolderChat> {
    private Context context;
    public ChatAdapter(Context context) {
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

    }

    @Override
    public int getItemCount() {
        return 5;
    }

    public class ViewHolderChat extends RecyclerView.ViewHolder {
        public ViewHolderChat(@NonNull View itemView) {
            super(itemView);
        }
    }
}
