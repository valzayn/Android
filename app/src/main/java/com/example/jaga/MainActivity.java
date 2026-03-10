package com.example.jaga;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.content.Intent;
import android.widget.TextView;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    public static List<Product> products = new ArrayList<>();
    public static List<Product> cart = new ArrayList<>();

    public static ProductAdapter productAdapter;

    private TextView cartCountText;

    private LinearLayout menuButton;
    private LinearLayout cartButton;

    private ImageView menuIcon;
    private ImageView cartIcon;

    private TextView menuText;
    private TextView cartText;

    private TextView categoryNew;
    private TextView categoryJeans;
    private TextView categoryTshirts;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        RecyclerView recycler = findViewById(R.id.recycler);
        recycler.setLayoutManager(new LinearLayoutManager(this));

        cartCountText = findViewById(R.id.cartCountText);

        menuButton = findViewById(R.id.menuButton);
        cartButton = findViewById(R.id.cartButton);

        menuIcon = findViewById(R.id.menuIcon);
        cartIcon = findViewById(R.id.cartIcon);

        menuText = findViewById(R.id.menuText);
        cartText = findViewById(R.id.cartText);

        categoryNew = findViewById(R.id.categoryNew);
        categoryJeans = findViewById(R.id.categoryJeans);
        categoryTshirts = findViewById(R.id.categoryTshirts);

        setupTopMenu();
        setupBottomMenu();
        setBottomActive(true);

        if(products.isEmpty()) {

            products.add(new Product(
                    "Блейзер прямого кроя",
                    "Двубортный блейзер на основе лиоцелла.",
                    2970,
                    R.drawable.blazer
            ));

            products.add(new Product(
                    "Брюки из лиоцелла",
                    "Брюки прямого кроя из ткани.",
                    3990,
                    R.drawable.pants
            ));

            products.add(new Product(
                    "Кардиган из хлопка",
                    "Короткие рукава. Застежка на пуговицы.",
                    14999,
                    R.drawable.cardigan
            ));

            products.add(new Product(
                    "Блейзер кроя прямого",
                    "Двубортный на основе лиоцелла блейзер.",
                    290,
                    R.drawable.blazer
            ));
        }

        productAdapter = new ProductAdapter(products, new ProductAdapter.OnCartChanged() {

            @Override
            public void onAdd() {
                updateCartCount();
            }

            @Override
            public void onRemove() {
                updateCartCount();
            }
        });

        recycler.setAdapter(productAdapter);

        updateCartCount();
    }
    @Override
    protected void onResume() {
        super.onResume();

        updateCartCount();

        if(productAdapter != null){
            productAdapter.notifyDataSetChanged();
        }

        setBottomActive(true);
    }

    public void updateCartCount() {

        int count = cart.size();

        if(count > 0){
            cartCountText.setText(String.valueOf(count));
            cartCountText.setVisibility(View.VISIBLE);
        } else {
            cartCountText.setVisibility(View.GONE);
        }
    }

    private void setupTopMenu() {

        categoryNew.setOnClickListener(v -> selectCategory(categoryNew));
        categoryJeans.setOnClickListener(v -> selectCategory(categoryJeans));
        categoryTshirts.setOnClickListener(v -> selectCategory(categoryTshirts));

    }

    private void selectCategory(TextView selected) {

        categoryNew.setBackgroundResource(R.drawable.bg_category_outline);
        categoryJeans.setBackgroundResource(R.drawable.bg_category_outline);
        categoryTshirts.setBackgroundResource(R.drawable.bg_category_outline);

        categoryNew.setTextColor(getColor(R.color.black));
        categoryJeans.setTextColor(getColor(R.color.black));
        categoryTshirts.setTextColor(getColor(R.color.black));

        selected.setBackgroundResource(R.drawable.bg_category_selected);
        selected.setTextColor(getColor(android.R.color.white));

    }

    private void setupBottomMenu() {

        menuButton.setOnClickListener(v -> setBottomActive(true));

        cartButton.setOnClickListener(v -> {

            setBottomActive(false);

            Intent intent = new Intent(MainActivity.this, CartActivity.class);
            startActivity(intent);

        });

    }

    private void setBottomActive(boolean menuActive) {

        if(menuActive){

            menuIcon.setColorFilter(getColor(R.color.bottom_menu_active));
            menuText.setTextColor(getColor(R.color.bottom_menu_active));

            cartIcon.setColorFilter(getColor(R.color.bottom_menu_icon));
            cartText.setTextColor(getColor(R.color.bottom_menu_text));

        } else {

            cartIcon.setColorFilter(getColor(R.color.bottom_menu_active));
            cartText.setTextColor(getColor(R.color.bottom_menu_active));

            menuIcon.setColorFilter(getColor(R.color.bottom_menu_icon));
            menuText.setTextColor(getColor(R.color.bottom_menu_text));
        }
    }
}