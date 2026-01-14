package com.example.bookhub.fragment

import android.content.Context
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.Toast
import com.example.bookhub.R

class ProfileFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        // Inflate the layout for this fragment
        val view = inflater.inflate(R.layout.fragment_profile, container, false)

        val btnEditProfile: Button = view.findViewById(R.id.btnEditProfile)

        btnEditProfile.setOnClickListener {
            Toast.makeText(activity as Context, "\t\tThis feature is not \navailable at this moment!", Toast.LENGTH_SHORT).show()     // context= context, activity, activity as Context, applicationContext
        }

        return view
    }
}