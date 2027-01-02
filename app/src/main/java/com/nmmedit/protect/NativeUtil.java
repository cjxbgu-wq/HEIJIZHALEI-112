package com.nmmedit.protect;

/**
 * The original APK used NMMP to restore virtualized methods at runtime.
 * This source tree already contains every restored method as Java bytecode,
 * so class initialization is intentionally a no-op.
 */
public class NativeUtil {
    public static void classesInit0(int index) {
        // All methods are already normal Java methods in this source tree.
    }
}
