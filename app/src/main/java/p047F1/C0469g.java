package p047F1;

import android.text.TextUtils;
import java.util.ArrayList;
import p010B0.C0118I;
import p010B0.InterfaceC0157l;
import p446w1.AbstractC7668i;
import p446w1.AbstractC7678s;
import p446w1.InterfaceC7670k;
import p446w1.InterfaceC7679t;
import p463y0.C7849G;

/* JADX INFO: renamed from: F1.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0469g implements InterfaceC7679t {

    /* JADX INFO: renamed from: a */
    private final C0118I f1919a = new C0118I();

    /* JADX INFO: renamed from: b */
    private final C0464b f1920b = new C0464b();

    /* JADX INFO: renamed from: d */
    private static int m2240d(C0118I c0118i) {
        int i8 = -1;
        int iM177h = 0;
        while (i8 == -1) {
            iM177h = c0118i.m177h();
            String strM144E = c0118i.m144E();
            if (strM144E == null) {
                i8 = 0;
            } else if ("STYLE".equals(strM144E)) {
                i8 = 2;
            } else {
                i8 = strM144E.startsWith("NOTE") ? 1 : 3;
            }
        }
        c0118i.m179i0(iM177h);
        return i8;
    }

    /* JADX INFO: renamed from: e */
    private static void m2241e(C0118I c0118i) {
        while (!TextUtils.isEmpty(c0118i.m144E())) {
        }
    }

    @Override // p446w1.InterfaceC7679t
    /* JADX INFO: renamed from: a */
    public /* synthetic */ InterfaceC7670k mo51a(byte[] bArr, int i8, int i9) {
        return AbstractC7678s.m35355a(this, bArr, i8, i9);
    }

    @Override // p446w1.InterfaceC7679t
    /* JADX INFO: renamed from: b */
    public void mo52b(byte[] bArr, int i8, int i9, InterfaceC7679t.b bVar, InterfaceC0157l interfaceC0157l) {
        C0466d c0466dM2215n;
        this.f1919a.m176g0(bArr, i9 + i8);
        this.f1919a.m179i0(i8);
        ArrayList arrayList = new ArrayList();
        try {
            AbstractC0470h.m2246e(this.f1919a);
            while (!TextUtils.isEmpty(this.f1919a.m144E())) {
            }
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                int iM2240d = m2240d(this.f1919a);
                if (iM2240d == 0) {
                    AbstractC7668i.m35338c(new C0472j(arrayList2), bVar, interfaceC0157l);
                    return;
                }
                if (iM2240d == 1) {
                    m2241e(this.f1919a);
                } else if (iM2240d == 2) {
                    if (!arrayList2.isEmpty()) {
                        throw new IllegalArgumentException("A style block was found after the first cue.");
                    }
                    this.f1919a.m144E();
                    arrayList.addAll(this.f1920b.m2173d(this.f1919a));
                } else if (iM2240d == 3 && (c0466dM2215n = AbstractC0467e.m2215n(this.f1919a, arrayList)) != null) {
                    arrayList2.add(c0466dM2215n);
                }
            }
        } catch (C7849G e9) {
            throw new IllegalArgumentException(e9);
        }
    }

    @Override // p446w1.InterfaceC7679t
    /* JADX INFO: renamed from: c */
    public int mo53c() {
        return 1;
    }

    @Override // p446w1.InterfaceC7679t
    public /* synthetic */ void reset() {
        AbstractC7678s.m35356b(this);
    }
}
