#include <jni.h>

JNIEXPORT jstring JNICALL
Java_com_samuelamarante006_cpkmanager_MainActivity_stringFromJNI(
        JNIEnv *env,
        jobject thiz) {

    return (*env)->NewStringUTF(
        env,
        "Nucleo em C carregado!"
    );
}
