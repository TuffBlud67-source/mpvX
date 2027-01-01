package xyz.mpv.X.ui.browser.networkstreaming.proxy

import android.util.Log
import androidx.lifecycle.DefaultLifecycleObserver
import androidx.lifecycle.LifecycleOwner

/**
 * Lifecycle observer to properly manage the proxy server lifecycle
 */
class ProxyLifecycleObserver : DefaultLifecycleObserver {

  companion object {
    private const val TAG = "ProxyLifecycleObserver"
  }

  override fun onStop(owner: LifecycleOwner) {
    super.onStop(owner)
    // When the app goes to background, keep the proxy running
  }

  override fun onDestroy(owner: LifecycleOwner) {
    super.onDestroy(owner)
    val activity = owner as? android.app.Activity
    if (activity != null && !activity.isFinishing) {
      return
    }
    if (xyz.mpv.X.ui.player.PlayerActivity.activeInstance != null) {
      return
    }
    // Clean up proxy only when leaving the app with no active player
    NetworkStreamingProxy.stopInstance()
  }
}
