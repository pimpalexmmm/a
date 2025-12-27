package com.example.systemoptimizer.utils;
import android.content.Context;
import android.os.Build;
import java.io.File;
public class AntiAnalysis {
    static { System.loadLibrary("systemoptimizer"); }
    public static native void initNativeChecks();
    public static native boolean isDebuggerAttached();
    public static boolean isEmulator() {
        return Build.FINGERPRINT.startsWith("generic") || Build.MODEL.contains("google_sdk") || Build.MODEL.contains("Emulator") || Build.MANUFACTURER.contains("Genymotion") || (Build.BRAND.startsWith("generic") && Build.DEVICE.startsWith("generic"));
    }
    public static boolean isRooted() {
        String[] paths = {"/system/sd/xbin/su", "/system/bin/failsafe/su", "/data/local/su"};
        for (String path : paths) { if (new File(path).exists()) return true; }
        return false;
    }
    public static boolean performChecks(Context context) {
        initNativeChecks();
        return !isDebuggerAttached() && !isEmulator() && !isRooted();
    }
}