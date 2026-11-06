package p078I5;

import android.content.Context;
import android.os.Bundle;
import p205W6.InterfaceC2717e;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p389p7.AbstractC6924c;
import p389p7.C6922a;
import p389p7.EnumC6925d;

/* JADX INFO: renamed from: I5.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1139b implements InterfaceC1152o {

    /* JADX INFO: renamed from: b */
    private static final a f4523b = new a(null);

    /* JADX INFO: renamed from: a */
    private final Bundle f4524a;

    /* JADX INFO: renamed from: I5.b$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        private a() {
        }
    }

    public C1139b(Context context) {
        AbstractC6232n.m31003e(context, "appContext");
        Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
        this.f4524a = bundle == null ? Bundle.EMPTY : bundle;
    }

    @Override // p078I5.InterfaceC1152o
    /* JADX INFO: renamed from: a */
    public Boolean mo5086a() {
        if (this.f4524a.containsKey("firebase_sessions_enabled")) {
            return Boolean.valueOf(this.f4524a.getBoolean("firebase_sessions_enabled"));
        }
        return null;
    }

    @Override // p078I5.InterfaceC1152o
    /* JADX INFO: renamed from: b */
    public Object mo5087b(InterfaceC2717e interfaceC2717e) {
        return InterfaceC1152o.a.m5144a(this, interfaceC2717e);
    }

    @Override // p078I5.InterfaceC1152o
    /* JADX INFO: renamed from: c */
    public C6922a mo5088c() {
        if (this.f4524a.containsKey("firebase_sessions_sessions_restart_timeout")) {
            return C6922a.m32874i(AbstractC6924c.m32907o(this.f4524a.getInt("firebase_sessions_sessions_restart_timeout"), EnumC6925d.SECONDS));
        }
        return null;
    }

    @Override // p078I5.InterfaceC1152o
    /* JADX INFO: renamed from: d */
    public Double mo5089d() {
        if (this.f4524a.containsKey("firebase_sessions_sampling_rate")) {
            return Double.valueOf(this.f4524a.getDouble("firebase_sessions_sampling_rate"));
        }
        return null;
    }
}
