package p346l1;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import p010B0.C0118I;
import p463y0.AbstractC7846D;
import p463y0.AbstractC7848F;
import p463y0.C7845C;
import p463y0.C7847E;
import p463y0.C7889x;

/* JADX INFO: renamed from: l1.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6568a implements C7847E.a {

    /* JADX INFO: renamed from: a */
    public final int f28860a;

    /* JADX INFO: renamed from: b */
    public final String f28861b;

    /* JADX INFO: renamed from: c */
    public final String f28862c;

    /* JADX INFO: renamed from: d */
    public final int f28863d;

    /* JADX INFO: renamed from: e */
    public final int f28864e;

    /* JADX INFO: renamed from: f */
    public final int f28865f;

    /* JADX INFO: renamed from: g */
    public final int f28866g;

    /* JADX INFO: renamed from: h */
    public final byte[] f28867h;

    public C6568a(int i8, String str, String str2, int i9, int i10, int i11, int i12, byte[] bArr) {
        this.f28860a = i8;
        this.f28861b = str;
        this.f28862c = str2;
        this.f28863d = i9;
        this.f28864e = i10;
        this.f28865f = i11;
        this.f28866g = i12;
        this.f28867h = bArr;
    }

    /* JADX INFO: renamed from: d */
    public static C6568a m32034d(C0118I c0118i) {
        int iM142C = c0118i.m142C();
        String strM36768t = AbstractC7848F.m36768t(c0118i.m157R(c0118i.m142C(), StandardCharsets.US_ASCII));
        String strM156Q = c0118i.m156Q(c0118i.m142C());
        int iM142C2 = c0118i.m142C();
        int iM142C3 = c0118i.m142C();
        int iM142C4 = c0118i.m142C();
        int iM142C5 = c0118i.m142C();
        int iM142C6 = c0118i.m142C();
        byte[] bArr = new byte[iM142C6];
        c0118i.m189x(bArr, 0, iM142C6);
        return new C6568a(iM142C, strM36768t, strM156Q, iM142C2, iM142C3, iM142C4, iM142C5, bArr);
    }

    @Override // p463y0.C7847E.a
    /* JADX INFO: renamed from: a */
    public /* synthetic */ C7889x mo863a() {
        return AbstractC7846D.m36737b(this);
    }

    @Override // p463y0.C7847E.a
    /* JADX INFO: renamed from: b */
    public void mo864b(C7845C.b bVar) {
        bVar.m36699N(this.f28867h, this.f28860a);
    }

    @Override // p463y0.C7847E.a
    /* JADX INFO: renamed from: c */
    public /* synthetic */ byte[] mo865c() {
        return AbstractC7846D.m36736a(this);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C6568a.class == obj.getClass()) {
            C6568a c6568a = (C6568a) obj;
            if (this.f28860a == c6568a.f28860a && this.f28861b.equals(c6568a.f28861b) && this.f28862c.equals(c6568a.f28862c) && this.f28863d == c6568a.f28863d && this.f28864e == c6568a.f28864e && this.f28865f == c6568a.f28865f && this.f28866g == c6568a.f28866g && Arrays.equals(this.f28867h, c6568a.f28867h)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((((((((527 + this.f28860a) * 31) + this.f28861b.hashCode()) * 31) + this.f28862c.hashCode()) * 31) + this.f28863d) * 31) + this.f28864e) * 31) + this.f28865f) * 31) + this.f28866g) * 31) + Arrays.hashCode(this.f28867h);
    }

    public String toString() {
        return "Picture: mimeType=" + this.f28861b + ", description=" + this.f28862c;
    }
}
