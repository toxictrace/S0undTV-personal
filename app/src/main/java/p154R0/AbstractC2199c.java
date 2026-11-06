package p154R0;

import java.util.Arrays;
import p010B0.AbstractC0144e0;
import p028D0.AbstractC0290j;
import p028D0.C0291k;
import p028D0.InterfaceC0287g;
import p463y0.C7889x;

/* JADX INFO: renamed from: R0.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2199c extends AbstractC2198b {

    /* JADX INFO: renamed from: k */
    private byte[] f9290k;

    /* JADX INFO: renamed from: l */
    private volatile boolean f9291l;

    public AbstractC2199c(InterfaceC0287g interfaceC0287g, C0291k c0291k, int i8, C7889x c7889x, int i9, Object obj, byte[] bArr) {
        super(interfaceC0287g, c0291k, i8, c7889x, i9, obj, -9223372036854775807L, -9223372036854775807L, null);
        this.f9290k = bArr == null ? AbstractC0144e0.f474f : bArr;
    }

    /* JADX INFO: renamed from: i */
    private void m10349i(int i8) {
        byte[] bArr = this.f9290k;
        if (bArr.length < i8 + 16384) {
            this.f9290k = Arrays.copyOf(bArr, bArr.length + 16384);
        }
    }

    @Override // p181U0.C2520o.e
    /* JADX INFO: renamed from: a */
    public final void mo9815a() {
        try {
            this.f9289j.mo1221o(this.f9281b);
            int i8 = 0;
            int i9 = 0;
            while (i8 != -1 && !this.f9291l) {
                m10349i(i9);
                i8 = this.f9289j.read(this.f9290k, i9, 16384);
                if (i8 != -1) {
                    i9 += i8;
                }
            }
            if (!this.f9291l) {
                mo10350g(this.f9290k, i9);
            }
        } finally {
            AbstractC0290j.m1233a(this.f9289j);
        }
    }

    @Override // p181U0.C2520o.e
    /* JADX INFO: renamed from: c */
    public final void mo9817c() {
        this.f9291l = true;
    }

    /* JADX INFO: renamed from: g */
    protected abstract void mo10350g(byte[] bArr, int i8);

    /* JADX INFO: renamed from: h */
    public byte[] m10351h() {
        return this.f9290k;
    }
}
