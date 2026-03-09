package io.github.openlongin.animation.research.ui.main.example.afx

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import io.github.openlongin.animation.research.R
import io.github.openlongin.animation.research.databinding.FragmentExampleAfxBinding
import openlongin.afx.debugAnimFrame

class ExampleAfxFragment : Fragment(R.layout.fragment_example_afx) {

    private lateinit var mViewBinding: FragmentExampleAfxBinding
    private val mViewModel: ExampleAfxModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        debugAnimFrame = true
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        mViewBinding = FragmentExampleAfxBinding.bind(view)
        mViewBinding.animSurface.animFrame = mViewModel.exampleAfxAnimFrame

        mViewBinding.startAnim.setOnClickListener {
            mViewModel.exampleAfxAnimFrame.animState.doWithLock {
                it.start(true)
            }
            mViewBinding.animSurface.invalidateAnimFrame()
        }
        mViewBinding.stopAnim.setOnClickListener {
            mViewModel.exampleAfxAnimFrame.animState.doWithLock {
                it.stop(true)
            }
            mViewBinding.animSurface.invalidateAnimFrame()
        }
    }

    override fun onStop() {
        super.onStop()
        mViewModel.exampleAfxAnimFrame.animState.doWithLock {
            it.stop(true)
        }
        mViewBinding.animSurface.invalidateAnimFrame()
    }

}
