package p047F1;

import java.util.ArrayList;
import java.util.Collections;
import p001A0.C0003a;
import p010B0.AbstractC0144e0;
import p010B0.C0118I;
import p010B0.InterfaceC0157l;
import p086J4.AbstractC1315o;
import p446w1.AbstractC7678s;
import p446w1.C7664e;
import p446w1.InterfaceC7670k;
import p446w1.InterfaceC7679t;

/* JADX INFO: renamed from: F1.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0463a implements InterfaceC7679t {

    /* JADX INFO: renamed from: a */
    private final C0118I f1870a = new C0118I();

    /* JADX INFO: renamed from: d */
    private static C0003a m2159d(C0118I c0118i, int i8) {
        CharSequence charSequenceM2219r = null;
        C0003a.b bVarM2217p = null;
        while (i8 > 0) {
            AbstractC1315o.m5651e(i8 >= 8, "Incomplete vtt cue box header found.");
            int iM142C = c0118i.m142C();
            int iM142C2 = c0118i.m142C();
            int i9 = iM142C - 8;
            String strM336I = AbstractC0144e0.m336I(c0118i.m175g(), c0118i.m177h(), i9);
            c0118i.m180j0(i9);
            i8 = (i8 - 8) - i9;
            if (iM142C2 == 1937011815) {
                bVarM2217p = AbstractC0467e.m2217p(strM336I);
            } else if (iM142C2 == 1885436268) {
                charSequenceM2219r = AbstractC0467e.m2219r(null, strM336I.trim(), Collections.EMPTY_LIST);
            }
        }
        if (charSequenceM2219r == null) {
            charSequenceM2219r = "";
        }
        return bVarM2217p != null ? bVarM2217p.m18o(charSequenceM2219r).m4a() : AbstractC0467e.m2214m(charSequenceM2219r);
    }

    @Override // p446w1.InterfaceC7679t
    /* JADX INFO: renamed from: a */
    public /* synthetic */ InterfaceC7670k mo51a(byte[] bArr, int i8, int i9) {
        return AbstractC7678s.m35355a(this, bArr, i8, i9);
    }

    @Override // p446w1.InterfaceC7679t
    /* JADX INFO: renamed from: b */
    public void mo52b(byte[] bArr, int i8, int i9, InterfaceC7679t.b bVar, InterfaceC0157l interfaceC0157l) {
        this.f1870a.m176g0(bArr, i9 + i8);
        this.f1870a.m179i0(i8);
        ArrayList arrayList = new ArrayList();
        while (this.f1870a.m167b() > 0) {
            AbstractC1315o.m5651e(this.f1870a.m167b() >= 8, "Incomplete Mp4Webvtt Top Level box header found.");
            int iM142C = this.f1870a.m142C();
            if (this.f1870a.m142C() == 1987343459) {
                arrayList.add(m2159d(this.f1870a, iM142C - 8));
            } else {
                this.f1870a.m180j0(iM142C - 8);
            }
        }
        interfaceC0157l.accept(new C7664e(arrayList, -9223372036854775807L, -9223372036854775807L));
    }

    @Override // p446w1.InterfaceC7679t
    /* JADX INFO: renamed from: c */
    public int mo53c() {
        return 2;
    }

    @Override // p446w1.InterfaceC7679t
    public /* synthetic */ void reset() {
        AbstractC7678s.m35356b(this);
    }
}
