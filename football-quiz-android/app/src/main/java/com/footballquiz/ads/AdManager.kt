package com.footballquiz.ads

object AdUnitConfig {
    // Official Google AdMob test IDs. Replace via BuildConfig before Google Play production launch.
    const val QUIZ_BANNER_TEST_ID = "ca-app-pub-3940256099942544/6300978111"
    const val ROUND_INTERSTITIAL_TEST_ID = "ca-app-pub-3940256099942544/1033173712"
    const val DAILY_REWARDED_TEST_ID = "ca-app-pub-3940256099942544/5224354917"
}

class AdManager(
    private val minInterstitialIntervalMs: Long = 180_000L
) {
    private var lastShownMs = 0L

    fun canShowInterstitial(nowMs: Long = System.currentTimeMillis()): Boolean {
        return (nowMs - lastShownMs) >= minInterstitialIntervalMs
    }

    fun markInterstitialShown(nowMs: Long = System.currentTimeMillis()) {
        lastShownMs = nowMs
    }
}
