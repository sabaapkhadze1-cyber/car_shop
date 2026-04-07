package com.example.davaleba1_carshop

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.RadioGroup
import android.widget.TextView
import androidx.fragment.app.Fragment

class PaymentFragment : Fragment(R.layout.fragment_payment) {

    private var basePrice: Double = 0.0
    private var shippingCost: Double = 0.0

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        //  მონაცემების ამოღება Bundle-დან
        val itemName = arguments?.getString("ITEM_NAME") ?: "Unknown Item"
        basePrice = arguments?.getDouble("ITEM_PRICE") ?: 0.0
        val itemImageId = arguments?.getInt("ITEM_IMAGE_ID") ?: 0

        //  UI ელემენტების პოვნა
        val tvItemName = view.findViewById<TextView>(R.id.tvItemName)
        val tvItemPrice = view.findViewById<TextView>(R.id.tvItemPrice)
        val tvTotal = view.findViewById<TextView>(R.id.tvTotal)
        val rgShipping = view.findViewById<RadioGroup>(R.id.rgShippingOptions)
        val btnPay = view.findViewById<Button>(R.id.btnPay)
        val ivItemPhoto = view.findViewById<ImageView>(R.id.ivItemPhoto) // ფოტოს ImageView


        tvItemName.text = itemName
        tvItemPrice.text = "$${String.format("%,.0f", basePrice)}"

        // ფოტოს დასმა, თუ ID მოვიდა
        if (itemImageId != 0) {
            ivItemPhoto.setImageResource(itemImageId)
        }

        //  ფასდაკლების ლოგიკა (5%-იანი ფასდაკლება)
        val discountedPrice = basePrice * 0.95
        updateTotalPrice(discountedPrice, tvTotal)


        rgShipping.setOnCheckedChangeListener { _, checkedId ->
            shippingCost = if (checkedId == R.id.radioExpress) {
                1700.0
            } else {
                0.0
            }
            updateTotalPrice(discountedPrice, tvTotal)
        }

        //  გადახდის ღილაკი
        btnPay.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, DoneFragment())
                .addToBackStack(null)
                .commit()
        }
    }

    // ჯამური ფასის განახლების ფუნქცია
    private fun updateTotalPrice(discountedPrice: Double, tvTotal: TextView) {
        val finalTotal = discountedPrice + shippingCost
        tvTotal.text = "Total $${String.format("%,.0f", finalTotal)}"
    }
}