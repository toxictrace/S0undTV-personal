package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.Iterator;
import p239a4.AbstractC3261n;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.B */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4975B {

    /* JADX INFO: renamed from: a */
    final String f21733a;

    /* JADX INFO: renamed from: b */
    final String f21734b;

    /* JADX INFO: renamed from: c */
    final String f21735c;

    /* JADX INFO: renamed from: d */
    final long f21736d;

    /* JADX INFO: renamed from: e */
    final long f21737e;

    /* JADX INFO: renamed from: f */
    final C4999E f21738f;

    C4975B(C5140X2 c5140x2, String str, String str2, String str3, long j8, long j9, Bundle bundle) {
        C4999E c4999e;
        AbstractC3261n.m14637d(str2);
        AbstractC3261n.m14637d(str3);
        this.f21733a = str2;
        this.f21734b = str3;
        this.f21735c = true == TextUtils.isEmpty(str) ? null : str;
        this.f21736d = j8;
        this.f21737e = j9;
        if (j9 != 0 && j9 > j8) {
            c5140x2.mo25154a().m25590r().m25571b("Event created with reverse previous/current timestamps. appId", C5289q2.m25582x(str2));
        }
        if (bundle == null || bundle.isEmpty()) {
            c4999e = new C4999E(new Bundle());
        } else {
            Bundle bundle2 = new Bundle(bundle);
            Iterator<String> it = bundle2.keySet().iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (next == null) {
                    c5140x2.mo25154a().m25587o().m25570a("Param name can't be null");
                    it.remove();
                } else {
                    Object objM26142s = c5140x2.m25397C().m26142s(next, bundle2.get(next));
                    if (objM26142s == null) {
                        c5140x2.mo25154a().m25590r().m25571b("Param value can't be null", c5140x2.m25398D().m25512b(next));
                        it.remove();
                    } else {
                        c5140x2.m25397C().m26104A(bundle2, next, objM26142s);
                    }
                }
            }
            c4999e = new C4999E(bundle2);
        }
        this.f21738f = c4999e;
    }

    /* JADX INFO: renamed from: a */
    final C4975B m25166a(C5140X2 c5140x2, long j8) {
        return new C4975B(c5140x2, this.f21735c, this.f21733a, this.f21734b, this.f21736d, j8, this.f21738f);
    }

    public final String toString() {
        String string = this.f21738f.toString();
        String str = this.f21733a;
        int length = String.valueOf(str).length();
        String str2 = this.f21734b;
        StringBuilder sb = new StringBuilder(length + 22 + String.valueOf(str2).length() + 10 + string.length() + 1);
        sb.append("Event{appId='");
        sb.append(str);
        sb.append("', name='");
        sb.append(str2);
        sb.append("', params=");
        sb.append(string);
        sb.append("}");
        return sb.toString();
    }

    private C4975B(C5140X2 c5140x2, String str, String str2, String str3, long j8, long j9, C4999E c4999e) {
        AbstractC3261n.m14637d(str2);
        AbstractC3261n.m14637d(str3);
        AbstractC3261n.m14643j(c4999e);
        this.f21733a = str2;
        this.f21734b = str3;
        this.f21735c = true == TextUtils.isEmpty(str) ? null : str;
        this.f21736d = j8;
        this.f21737e = j9;
        if (j9 != 0 && j9 > j8) {
            c5140x2.mo25154a().m25590r().m25572c("Event created with reverse previous/current timestamps. appId, name", C5289q2.m25582x(str2), C5289q2.m25582x(str3));
        }
        this.f21738f = c4999e;
    }
}
