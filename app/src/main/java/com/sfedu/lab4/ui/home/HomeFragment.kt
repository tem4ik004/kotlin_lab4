package com.sfedu.lab4.ui.home  // ← важно! com.sfedu.lab4

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.fragment.app.Fragment
import androidx.navigation.findNavController
import com.sfedu.lab4.R  // ← важно! com.sfedu.lab4.R

class HomeFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_home, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val button = view.findViewById<Button>(R.id.button_go_to_profile)
        button.setOnClickListener {
            view.findNavController().navigate(R.id.action_navigation_home_to_profileFragment)
        }
    }
}

