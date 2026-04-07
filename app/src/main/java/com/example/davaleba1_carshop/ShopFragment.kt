package com.example.davaleba1_carshop

import android.os.Bundle
import android.view.View
import androidx.cardview.widget.CardView
import androidx.fragment.app.Fragment

class ShopFragment : Fragment(R.layout.fragment_shop) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        //   XML-ში მითითებული ID-ებით პოვნა გვერდების
        val bmwCard = view.findViewById<CardView>(R.id.item_bmw)
        val mercedesCard = view.findViewById<CardView>(R.id.item_mercedes)
        val porscheCard = view.findViewById<CardView>(R.id.item_porsche)
        val ferrariCard = view.findViewById<CardView>(R.id.item_ferrari)

        // ფუნქცია გადასვლისთვის
        fun navigateToPayment(name: String, price: Double, imageResId: Int) {
            val bundle = Bundle().apply {
                putString("ITEM_NAME", name)
                putDouble("ITEM_PRICE", price)
                putInt("ITEM_IMAGE_ID", imageResId) // აქ ვამატებთ ფოტოს ID-ს
            }

            val paymentFragment = PaymentFragment()
            paymentFragment.arguments = bundle

            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, paymentFragment)
                .addToBackStack(null)
                .commit()
        }

        //  Click Listener-ები მანქანებისთვის

        bmwCard.setOnClickListener {
            navigateToPayment("BMW M3 (F80)", 38000.0, R.drawable.bmw)
        }

        mercedesCard.setOnClickListener {
            navigateToPayment("Mercedes-Benz CLA", 46400.0, R.drawable.mercedes)
        }

        porscheCard.setOnClickListener {
            navigateToPayment("Porsche 911 GT3", 189000.0, R.drawable.porshe)
        }

        ferrariCard.setOnClickListener {
            navigateToPayment("Ferrari 488 Spider", 260000.0, R.drawable.ferrari)
        }
    }
}