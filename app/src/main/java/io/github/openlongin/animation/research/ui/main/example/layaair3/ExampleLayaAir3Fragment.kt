package io.github.openlongin.animation.research.ui.main.example.layaair3

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import io.github.openlongin.animation.research.R
import io.github.openlongin.animation.research.databinding.FragmentExampleLayaAir3Binding

class ExampleLayaAir3Fragment : Fragment(R.layout.fragment_example_laya_air3) {

    companion object {
        fun newInstance() = ExampleLayaAir3Fragment()
    }

    private lateinit var mViewBinding: FragmentExampleLayaAir3Binding
    private val mViewModel: ExampleLayaAir3ViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        mViewBinding = FragmentExampleLayaAir3Binding.bind(view)
    }

}