package com.ripenapp.plasso.adapter.commonAdapter;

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
import com.ripenapp.plasso.modelClass.faqs.response.FaqResponseDataList;

import java.util.List;

public class FaqAdapter extends RecyclerView.Adapter<FaqAdapter.ViewHolderFaq> {
    private Context context;
    private List<FaqResponseDataList> list;
    private boolean isClicked;

    public FaqAdapter(Context context, List<FaqResponseDataList> list) {
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public ViewHolderFaq onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.faq_card, parent, false);
        return new ViewHolderFaq(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolderFaq holder, int position) {
        holder.question.setText(list.get(position).getQuestion());
        holder.answer.setText(list.get(position).getAnswer());
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public void update(List<FaqResponseDataList> list) {
        this.list = list;
        notifyDataSetChanged();
    }

    public class ViewHolderFaq extends RecyclerView.ViewHolder {
        RelativeLayout questionLayout;
        TextView question, answer;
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
                if (!isClicked) {
                    line.setVisibility(View.VISIBLE);
                    arrow.setImageResource(R.mipmap.up);
                    answer.setVisibility(View.VISIBLE);
                    isClicked = true;
                } else {
                    line.setVisibility(View.GONE);
                    arrow.setImageResource(R.mipmap.down);
                    answer.setVisibility(View.GONE);
                    isClicked = false;
                }
            });
        }
    }
}
