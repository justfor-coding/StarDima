# StarDima reconstruction - keep rules.
# The original APK was built without code shrinking (all classes and resource
# names are present), so no aggressive rules are required.

-keep class com.stardima.** { *; }
-keep class com.tonyodev.fetch2.** { *; }
-keep class com.onesignal.** { *; }
-keep class com.startapp.** { *; }
-keep class com.unity3d.** { *; }
-keep class com.google.firebase.** { *; }
-keep class com.google.gson.** { *; }
-keepattributes Signature
-keepattributes *Annotation*
-keepattributes InnerClasses
-keepattributes EnclosingMethod
