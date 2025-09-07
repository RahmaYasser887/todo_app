package com.company.todoapp.ui.screens.home.fragments.setting

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.company.todoapp.databinding.FragmentSettingBinding
import com.google.android.material.bottomsheet.BottomSheetDialogFragment

class SettingFragment :BottomSheetDialogFragment() {
    lateinit var binding:FragmentSettingBinding
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return super.onCreateView(inflater, container, savedInstanceState)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
    }
}