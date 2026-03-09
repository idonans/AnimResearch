package io.github.openlongin.animation.research

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment

abstract class FragmentDelegateActivity(val delegateFragmentCreator: () -> Fragment) :
    AppCompatActivity(R.layout.activity_fragment_delegate) {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction().replace(
                R.id.fragment_delegate_container,
                delegateFragmentCreator.invoke(),
            ).commitNow()
        }
    }

}