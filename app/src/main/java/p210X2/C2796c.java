package p210X2;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import p156R2.C2256i;
import p156R2.InterfaceC2251d;
import p366n3.AbstractC6715a;

/* JADX INFO: renamed from: X2.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C2796c implements InterfaceC2251d {
    @Override // p156R2.InterfaceC2251d
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean mo10135a(ByteBuffer byteBuffer, File file, C2256i c2256i) throws Throwable {
        try {
            AbstractC6715a.m32271h(byteBuffer, file);
            return true;
        } catch (IOException e9) {
            if (!Log.isLoggable("ByteBufferEncoder", 3)) {
                return false;
            }
            Log.d("ByteBufferEncoder", "Failed to write data", e9);
            return false;
        }
    }
}
