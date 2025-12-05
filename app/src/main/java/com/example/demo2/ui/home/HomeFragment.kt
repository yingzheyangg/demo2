package com.example.demo2.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.example.demo2.R

class HomeFragment : Fragment() {
    private lateinit var viewModel: HomeViewModel

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        return inflater.inflate(R.layout.fragment_home, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        viewModel = ViewModelProvider(this)[HomeViewModel::class.java]
        view.findViewById<View>(R.id.btnToday).setOnClickListener {
            Toast.makeText(requireContext(), "查看今日推荐", Toast.LENGTH_SHORT).show()
        }
        val ids = listOf(R.id.cardConsult, R.id.cardKnowledge, R.id.cardTrend, R.id.cardCommunity)
        ids.forEach { id ->
            view.findViewById<View>(id).setOnClickListener {
                Toast.makeText(requireContext(), "功能开发中", Toast.LENGTH_SHORT).show()
            }
        }
    }
}

