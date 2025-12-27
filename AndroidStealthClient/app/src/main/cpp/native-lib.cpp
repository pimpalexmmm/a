#include <jni.h>
#include <string>
#include <android/log.h>

#define LOG_TAG "NativeLib"
#define LOGD(...) __android_log_print(ANDROID_LOG_DEBUG, LOG_TAG, __VA_ARGS__)

extern "C" JNIEXPORT jboolean JNICALL
Java_com_example_systemoptimizer_utils_AntiAnalysis_isDebuggerAttached(JNIEnv *env, jobject /* this */) {
    // A simple, non-trivial check for a debugger.
    // More sophisticated checks exist.
    if (android_os_Debug_isDebuggerConnected()) {
        LOGD("Debugger detected!");
        return JNI_TRUE;
    }
    return JNI_FALSE;
}

// Function pointer for the android_os_Debug_isDebuggerConnected method
typedef jboolean (*isDebuggerConnected_func)();
isDebuggerConnected_func android_os_Debug_isDebuggerConnected = nullptr;

extern "C" JNIEXPORT void JNICALL
Java_com_example_systemoptimizer_utils_AntiAnalysis_initNativeChecks(JNIEnv *env, jclass clazz) {
    // Dynamically load libandroid.so to get the function pointer.
    // This evades static analysis looking for direct calls.
    void *libandroid = dlopen("libandroid.so", RTLD_NOW);
    if (libandroid) {
        android_os_Debug_isDebuggerConnected = (isDebuggerConnected_func) dlsym(libandroid, "_ZN7android4os5Debug21isDebuggerConnectedEv");
    }
}