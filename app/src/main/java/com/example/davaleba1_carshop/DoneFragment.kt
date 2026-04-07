package com.example.davaleba1_carshop;
import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager

class DoneFragment : Fragment(R.layout.fragment_done) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val btnGoFirstPage = view.findViewById<Button>(R.id.btnGoFirstPage)


        btnGoFirstPage.setOnClickListener {
            parentFragmentManager.popBackStack(
                null,
                FragmentManager.POP_BACK_STACK_INCLUSIVE
            )

        }
    }
}