package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import p239a4.AbstractC3261n;
import p358m4.AbstractC6665w;
import p358m4.AbstractC6666x;
import p358m4.AbstractC6667y;
import p358m4.InterfaceC6654l;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.j2 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5233j2 {

    /* JADX INFO: renamed from: b */
    protected static final AtomicReference f22487b = new AtomicReference();

    /* JADX INFO: renamed from: c */
    protected static final AtomicReference f22488c = new AtomicReference();

    /* JADX INFO: renamed from: d */
    protected static final AtomicReference f22489d = new AtomicReference();

    /* JADX INFO: renamed from: a */
    private final InterfaceC6654l f22490a;

    public C5233j2(InterfaceC6654l interfaceC6654l) {
        this.f22490a = interfaceC6654l;
    }

    /* JADX INFO: renamed from: g */
    private static final String m25510g(String str, String[] strArr, String[] strArr2, AtomicReference atomicReference) {
        String str2;
        AbstractC3261n.m14643j(strArr);
        AbstractC3261n.m14643j(strArr2);
        AbstractC3261n.m14643j(atomicReference);
        AbstractC3261n.m14634a(strArr.length == strArr2.length);
        for (int i8 = 0; i8 < strArr.length; i8++) {
            if (Objects.equals(str, strArr[i8])) {
                synchronized (atomicReference) {
                    try {
                        String[] strArr3 = (String[]) atomicReference.get();
                        if (strArr3 == null) {
                            strArr3 = new String[strArr2.length];
                            atomicReference.set(strArr3);
                        }
                        str2 = strArr3[i8];
                        if (str2 == null) {
                            str2 = strArr2[i8] + "(" + strArr[i8] + ")";
                            strArr3[i8] = str2;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return str2;
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: a */
    protected final String m25511a(String str) {
        if (str == null) {
            return null;
        }
        return !this.f22490a.mo25254a() ? str : m25510g(str, AbstractC6665w.f29343c, AbstractC6665w.f29341a, f22487b);
    }

    /* JADX INFO: renamed from: b */
    protected final String m25512b(String str) {
        if (str == null) {
            return null;
        }
        return !this.f22490a.mo25254a() ? str : m25510g(str, AbstractC6666x.f29346b, AbstractC6666x.f29345a, f22488c);
    }

    /* JADX INFO: renamed from: c */
    protected final String m25513c(String str) {
        if (str == null) {
            return null;
        }
        if (!this.f22490a.mo25254a()) {
            return str;
        }
        if (!str.startsWith("_exp_")) {
            return m25510g(str, AbstractC6667y.f29350b, AbstractC6667y.f29349a, f22489d);
        }
        return "experiment_id(" + str + ")";
    }

    /* JADX INFO: renamed from: d */
    protected final String m25514d(C5015G c5015g) {
        String string;
        InterfaceC6654l interfaceC6654l = this.f22490a;
        if (!interfaceC6654l.mo25254a()) {
            return c5015g.toString();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("origin=");
        sb.append(c5015g.f21874p);
        sb.append(",name=");
        sb.append(m25511a(c5015g.f21872n));
        sb.append(",params=");
        C4999E c4999e = c5015g.f21873o;
        if (c4999e == null) {
            string = null;
        } else {
            string = !interfaceC6654l.mo25254a() ? c4999e.toString() : m25515e(c4999e.m25218o());
        }
        sb.append(string);
        return sb.toString();
    }

    /* JADX INFO: renamed from: e */
    protected final String m25515e(Bundle bundle) {
        String strM25516f;
        if (bundle == null) {
            return null;
        }
        if (!this.f22490a.mo25254a()) {
            return bundle.toString();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Bundle[{");
        for (String str : bundle.keySet()) {
            if (sb.length() != 8) {
                sb.append(", ");
            }
            sb.append(m25512b(str));
            sb.append("=");
            Object obj = bundle.get(str);
            if (obj instanceof Bundle) {
                strM25516f = m25516f(new Object[]{obj});
            } else if (obj instanceof Object[]) {
                strM25516f = m25516f((Object[]) obj);
            } else {
                strM25516f = obj instanceof ArrayList ? m25516f(((ArrayList) obj).toArray()) : String.valueOf(obj);
            }
            sb.append(strM25516f);
        }
        sb.append("}]");
        return sb.toString();
    }

    /* JADX INFO: renamed from: f */
    protected final String m25516f(Object[] objArr) {
        if (objArr == null) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (Object obj : objArr) {
            String strM25515e = obj instanceof Bundle ? m25515e((Bundle) obj) : String.valueOf(obj);
            if (strM25515e != null) {
                if (sb.length() != 1) {
                    sb.append(", ");
                }
                sb.append(strM25515e);
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
