package io.github.openlongin.animation.research.ui.main.example.ffa

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import io.github.openlongin.animation.research.R
import io.github.openlongin.animation.research.databinding.FragmentExampleFfaBinding
import io.github.openlongin.ffa.player.Debug
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class ExampleFfaFragment : Fragment(R.layout.fragment_example_ffa) {

    private lateinit var mViewBinding: FragmentExampleFfaBinding
    private val mViewModel: ExampleFfaModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Debug.enable = true

        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                launch {
                    mViewModel.exampleFfaLayerStateFlow.collectLatest {
                        syncAnim()
                    }
                }
            }
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        mViewBinding = FragmentExampleFfaBinding.bind(view)
        syncAnim()

        mViewBinding.startAnim.setOnClickListener {
            mViewModel.start()
        }
        mViewBinding.stopAnim.setOnClickListener {
            mViewModel.stop()
        }
    }

    private fun syncAnim() {
        mViewBinding.animSurface.flexFrameLayer = mViewModel.exampleFfaLayerStateFlow.value
    }

    override fun onStop() {
        super.onStop()
        mViewModel.stop()
    }

}
