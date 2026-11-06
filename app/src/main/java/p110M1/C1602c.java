package p110M1;

import android.content.Context;
import android.util.Log;
import p295f7.InterfaceC6123l;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: M1.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1602c {

    /* JADX INFO: renamed from: a */
    public static final C1602c f6916a = new C1602c();

    private C1602c() {
    }

    /* JADX INFO: renamed from: a */
    public final Object m7506a(Context context, String str, InterfaceC6123l interfaceC6123l) {
        AbstractC6232n.m31003e(context, "context");
        AbstractC6232n.m31003e(str, "tag");
        AbstractC6232n.m31003e(interfaceC6123l, "manager");
        try {
            return interfaceC6123l.mo103a(context);
        } catch (NoClassDefFoundError unused) {
            Log.d(str, "Unable to find adservices code, check manifest for uses-library tag, versionS=" + C1601b.f6913a.m7503b());
            return null;
        }
    }
}
