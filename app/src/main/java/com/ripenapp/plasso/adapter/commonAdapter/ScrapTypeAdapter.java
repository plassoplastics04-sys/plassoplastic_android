package com.ripenapp.plasso.adapter.commonAdapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.ripenapp.plasso.R;
import com.ripenapp.plasso.modelClass.scrapType.ScrapTypeData;

import java.util.List;

public class ScrapTypeAdapter extends RecyclerView.Adapter<ScrapTypeAdapter.ViewScrapTye> {
    private List<ScrapTypeData> list;
    private Context context;
    private SelectProduct selectProduct;
    private ScrapImageAdapter adapter;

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
        if (list.get(position).getScrap_type_image().size()>0){
            adapter = new ScrapImageAdapter(context,list.get(position).getScrap_type_image());
            holder.imageRecycler.setLayoutManager(new LinearLayoutManager(context,RecyclerView.HORIZONTAL,false));
            holder.imageRecycler.setAdapter(adapter);
        }

        if (position==list.size()-1)
            holder.line.setVisibility(View.GONE);
        else
            holder.line.setVisibility(View.VISIBLE);
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public class ViewScrapTye extends RecyclerView.ViewHolder {
        CheckBox scrapCheck;
        TextView description;
        View line;
        RecyclerView imageRecycler;
        RelativeLayout scrapCard;
        public ViewScrapTye(@NonNull View itemView) {
            super(itemView);
            scrapCheck = itemView.findViewById(R.id.scrapCheck);
            description = itemView.findViewById(R.id.scrapDescription);
            line = itemView.findViewById(R.id.view);
            imageRecycler = itemView.findViewById(R.id.imageRecycler);
            scrapCard = itemView.findViewById(R.id.scrapCard);

            scrapCheck.setOnCheckedChangeListener((compoundButton, b) -> selectProduct.onProductSelected(String.valueOf(list.get(getAdapterPosition()).getId()),list.get(getAdapterPosition()).getScrap_type_name()));
        }
    }

    public interface





    SelectProduct{
        void onProductSelected(String id,String name);
    }
}