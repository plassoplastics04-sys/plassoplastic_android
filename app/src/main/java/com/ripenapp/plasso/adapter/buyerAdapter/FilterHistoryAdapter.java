package com.ripenapp.plasso.adapter.buyerAdapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.ripenapp.plasso.R;
import com.ripenapp.plasso.modelClass.scrapType.ScrapTypeData;

import java.util.List;

public class FilterHistoryAdapter extends RecyclerView.Adapter<FilterHistoryAdapter.ViewFilter> {
    private Context context;
    private List<ScrapTypeData> filterList;
    private boolean isClicked = false;
    private onItemClickListener clickListener;

    public FilterHistoryAdapter(Context context, List<ScrapTypeData> filterList,onItemClickListener clickListener) {
        this.context = context;
        this.filterList = filterList;
        this.clickListener = clickListener;
    }

    public interface onItemClickListener {
        void onItemCLickListener(String id);
    }

    @NonNull
    @Override
    public ViewFilter onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.filter_card,parent,false);
        return new ViewFilter(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewFilter holder, int position) {
        holder.filterItem.setText(filterList.get(position).getScrap_type_name());

//        if (!isClicked&&categoryId.size()>0) {
//            setAutoSelect(position);
//        }


        if (filterList.get(position).isSelect()) {
            holder.filterItem.setBackgroundResource(R.drawable.round_8_green);
            holder.filterItem.setTextColor(ContextCompat.getColor(context,R.color.colorPrimary));
            holder.checkImage.setVisibility(View.VISIBLE);
        } else {
            holder.filterItem.setBackgroundResource(R.drawable.round_8);
            holder.filterItem.setTextColor(ContextCompat.getColor(context,R.color.buttonGrayColor));
            holder.checkImage.setVisibility(View.GONE);
        }


        holder.filterItem.setOnClickListener(v -> {

            clickListener.onItemCLickListener(String.valueOf(filterList.get(position).getId()));
            if (filterList.get(position).isSelect()) {
                filterList.get(position).setSelect(false);
            } else {
                filterList.get(position).setSelect(true);
            }
            isClicked = true;
            notifyDataSetChanged();
        });
    }

   /* private void setAutoSelect(int position) {
        for (int i=0;i<categoryId.size();i++){
            if (categoryId.get(i).equals(String.valueOf(list.get(position).getId()))) {
                list.get(position).setSelected(true);
                //   holder.filterLayout.performClick();
            }
        }
    }*/
    @Override
    public int getItemCount() {
        return filterList.size();
    }

    public class ViewFilter extends RecyclerView.ViewHolder {
        TextView filterItem;
        ImageView checkImage;
        public ViewFilter(@NonNull View itemView) {
            super(itemView);
            filterItem = itemView.findViewById(R.id.filterItem);
            checkImage = itemView.findViewById(R.id.check);
        }
    }
}
