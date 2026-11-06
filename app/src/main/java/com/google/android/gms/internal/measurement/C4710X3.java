package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.database.ContentObserver;
import android.util.Log;
import p027D.AbstractC0278f;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.X3 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C4710X3 implements InterfaceC4686U3 {

    /* JADX INFO: renamed from: d */
    private static C4710X3 f21256d;

    /* JADX INFO: renamed from: a */
    private final Context f21257a;

    /* JADX INFO: renamed from: b */
    private final ContentObserver f21258b;

    /* JADX INFO: renamed from: c */
    private boolean f21259c;

    private C4710X3() {
        this.f21259c = false;
        this.f21257a = null;
        this.f21258b = null;
    }

    /* JADX INFO: renamed from: b */
    static C4710X3 m24068b(Context context) {
        C4710X3 c4710x3;
        synchronized (C4710X3.class) {
            try {
                if (f21256d == null) {
                    f21256d = AbstractC0278f.m1215b(context, "com.google.android.providers.gsf.permission.READ_GSERVICES") == 0 ? new C4710X3(context) : new C4710X3();
                }
                C4710X3 c4710x4 = f21256d;
                if (c4710x4 != null && c4710x4.f21258b != null && !c4710x4.f21259c) {
                    try {
                        context.getContentResolver().registerContentObserver(AbstractC4535D3.f20928a, true, f21256d.f21258b);
                        ((C4710X3) AbstractC1315o.m5662p(f21256d)).f21259c = true;
                    } catch (SecurityException e9) {
                        Log.e("GservicesLoader", "Unable to register Gservices content observer", e9);
                    }
                }
                c4710x3 = (C4710X3) AbstractC1315o.m5662p(f21256d);
            } catch (Throwable th) {
                throw th;
            }
        }
        return c4710x3;
    }

    /* JADX INFO: renamed from: d */
    static synchronized void m24069d() {
        Context context;
        try {
            C4710X3 c4710x3 = f21256d;
            if (c4710x3 != null && (context = c4710x3.f21257a) != null && c4710x3.f21258b != null && c4710x3.f21259c) {
                context.getContentResolver().unregisterContentObserver(f21256d.f21258b);
            }
            f21256d = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4686U3
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final String mo23946a(final String str) {
        Context context = this.f21257a;
        if (context != null && !AbstractC4598K3.m23746b(context)) {
            try {
                return (String) AbstractC4678T3.m24005a(new InterfaceC4669S3() { // from class: com.google.android.gms.internal.measurement.W3
                    @Override // com.google.android.gms.internal.measurement.InterfaceC4669S3
                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ Object mo23874a() {
                        return this.f21250a.m24071e(str);
                    }
                });
            } catch (IllegalStateException | NullPointerException | SecurityException e9) {
                Log.e("GservicesLoader", "Unable to read GServices for: ".concat(str), e9);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    final /* synthetic */ String m24071e(String str) {
        return AbstractC4526C3.m23567a(((Context) AbstractC1315o.m5662p(this.f21257a)).getContentResolver(), str, null);
    }

    private C4710X3(Context context) {
        this.f21259c = false;
        this.f21257a = context;
        this.f21258b = new C4694V3(this, null);
    }
}
