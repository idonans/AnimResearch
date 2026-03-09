package io.github.openlongin.animation.research.ui.main.example.androidanim

import android.graphics.drawable.AnimationDrawable
import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import io.github.openlongin.animation.research.R
import io.github.openlongin.animation.research.databinding.FragmentExampleAndroidAnimBinding

class ExampleAndroidAnimFragment : Fragment(R.layout.fragment_example_android_anim) {

    private lateinit var mViewBinding: FragmentExampleAndroidAnimBinding
    private val mViewModel: ExampleAndroidAnimViewModel by viewModels()
    private var mAnimationDrawable: AnimationDrawable? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        mViewBinding = FragmentExampleAndroidAnimBinding.bind(view)
        mViewBinding.androidAnim.setImageResource(R.drawable.android_anim_60fps)
        mAnimationDrawable = mViewBinding.androidAnim.drawable as? AnimationDrawable
        mViewBinding.startAnim.setOnClickListener {
            if (mAnimationDrawable == null) {
                mViewBinding.androidAnim.setImageResource(R.drawable.android_anim_60fps)
                mAnimationDrawable = mViewBinding.androidAnim.drawable as? AnimationDrawable
            }
            mAnimationDrawable?.start()
        }
        mViewBinding.stopAnim.setOnClickListener {
            mAnimationDrawable?.stop()
            mAnimationDrawable?.selectDrawable(0)
        }
    }

    override fun onStop() {
        super.onStop()
        mAnimationDrawable?.stop()
        mAnimationDrawable?.selectDrawable(0)
    }
}
