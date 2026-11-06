package p010B0;

import android.media.MediaFormat;
import java.nio.ByteBuffer;
import java.util.List;
import p463y0.C7879n;

/* JADX INFO: renamed from: B0.x */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0175x {
    /* JADX INFO: renamed from: a */
    public static void m629a(MediaFormat mediaFormat, String str, byte[] bArr) {
        if (bArr != null) {
            mediaFormat.setByteBuffer(str, ByteBuffer.wrap(bArr));
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m630b(MediaFormat mediaFormat, C7879n c7879n) {
        if (c7879n != null) {
            m632d(mediaFormat, "color-transfer", c7879n.f34775c);
            m632d(mediaFormat, "color-standard", c7879n.f34773a);
            m632d(mediaFormat, "color-range", c7879n.f34774b);
            m629a(mediaFormat, "hdr-static-info", c7879n.f34776d);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m631c(MediaFormat mediaFormat, String str, float f9) {
        if (f9 != -1.0f) {
            mediaFormat.setFloat(str, f9);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m632d(MediaFormat mediaFormat, String str, int i8) {
        if (i8 != -1) {
            mediaFormat.setInteger(str, i8);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m633e(MediaFormat mediaFormat, List list) {
        for (int i8 = 0; i8 < list.size(); i8++) {
            mediaFormat.setByteBuffer("csd-" + i8, ByteBuffer.wrap((byte[]) list.get(i8)));
        }
    }
}
