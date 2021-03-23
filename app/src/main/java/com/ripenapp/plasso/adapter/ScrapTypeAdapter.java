package com.ripenapp.plasso.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.ripenapp.plasso.R;
import com.ripenapp.plasso.activity.ScrapTypeActivity;
import com.ripenapp.plasso.modelClass.scrapType.ScrapTypeData;

import java.util.List;

public class ScrapTypeAdapter extends RecyclerView.Adapter<ScrapTypeAdapter.ViewScrapTye> {
    private List<ScrapTypeData> list;
    private Context context;
    private SelectProduct selectProduct;

    public ScrapTypeAdapter(Context context, List<ScrapTypeData> data, SelectProduct selectProduct) {
        this.context = context;
        this.list = data;
        this.selectProduct = selectProduct;
    }

    @NonNull
    @Override
    public ViewScrapTye onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.scrap_type_card,parent,false);
        return new ViewScrapTye(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewScrapTye holder, int position) {
        holder.scrapCheck.setText(list.get(position).getScrap_type_name());
        holder.description.setText(list.get(position).getDescription());

        if (position==list.size()-1)
            holder.view.setVisibility(View.GONE);
        else
            holder.view.setVisibility(View.VISIBLE);
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public class ViewScrapTye extends RecyclerView.ViewHolder {
        CheckBox scrapCheck;
        TextView description;
        RelativeLayout scrapCard;
        View view;
        public ViewScrapTye(@NonNull View itemView) {
            super(itemView);
            scrapCheck = itemView.findViewById(R.id.scrapCheck);
            description = itemView.findViewById(R.id.scrapDescription);
            view = itemView.findViewById(R.id.view);

            scrapCheck.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                @Override
                public void onCheckedChanged(CompoundButton compoundButton, boolean b) {
                    selectProduct.onProductSelected(String.valueOf(list.get(getAdapterPosition()).getId()),list.get(getAdapterPosition()).getScrap_type_name());
                }
            });
        }
    }

    public interface SelectProduct{
        void onProductSelected(String id,String name);
    }
}