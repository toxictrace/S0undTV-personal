package p212X4;

import android.os.Bundle;
import java.util.Locale;
import p176T4.InterfaceC2457a;
import p221Y4.C2969g;
import p230Z4.InterfaceC3114b;

/* JADX INFO: renamed from: X4.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C2864e implements InterfaceC2457a.b {

    /* JADX INFO: renamed from: a */
    private InterfaceC3114b f11914a;

    /* JADX INFO: renamed from: b */
    private InterfaceC3114b f11915b;

    C2864e() {
    }

    /* JADX INFO: renamed from: b */
    private static void m13404b(InterfaceC3114b interfaceC3114b, String str, Bundle bundle) {
        if (interfaceC3114b == null) {
            return;
        }
        interfaceC3114b.mo14219b(str, bundle);
    }

    /* JADX INFO: renamed from: c */
    private void m13405c(String str, Bundle bundle) {
        m13404b("clx".equals(bundle.getString("_o")) ? this.f11914a : this.f11915b, str, bundle);
    }

    @Override // p176T4.InterfaceC2457a.b
    /* JADX INFO: renamed from: a */
    public void mo11558a(int i8, Bundle bundle) {
        String string;
        C2969g.m13753f().m13760i(String.format(Locale.US, "Analytics listener received message. ID: %d, Extras: %s", Integer.valueOf(i8), bundle));
        if (bundle == null || (string = bundle.getString("name")) == null) {
            return;
        }
        Bundle bundle2 = bundle.getBundle("params");
        if (bundle2 == null) {
            bundle2 = new Bundle();
        }
        m13405c(string, bundle2);
    }

    /* JADX INFO: renamed from: d */
    public void m13406d(InterfaceC3114b interfaceC3114b) {
        this.f11915b = interfaceC3114b;
    }

    /* JADX INFO: renamed from: e */
    public void m13407e(InterfaceC3114b interfaceC3114b) {
        this.f11914a = interfaceC3114b;
    }
}
