package com.google.android.gms.measurement.internal;

import android.text.TextUtils;
import android.util.Log;
import p239a4.AbstractC3261n;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.q2 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5289q2 extends AbstractC4979B3 {

    /* JADX INFO: renamed from: c */
    private char f22616c;

    /* JADX INFO: renamed from: d */
    private long f22617d;

    /* JADX INFO: renamed from: e */
    private String f22618e;

    /* JADX INFO: renamed from: f */
    private final C5273o2 f22619f;

    /* JADX INFO: renamed from: g */
    private final C5273o2 f22620g;

    /* JADX INFO: renamed from: h */
    private final C5273o2 f22621h;

    /* JADX INFO: renamed from: i */
    private final C5273o2 f22622i;

    /* JADX INFO: renamed from: j */
    private final C5273o2 f22623j;

    /* JADX INFO: renamed from: k */
    private final C5273o2 f22624k;

    /* JADX INFO: renamed from: l */
    private final C5273o2 f22625l;

    /* JADX INFO: renamed from: m */
    private final C5273o2 f22626m;

    /* JADX INFO: renamed from: n */
    private final C5273o2 f22627n;

    C5289q2(C5140X2 c5140x2) {
        super(c5140x2);
        this.f22616c = (char) 0;
        this.f22617d = -1L;
        this.f22619f = new C5273o2(this, 6, false, false);
        this.f22620g = new C5273o2(this, 6, true, false);
        this.f22621h = new C5273o2(this, 6, false, true);
        this.f22622i = new C5273o2(this, 5, false, false);
        this.f22623j = new C5273o2(this, 5, true, false);
        this.f22624k = new C5273o2(this, 5, false, true);
        this.f22625l = new C5273o2(this, 4, false, false);
        this.f22626m = new C5273o2(this, 3, false, false);
        this.f22627n = new C5273o2(this, 2, false, false);
    }

    /* JADX INFO: renamed from: A */
    static String m25579A(boolean z8, String str, Object obj, Object obj2, Object obj3) {
        String strM25580B = m25580B(z8, obj);
        String strM25580B2 = m25580B(z8, obj2);
        String strM25580B3 = m25580B(z8, obj3);
        StringBuilder sb = new StringBuilder();
        String str2 = "";
        if (str == null) {
            str = "";
        }
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
            str2 = ": ";
        }
        String str3 = ", ";
        if (!TextUtils.isEmpty(strM25580B)) {
            sb.append(str2);
            sb.append(strM25580B);
            str2 = ", ";
        }
        if (TextUtils.isEmpty(strM25580B2)) {
            str3 = str2;
        } else {
            sb.append(str2);
            sb.append(strM25580B2);
        }
        if (!TextUtils.isEmpty(strM25580B3)) {
            sb.append(str3);
            sb.append(strM25580B3);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: B */
    static String m25580B(boolean z8, Object obj) {
        String className;
        if (obj == null) {
            return "";
        }
        if (obj instanceof Integer) {
            obj = Long.valueOf(((Integer) obj).intValue());
        }
        if (obj instanceof Long) {
            if (!z8) {
                return obj.toString();
            }
            Long l8 = (Long) obj;
            if (Math.abs(l8.longValue()) < 100) {
                return obj.toString();
            }
            char cCharAt = obj.toString().charAt(0);
            String strValueOf = String.valueOf(Math.abs(l8.longValue()));
            long jRound = Math.round(Math.pow(10.0d, strValueOf.length() - 1));
            long jRound2 = Math.round(Math.pow(10.0d, strValueOf.length()) - 1.0d);
            int length = String.valueOf(jRound).length();
            String str = cCharAt == '-' ? "-" : "";
            StringBuilder sb = new StringBuilder(str.length() + length + 3 + str.length() + String.valueOf(jRound2).length());
            sb.append(str);
            sb.append(jRound);
            sb.append("...");
            sb.append(str);
            sb.append(jRound2);
            return sb.toString();
        }
        if (obj instanceof Boolean) {
            return obj.toString();
        }
        if (!(obj instanceof Throwable)) {
            if (obj instanceof C5281p2) {
                return ((C5281p2) obj).m25578a();
            }
            return z8 ? "-" : obj.toString();
        }
        Throwable th = (Throwable) obj;
        StringBuilder sb2 = new StringBuilder(z8 ? th.getClass().getName() : th.toString());
        String strM25581C = m25581C(C5140X2.class.getCanonicalName());
        for (StackTraceElement stackTraceElement : th.getStackTrace()) {
            if (!stackTraceElement.isNativeMethod() && (className = stackTraceElement.getClassName()) != null && m25581C(className).equals(strM25581C)) {
                sb2.append(": ");
                sb2.append(stackTraceElement);
                break;
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: C */
    static String m25581C(String str) {
        int iLastIndexOf;
        return (TextUtils.isEmpty(str) || (iLastIndexOf = str.lastIndexOf(46)) == -1) ? "" : str.substring(0, iLastIndexOf);
    }

    /* JADX INFO: renamed from: x */
    protected static Object m25582x(String str) {
        if (str == null) {
            return null;
        }
        return new C5281p2(str);
    }

    /* JADX INFO: renamed from: D */
    final /* synthetic */ char m25583D() {
        return this.f22616c;
    }

    /* JADX INFO: renamed from: E */
    final /* synthetic */ void m25584E(char c9) {
        this.f22616c = c9;
    }

    /* JADX INFO: renamed from: F */
    final /* synthetic */ long m25585F() {
        return this.f22617d;
    }

    /* JADX INFO: renamed from: G */
    final /* synthetic */ void m25586G(long j8) {
        this.f22617d = 133005L;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC4979B3
    /* JADX INFO: renamed from: i */
    protected final boolean mo25148i() {
        return false;
    }

    /* JADX INFO: renamed from: o */
    public final C5273o2 m25587o() {
        return this.f22619f;
    }

    /* JADX INFO: renamed from: p */
    public final C5273o2 m25588p() {
        return this.f22620g;
    }

    /* JADX INFO: renamed from: q */
    public final C5273o2 m25589q() {
        return this.f22621h;
    }

    /* JADX INFO: renamed from: r */
    public final C5273o2 m25590r() {
        return this.f22622i;
    }

    /* JADX INFO: renamed from: s */
    public final C5273o2 m25591s() {
        return this.f22623j;
    }

    /* JADX INFO: renamed from: t */
    public final C5273o2 m25592t() {
        return this.f22624k;
    }

    /* JADX INFO: renamed from: u */
    public final C5273o2 m25593u() {
        return this.f22625l;
    }

    /* JADX INFO: renamed from: v */
    public final C5273o2 m25594v() {
        return this.f22626m;
    }

    /* JADX INFO: renamed from: w */
    public final C5273o2 m25595w() {
        return this.f22627n;
    }

    /* JADX INFO: renamed from: y */
    protected final void m25596y(int i8, boolean z8, boolean z9, String str, Object obj, Object obj2, Object obj3) {
        if (!z8 && Log.isLoggable(m25597z(), i8)) {
            Log.println(i8, m25597z(), m25579A(false, str, obj, obj2, obj3));
        }
        if (z9 || i8 < 5) {
            return;
        }
        AbstractC3261n.m14643j(str);
        C5112T2 c5112t2M25395A = this.f21719a.m25395A();
        if (c5112t2M25395A == null) {
            Log.println(6, m25597z(), "Scheduler not set. Not logging error/warn");
        } else {
            if (!c5112t2M25395A.m25170k()) {
                Log.println(6, m25597z(), "Scheduler not initialized. Not logging error/warn");
                return;
            }
            if (i8 >= 9) {
                i8 = 8;
            }
            c5112t2M25395A.m25375t(new RunnableC5265n2(this, i8, str, obj, obj2, obj3));
        }
    }

    /* JADX INFO: renamed from: z */
    protected final String m25597z() {
        String str;
        synchronized (this) {
            try {
                if (this.f22618e == null) {
                    this.f22618e = this.f21719a.m25422w().m25553u();
                }
                AbstractC3261n.m14643j(this.f22618e);
                str = this.f22618e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }
}
