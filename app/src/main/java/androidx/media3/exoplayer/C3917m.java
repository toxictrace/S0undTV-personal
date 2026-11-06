package androidx.media3.exoplayer;

import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import java.io.IOException;
import p010B0.AbstractC0144e0;
import p086J4.AbstractC1315o;
import p145Q0.InterfaceC2039G;
import p463y0.AbstractC7850H;
import p463y0.C7889x;

/* JADX INFO: renamed from: androidx.media3.exoplayer.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3917m extends AbstractC7850H {

    /* JADX INFO: renamed from: A */
    public final int f18062A;

    /* JADX INFO: renamed from: B */
    public final InterfaceC2039G.b f18063B;

    /* JADX INFO: renamed from: C */
    final boolean f18064C;

    /* JADX INFO: renamed from: w */
    public final int f18065w;

    /* JADX INFO: renamed from: x */
    public final String f18066x;

    /* JADX INFO: renamed from: y */
    public final int f18067y;

    /* JADX INFO: renamed from: z */
    public final C7889x f18068z;

    private C3917m(int i8, Throwable th, int i9) {
        this(i8, th, null, i9, null, -1, null, 4, null, false);
    }

    /* JADX INFO: renamed from: b */
    public static C3917m m19893b(Throwable th, String str, int i8, C7889x c7889x, int i9, InterfaceC2039G.b bVar, boolean z8, int i10) {
        if (c7889x == null) {
            i9 = 4;
        }
        return new C3917m(1, th, null, i10, str, i8, c7889x, i9, bVar, z8);
    }

    /* JADX INFO: renamed from: c */
    public static C3917m m19894c(IOException iOException, int i8) {
        return new C3917m(0, iOException, i8);
    }

    /* JADX INFO: renamed from: d */
    public static C3917m m19895d(RuntimeException runtimeException, int i8) {
        return new C3917m(2, runtimeException, i8);
    }

    /* JADX INFO: renamed from: e */
    private static String m19896e(int i8, String str, String str2, int i9, C7889x c7889x, int i10) {
        String str3;
        if (i8 == 0) {
            str3 = "Source error";
        } else if (i8 != 1) {
            str3 = i8 != 3 ? "Unexpected runtime error" : "Remote error";
        } else {
            str3 = str2 + " error, index=" + i9 + ", format=" + c7889x + ", format_supported=" + AbstractC0144e0.m394h0(i10);
        }
        if (TextUtils.isEmpty(str)) {
            return str3;
        }
        return str3 + ": " + str;
    }

    /* JADX INFO: renamed from: a */
    C3917m m19897a(InterfaceC2039G.b bVar) {
        return new C3917m((String) AbstractC0144e0.m396i(getMessage()), getCause(), this.f34449n, this.f18065w, this.f18066x, this.f18067y, this.f18068z, this.f18062A, bVar, this.f34450o, this.f18064C);
    }

    private C3917m(int i8, Throwable th, String str, int i9, String str2, int i10, C7889x c7889x, int i11, InterfaceC2039G.b bVar, boolean z8) {
        this(m19896e(i8, str, str2, i10, c7889x, i11), th, i9, i8, str2, i10, c7889x, i11, bVar, SystemClock.elapsedRealtime(), z8);
    }

    private C3917m(String str, Throwable th, int i8, int i9, String str2, int i10, C7889x c7889x, int i11, InterfaceC2039G.b bVar, long j8, boolean z8) {
        super(str, th, i8, Bundle.EMPTY, j8);
        AbstractC1315o.m5650d(!z8 || i9 == 1);
        AbstractC1315o.m5650d(th != null || i9 == 3);
        this.f18065w = i9;
        this.f18066x = str2;
        this.f18067y = i10;
        this.f18068z = c7889x;
        this.f18062A = i11;
        this.f18063B = bVar;
        this.f18064C = z8;
    }
}
