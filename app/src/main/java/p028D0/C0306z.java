package p028D0;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: D0.z */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0306z implements InterfaceC0287g {

    /* JADX INFO: renamed from: a */
    private final InterfaceC0287g f1173a;

    /* JADX INFO: renamed from: b */
    private long f1174b;

    /* JADX INFO: renamed from: c */
    private Uri f1175c = Uri.EMPTY;

    /* JADX INFO: renamed from: d */
    private Map f1176d = Collections.EMPTY_MAP;

    public C0306z(InterfaceC0287g interfaceC0287g) {
        this.f1173a = (InterfaceC0287g) AbstractC1315o.m5662p(interfaceC0287g);
    }

    @Override // p028D0.InterfaceC0287g
    public void close() {
        this.f1173a.close();
    }

    @Override // p028D0.InterfaceC0287g
    /* JADX INFO: renamed from: i */
    public Map mo1222i() {
        return this.f1173a.mo1222i();
    }

    @Override // p028D0.InterfaceC0287g
    /* JADX INFO: renamed from: m */
    public Uri mo1220m() {
        return this.f1173a.mo1220m();
    }

    @Override // p028D0.InterfaceC0287g
    /* JADX INFO: renamed from: n */
    public void mo1223n(InterfaceC0279A interfaceC0279A) {
        AbstractC1315o.m5662p(interfaceC0279A);
        this.f1173a.mo1223n(interfaceC0279A);
    }

    @Override // p028D0.InterfaceC0287g
    /* JADX INFO: renamed from: o */
    public long mo1221o(C0291k c0291k) {
        this.f1175c = c0291k.f1091a;
        this.f1176d = Collections.EMPTY_MAP;
        try {
            return this.f1173a.mo1221o(c0291k);
        } finally {
            Uri uriMo1220m = mo1220m();
            if (uriMo1220m != null) {
                this.f1175c = uriMo1220m;
            }
            this.f1176d = mo1222i();
        }
    }

    /* JADX INFO: renamed from: q */
    public long m1288q() {
        return this.f1174b;
    }

    /* JADX INFO: renamed from: r */
    public Uri m1289r() {
        return this.f1175c;
    }

    @Override // p463y0.InterfaceC7880o
    public int read(byte[] bArr, int i8, int i9) {
        int i10 = this.f1173a.read(bArr, i8, i9);
        if (i10 != -1) {
            this.f1174b += (long) i10;
        }
        return i10;
    }

    /* JADX INFO: renamed from: s */
    public Map m1290s() {
        return this.f1176d;
    }

    /* JADX INFO: renamed from: t */
    public void m1291t() {
        this.f1174b = 0L;
    }
}
