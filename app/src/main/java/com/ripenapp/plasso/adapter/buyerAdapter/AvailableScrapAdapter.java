package com.ripenapp.plasso.adapter.buyerAdapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.ripenapp.plasso.R;
import com.ripenapp.plasso.activity.buyerActivity.OrderDetailActivity;
import com.ripenapp.plasso.databinding.AvailableCardBinding;
import com.ripenapp.plasso.databinding.AvaliableCard1Binding;
import com.ripenapp.plasso.modelClass.buyerHome.response.BuyerHomeResponseProduct;

import java.util.List;

public class AvailableScrapAdapter extends RecyclerView.Adapter<AvailableScrapAdapter.ViewAvailable> {
    private Context context;
    private String type = "";
    private List<BuyerHomeResponseProduct> list;

    public AvailableScrapAdapter(Context context, List<BuyerHomeResponseProduct> products, String status) {
        this.type = status;
        this.context = context;
        this.list = products;
    }

    @NonNull
    @Override
    public ViewAvailable onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.avaliable_card1, parent, false);
        return new ViewAvailable(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewAvailable holder, int position) {
        if (type.equals("home")) {
            holder.binding.setData(list.get(position));
        }
    }

    @Override
    public int getItemCount() {
        int size = 0;
        if (type.equals("home"))
            size = list.size();
        return size;
    }

    public void update(List<BuyerHomeResponseProduct> list) {
        this.list = list;
        notifyDataSetChanged();
    }

    public class ViewAvailable extends RecyclerView.ViewHolder {
        AvaliableCard1Binding binding;
//        TextView scrapType, color, quantity, validty, validityView;
//        ConstraintLayout idAvailableCard;
//        ImageView idImageView;

        public ViewAvailable(@NonNull View itemView) {
            super(itemView);
            binding = DataBindingUtil.bind(itemView);
//            if (type.equals("home"))
//                validityView.setText(R.string.validity);
//            else
//                validityView.setText(context.getString(R.string.date));

            binding.idAvailableCard.setOnClickListener(view -> {
                Intent intent = new Intent(context, OrderDetailActivity.class);
                intent.putExtra("id", String.valueOf(list.get(getAdapterPosition()).getId()));
                intent.putExtra("type", "home");
                intent.setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP | Intent.FLAG_ACTIVITY_CLEAR_TOP);
                context.startActivity(intent);
 //               Toast.makeText(context, "Request Under Maintenance", Toast.LENGTH_SHORT).show();

            });
        }
    }
}
