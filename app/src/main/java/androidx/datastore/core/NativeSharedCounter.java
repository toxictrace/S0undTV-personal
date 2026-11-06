package androidx.datastore.core;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class NativeSharedCounter {
    public final native long nativeCreateSharedCounter(int i8);

    public final native int nativeGetCounterValue(long j8);

    public final native int nativeIncrementAndGetCounterValue(long j8);

    public final native int nativeTruncateFile(int i8);
}
