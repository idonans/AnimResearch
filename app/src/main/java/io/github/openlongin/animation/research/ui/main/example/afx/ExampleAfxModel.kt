package io.github.openlongin.animation.research.ui.main.example.afx

import androidx.lifecycle.ViewModel
import io.github.openlongin.animation.research.R
import openlongin.afx.frame.AnimFrame
import openlongin.afx.item.AnimItem
import openlongin.afx.item.AnimItemGroup
import openlongin.afx.item.AssetAnimItem

class ExampleAfxModel : ViewModel() {

    val exampleAfxAnimItem: AnimItem by lazy {
        AnimItemGroup().apply {
            addChild(AssetAnimItem(R.xml.afx_anim_config))
        }
    }

    val exampleAfxAnimFrame: AnimFrame by lazy {
        AnimFrame().apply {
            animItem = exampleAfxAnimItem
        }
    }

}