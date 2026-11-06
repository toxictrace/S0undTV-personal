package com.google.android.gms.measurement.internal;

import android.util.Log;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.n2 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC5265n2 implements Runnable {

    /* JADX INFO: renamed from: n */
    final /* synthetic */ int f22563n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ String f22564o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ Object f22565p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ Object f22566q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ Object f22567r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ C5289q2 f22568s;

    RunnableC5265n2(C5289q2 c5289q2, int i8, String str, Object obj, Object obj2, Object obj3) {
        this.f22563n = i8;
        this.f22564o = str;
        this.f22565p = obj;
        this.f22566q = obj2;
        this.f22567r = obj3;
        Objects.requireNonNull(c5289q2);
        this.f22568s = c5289q2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C5289q2 c5289q2 = this.f22568s;
        C5002E2 c5002e2M25423x = c5289q2.f21719a.m25423x();
        if (!c5002e2M25423x.m25170k()) {
            Log.println(6, c5289q2.m25597z(), "Persisted config not initialized. Not logging error/warn");
            return;
        }
        if (c5289q2.m25583D() == 0) {
            C5140X2 c5140x2 = c5289q2.f21719a;
            if (c5140x2.m25422w().m25530B()) {
                c5140x2.mo25156c();
                c5289q2.m25584E('C');
            } else {
                c5140x2.mo25156c();
                c5289q2.m25584E('c');
            }
        }
        if (c5289q2.m25585F() < 0) {
            c5289q2.f21719a.m25422w().m25529A();
            c5289q2.m25586G(133005L);
        }
        int i8 = this.f22563n;
        char cM25583D = c5289q2.m25583D();
        long jM25585F = c5289q2.m25585F();
        String str = this.f22564o;
        Object obj = this.f22565p;
        Object obj2 = this.f22566q;
        Object obj3 = this.f22567r;
        char cCharAt = "01VDIWEA?".charAt(i8);
        String strM25579A = C5289q2.m25579A(true, str, obj, obj2, obj3);
        int length = String.valueOf(cCharAt).length();
        StringBuilder sb = new StringBuilder(length + 1 + String.valueOf(cM25583D).length() + String.valueOf(jM25585F).length() + 1 + strM25579A.length());
        sb.append("2");
        sb.append(cCharAt);
        sb.append(cM25583D);
        sb.append(jM25585F);
        sb.append(":");
        sb.append(strM25579A);
        String string = sb.toString();
        if (string.length() > 1024) {
            string = str.substring(0, 1024);
        }
        C4986C2 c4986c2 = c5002e2M25423x.f21824e;
        if (c4986c2 != null) {
            c4986c2.m25188a(string, 1L);
        }
    }
}
