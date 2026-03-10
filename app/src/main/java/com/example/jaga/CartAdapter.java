package com.example.jaga;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import android.widget.ImageView;
import android.widget.TextView;
import android.widget.ImageButton;

import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class CartAdapter extends RecyclerView.Adapter<CartAdapter.ViewHolder> {

    List<Product> products;

    public CartAdapter(List<Product> products){
        this.products = products;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder{

        ImageView image;
        TextView title;
        TextView price;
        TextView countText;

        ImageButton btnPlus;
        ImageButton btnMinus;

        ImageView deleteButton;

        public ViewHolder(View itemView){
            super(itemView);

            image = itemView.findViewById(R.id.cartImage);
            title = itemView.findViewById(R.id.cartTitle);
            price = itemView.findViewById(R.id.cartPrice);

            countText = itemView.findViewById(R.id.countText);

            btnPlus = itemView.findViewById(R.id.btnPlus);
            btnMinus = itemView.findViewById(R.id.btnMinus);

            deleteButton = itemView.findViewById(R.id.deleteButton);
        }
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent,int viewType){

        View view = LayoutInflater
                .from(parent.getContext())
                .inflate(R.layout.item_cart,parent,false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder,int position){

        Product product = products.get(position);

        holder.title.setText(product.title);
        holder.price.setText(product.price + " ₽");
        holder.image.setImageResource(product.image);

        holder.countText.setText(String.valueOf(product.count));

        holder.btnPlus.setOnClickListener(v->{

            product.count++;

            holder.countText.setText(String.valueOf(product.count));

            ((CartActivity)v.getContext()).updateTotal();

            MainActivity.productAdapter.notifyDataSetChanged();
        });

        holder.btnMinus.setOnClickListener(v->{

            if(product.count > 1){

                product.count--;

                holder.countText.setText(String.valueOf(product.count));

                ((CartActivity)v.getContext()).updateTotal();

                MainActivity.productAdapter.notifyDataSetChanged();
            }
        });

        holder.deleteButton.setOnClickListener(v->{

            product.count = 0;

            products.remove(product);

            notifyDataSetChanged();

            ((CartActivity)v.getContext()).updateTotal();
            ((CartActivity)v.getContext()).updateCartCount();

            MainActivity.productAdapter.notifyDataSetChanged();
        });
    }

    @Override
    public int getItemCount(){
        return products.size();
    }
}