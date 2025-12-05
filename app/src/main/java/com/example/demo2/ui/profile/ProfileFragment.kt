package com.example.demo2.ui.profile

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.example.demo2.R

class ProfileFragment : Fragment() {
    private lateinit var tvName: TextView
    private lateinit var tvSign: TextView
    private lateinit var viewModel: ProfileViewModel

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        return inflater.inflate(R.layout.fragment_profile, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        tvName = view.findViewById(R.id.tvUserName)
        tvSign = view.findViewById(R.id.tvUserSign)

        viewModel = ViewModelProvider(this)[ProfileViewModel::class.java]

        viewModel.name.observe(viewLifecycleOwner) { tvName.text = it }
        viewModel.sign.observe(viewLifecycleOwner) { tvSign.text = it }

        val nameId = resources.getIdentifier("etName", "id", requireContext().packageName)
        val signId = resources.getIdentifier("etSign", "id", requireContext().packageName)
        val etName: EditText? = if (nameId != 0) view.findViewById(nameId) else null
        val etSign: EditText? = if (signId != 0) view.findViewById(signId) else null
        etName?.setText(viewModel.name.value ?: "用户名")
        etSign?.setText(viewModel.sign.value ?: "欢迎使用信息App")

        val saveId = resources.getIdentifier("btnSave", "id", requireContext().packageName)
        view.findViewById<View?>(saveId)?.setOnClickListener {
            val n = etName?.text?.toString() ?: (viewModel.name.value ?: "用户名")
            val s = etSign?.text?.toString() ?: (viewModel.sign.value ?: "欢迎使用信息App")
            viewModel.saveProfile(n, s)
            Toast.makeText(requireContext(), "已保存", Toast.LENGTH_SHORT).show()
        }

        val clickableIds = listOf(R.id.itemProfile, R.id.itemCollect, R.id.itemSettings, R.id.itemAbout, R.id.itemFeedback)
        clickableIds.forEach { id ->
            view.findViewById<View>(id).setOnClickListener {
                Toast.makeText(requireContext(), "条目点击", Toast.LENGTH_SHORT).show()
            }
        }
    }
}

