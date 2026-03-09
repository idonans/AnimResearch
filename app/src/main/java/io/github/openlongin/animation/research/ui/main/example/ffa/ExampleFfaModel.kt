package io.github.openlongin.animation.research.ui.main.example.ffa

import androidx.lifecycle.ViewModel
import io.github.idonans.appcontext.AppContext
import io.github.openlongin.animation.research.R
import io.github.openlongin.ffa.player.PlayState
import io.github.openlongin.ffa.player.ffab.Ffab
import io.github.openlongin.ffa.player.layer.FlexFrameLayer
import kotlinx.coroutines.flow.MutableStateFlow

class ExampleFfaModel : ViewModel() {


    val exampleFfaLayerStateFlow = MutableStateFlow<FlexFrameLayer?>(null)

    init {
        val exampleFfaLayer: FlexFrameLayer by lazy {
            val resource = AppContext.getContext().resources
            FlexFrameLayer.Builder().apply {
                this.ffab = Ffab.of(R.raw.example_frames)
                this.x = 0f
                this.y = 0f
                this.width = resource.getDimension(R.dimen.example_frame_width)
                this.height = resource.getDimension(R.dimen.example_frame_height)
                this.rate = 60f
                this.fillStart = true
                this.playState = PlayState.Builder().build()
            }.build()
        }
        exampleFfaLayerStateFlow.value = exampleFfaLayer
    }

    fun start() {
        val newLayerBuilder = this.exampleFfaLayerStateFlow.value!!.toBuilder()
        newLayerBuilder.playState = newLayerBuilder.playState!!.toBuilder().apply {
            this.start(true)
        }.build()
        this.exampleFfaLayerStateFlow.value = newLayerBuilder.build()
    }

    fun stop() {
        val newLayerBuilder = this.exampleFfaLayerStateFlow.value!!.toBuilder()
        newLayerBuilder.playState = newLayerBuilder.playState!!.toBuilder().apply {
            this.stop(true)
        }.build()
        this.exampleFfaLayerStateFlow.value = newLayerBuilder.build()
    }

}