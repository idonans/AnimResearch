package io.github.openlongin.animation.research.ui.main

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import io.github.openlongin.animation.research.R
import io.github.openlongin.animation.research.databinding.FragmentMainBinding
import io.github.openlongin.animation.research.ui.main.example.afx.ExampleAfxActivity
import io.github.openlongin.animation.research.ui.main.example.androidanim.ExampleAndroidAnimActivity
import io.github.openlongin.animation.research.ui.main.example.ffa.ExampleFfaActivity
import io.github.openlongin.animation.research.ui.main.example.layaair3.ExampleLayaAir3Activity
import io.github.openlongin.animation.research.util.LogUtil
import io.github.openlongin.animation.research.util.objectTag

class MainFragment : Fragment(R.layout.fragment_main) {

    private val mObjectTag by lazy { objectTag(this@MainFragment) }
    private lateinit var mViewBinding: FragmentMainBinding
    private val mViewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        mViewBinding = FragmentMainBinding.bind(view)

        mViewBinding.AndroidAnimationDrawable.setOnClickListener {
            directToExampleAndroidAnimationDrawable()
        }
        mViewBinding.Afx.setOnClickListener {
            directToExampleAfx()
        }
        mViewBinding.Ffa.setOnClickListener {
            directToExampleFfa()
        }
        mViewBinding.LayaAir3.setOnClickListener {
            directToExampleLayaAir3()
        }
    }

    private fun directToExampleAndroidAnimationDrawable() {
        val context = context
        if (context == null) {
            LogUtil.w { "$mObjectTag directToExampleAndroidAnimationDrawable context is null" }
            return
        }
        val intent = Intent(context, ExampleAndroidAnimActivity::class.java)
        context.startActivity(intent)
    }

    private fun directToExampleAfx() {
        val context = context
        if (context == null) {
            LogUtil.w { "$mObjectTag directToExampleAfx context is null" }
            return
        }

        val intent = Intent(context, ExampleAfxActivity::class.java)
        context.startActivity(intent)
    }

    private fun directToExampleFfa() {
        val context = context
        if (context == null) {
            LogUtil.w { "$mObjectTag directToExampleFfa context is null" }
            return
        }

        val intent = Intent(context, ExampleFfaActivity::class.java)
        context.startActivity(intent)
    }

    private fun directToExampleLayaAir3() {
        val context = context
        if (context == null) {
            LogUtil.w { "$mObjectTag directToExampleLayaAir3 context is null" }
            return
        }

        val intent = Intent(context, ExampleLayaAir3Activity::class.java)
        context.startActivity(intent)
    }


}
