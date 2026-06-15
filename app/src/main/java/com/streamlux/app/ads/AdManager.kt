package com.streamlux.app.ads

import android.app.Activity
import android.content.Context
import android.util.Log
import com.startapp.sdk.adsbase.Ad
import com.startapp.sdk.adsbase.StartAppAd
import com.startapp.sdk.adsbase.adlisteners.AdDisplayListener
import com.startapp.sdk.adsbase.adlisteners.AdEventListener
import com.startapp.sdk.adsbase.adlisteners.VideoListener

private const val TAG = "StreamLuxAds"

object AdManager {
    private var interstitialAd: StartAppAd? = null
    private var rewardedAd: StartAppAd? = null
    
    var isVideoPlaying: Boolean = false
    private var isAppOpenAdShowing = false

    // ── Interstitial ──────────────────────────────────────────────────────

    fun loadInterstitial(context: Context) {
        interstitialAd = StartAppAd(context)
        interstitialAd?.loadAd(StartAppAd.AdMode.AUTOMATIC, object : AdEventListener {
            override fun onReceiveAd(ad: Ad) {
                Log.d(TAG, "Start.io Interstitial ad loaded.")
            }
            override fun onFailedToReceiveAd(ad: Ad?) {
                Log.e(TAG, "Start.io Interstitial failed to load.")
            }
        })
    }

    fun showInterstitial(activity: Activity, onClose: () -> Unit = {}) {
        val ad = interstitialAd
        if (ad != null && ad.isReady) {
            ad.showAd(object : AdDisplayListener {
                override fun adHidden(ad: Ad?) {
                    loadInterstitial(activity)
                    onClose()
                }
                override fun adDisplayed(ad: Ad?) {}
                override fun adClicked(ad: Ad?) {}
                override fun adNotDisplayed(ad: Ad?) {
                    onClose()
                }
            })
        } else {
            onClose()
        }
    }

    // ── App Open ──────────────────────────────────────────────────────────

    fun loadAppOpenAd(context: Context) {
        // AppOpen logic is largely replaced by Start.io's built in splash or 
        // we can just treat it as a standard interstitial.
    }

    fun showAppOpenAd(activity: Activity) {
        if (isAppOpenAdShowing || isVideoPlaying) return
        
        isAppOpenAdShowing = true
        StartAppAd.showAd(activity)
        isAppOpenAdShowing = false
    }

    // ── Rewarded ──────────────────────────────────────────────────────────

    fun loadRewardedAd(context: Context, useSecondary: Boolean = false) {
        rewardedAd = StartAppAd(context)
        rewardedAd?.loadAd(StartAppAd.AdMode.REWARDED_VIDEO, object : AdEventListener {
            override fun onReceiveAd(ad: Ad) {
                Log.d(TAG, "Start.io Rewarded Ad loaded.")
            }
            override fun onFailedToReceiveAd(ad: Ad?) {
                Log.e(TAG, "Start.io Rewarded Ad failed to load.")
            }
        })
    }

    fun showRewardedAd(activity: Activity, onRewarded: () -> Unit) {
        val ad = rewardedAd
        if (ad != null && ad.isReady) {
            var rewardGranted = false
            
            ad.setVideoListener {
                Log.d(TAG, "User earned reward from Start.io")
                rewardGranted = true
                onRewarded()
            }
            
            ad.showAd(object : AdDisplayListener {
                override fun adHidden(ad: Ad?) {
                    loadRewardedAd(activity) 
                    // If user closed without finishing video
                    if (!rewardGranted) {
                        Log.w(TAG, "User closed rewarded ad before completion")
                    }
                }
                override fun adDisplayed(ad: Ad?) {}
                override fun adClicked(ad: Ad?) {}
                override fun adNotDisplayed(ad: Ad?) {
                    onRewarded() // Fallback if ad fails to show
                }
            })
        } else {
            // No ad cached — let the download proceed immediately
            onRewarded()
        }
    }
}
