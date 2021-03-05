package com.ripenapp.plasso.adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.ripenapp.plasso.R;
import com.ripenapp.plasso.activity.ChatActivity;

public class InboxAdapter extends RecyclerView.Adapter<InboxAdapter.ViewHolderChat> {
    private Context context;

    public InboxAdapter(Context context) {
        this.context = context;
    }

    @NonNull
    @Override
    public ViewHolderChat onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.inbox_card,parent,false);
        return new ViewHolderChat(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolderChat holder, int position) {

    }

    @Override
    public int getItemCount() {
        return 5;
    }

    public class ViewHolderChat extends RecyclerView.ViewHolder {
        CardView inboxCard;

        public ViewHolderChat(@NonNull View itemView) {
            super(itemView);
            inboxCard = itemView.findViewById(R.id.inboxCard);

            inboxCard.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Intent intent = new Intent(context, ChatActivity.class);
                    context.startActivity(intent);
                }
            });
        }
    }
}
