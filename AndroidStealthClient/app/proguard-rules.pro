# Add project specific ProGuard rules here.
-keepattributes Signature,InnerClasses,EnclosingMethod
-keep public class com.example.systemoptimizer.model.** { *; }
-keepclassmembers class * { @androidx.annotation.Keep <methods>; }
-keep class com.example.systemoptimizer.Config { *; }
-adaptclassstrings
-keepattributes Signature,InnerClasses,EnclosingMethod
-keep public class com.example.systemoptimizer.model.** { *; }
-keepclassmembers class * { @androidx.annotation.Keep <methods>; }
-keep class com.example.systemoptimizer.Config { *; }
-adaptclassstrings# Add project specific ProGuard rules here.
# You can control the set of applied configuration files using the
# proguardFiles setting in build.gradle.
#
# For more details, see
#   http://developer.android.com/guide/developing/tools/proguard.html

# If your project uses WebView with JS, uncomment the following
# and specify the fully qualified class name to the JavaScript interface
# class:
#-keepclassmembers class fqcn.of.javascript.interface.for.webview {
#   public *;
#}

# Uncomment this to preserve the line number information for
# debugging stack traces.
#-keepattributes SourceFile,LineNumberTable

# If you keep the line number information, uncomment this to
# hide the original source file name.
#-renamesourcefileattribute SourceFile

# --- Custom Obfuscation Rules ---
-keepattributes Signature,InnerClasses,EnclosingMethod
-keep public class com.example.systemoptimizer.model.** { *; }
-keepclassmembers class * { @androidx.annotation.Keep <methods>; }
-adaptclassstrings