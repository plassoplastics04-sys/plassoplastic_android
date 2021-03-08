package com.ripenapp.plasso.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.ripenapp.plasso.R;
public class FaqAdapter extends RecyclerView.Adapter<FaqAdapter.ViewHolderFaq> {
    private Context context;
    private boolean isClicked;

    public FaqAdapter(Context context) {
        this.context = context;
    }

    @NonNull
    @Override
    public ViewHolderFaq onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.faq_card,parent,false);
        return new ViewHolderFaq(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolderFaq holder, int position) {

    }

    @Override
    public int getItemCount() {
        return 5;
    }

    public class ViewHolderFaq extends RecyclerView.ViewHolder {
        RelativeLayout questionLayout;
        TextView question,answer;
        ImageView arrow;
        View line;
        public ViewHolderFaq(@NonNull View itemView) {
            super(itemView);
            question = itemView.findViewById(R.id.questionText);
            answer = itemView.findViewById(R.id.answer);
            questionLayout = itemView.findViewById(R.id.questionLayout);
            arrow = itemView.findViewById(R.id.arrow);
            line = itemView.findViewById(R.id.view);

            questionLayout.setOnClickListener(view -> {
                if (!isClicked){
                    line.setVisibility(View.VISIBLE);
                    arrow.setImageResource(R.mipmap.up);
                    answer.setVisibility(View.VISIBLE);
                    isClicked = true;
                }else {
                    line.setVisibility(View.GONE);
                    arrow.setImageResource(R.mipmap.down);
                    answer.setVisibility(View.GONE);
                    isClicked = false;
                }
             /*   notifyDataSetChanged();*/
            });
        }
    }
}
