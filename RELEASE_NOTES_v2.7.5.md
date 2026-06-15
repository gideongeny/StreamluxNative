# StreamLux v2.7.5 Release Notes

## What's New
* **New Ad Network Partner**: We have successfully migrated the StreamLux monetization engine away from Google AdMob and have fully integrated the Start.io (StartApp) SDK. This ensures continuous support and operations for the app without the strict broadcasting licensing constraints of Google's publisher network.

## Technical Details
* **Removed**: Google AdMob SDK dependencies and Initialization.
* **Added**: `com.startapp:inapp-sdk:5.1.0` dependency.
* **Updated**: The `AdManager` architecture has been entirely rewritten.
    * Uses `StartAppAd.AdMode.AUTOMATIC` for traditional interstitials.
    * Replaced App Open ads with standard Start.io splash/foreground ad loading mechanisms.
    * Uses `StartAppAd.AdMode.REWARDED_VIDEO` for rewarded download gates with the built-in `VideoListener` callbacks.
