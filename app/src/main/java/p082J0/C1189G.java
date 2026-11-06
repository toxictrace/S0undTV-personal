package p082J0;

import android.os.Build;
import java.util.UUID;
import p046F0.InterfaceC0452b;

/* JADX INFO: renamed from: J0.G */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1189G implements InterfaceC0452b {

    /* JADX INFO: renamed from: d */
    public static final boolean f4713d;

    /* JADX INFO: renamed from: a */
    public final UUID f4714a;

    /* JADX INFO: renamed from: b */
    public final byte[] f4715b;

    /* JADX INFO: renamed from: c */
    public final boolean f4716c;

    /* JADX WARN: Code duplicated, block: B:9:0x001e  */
    static {
        boolean z8;
        if ("Amazon".equals(Build.MANUFACTURER)) {
            String str = Build.MODEL;
            if ("AFTM".equals(str) || "AFTB".equals(str)) {
                z8 = true;
            } else {
                z8 = false;
            }
        } else {
            z8 = false;
        }
        f4713d = z8;
    }

    public C1189G(UUID uuid, byte[] bArr) {
        this(uuid, bArr, false);
    }

    public C1189G(UUID uuid, byte[] bArr, boolean z8) {
        this.f4714a = uuid;
        this.f4715b = bArr;
        this.f4716c = z8;
    }
}
