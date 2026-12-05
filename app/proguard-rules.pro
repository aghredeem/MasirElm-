-keepattributes Signature
-keepattributes *Annotation*

-keep class kotlinx.serialization.** { *; }
-dontwarn kotlinx.serialization.**

-keep class com.onesignal.** { *; }
-dontwarn com.onesignal.**
