package p087J5;

import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.List;
import p194V4.C2614c;
import p194V4.InterfaceC2616e;
import p194V4.InterfaceC2619h;
import p194V4.InterfaceC2621j;

/* JADX INFO: renamed from: J5.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C1325b implements InterfaceC2621j {
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Object m5702b(String str, C2614c c2614c, InterfaceC2616e interfaceC2616e) {
        try {
            AbstractC1326c.m5705b(str);
            return c2614c.m12333h().mo74a(interfaceC2616e);
        } finally {
            AbstractC1326c.m5704a();
        }
    }

    @Override // p194V4.InterfaceC2621j
    /* JADX INFO: renamed from: a */
    public List mo5703a(ComponentRegistrar componentRegistrar) {
        ArrayList arrayList = new ArrayList();
        for (final C2614c c2614cM12340r : componentRegistrar.getComponents()) {
            final String strM12334i = c2614cM12340r.m12334i();
            if (strM12334i != null) {
                c2614cM12340r = c2614cM12340r.m12340r(new InterfaceC2619h() { // from class: J5.a
                    @Override // p194V4.InterfaceC2619h
                    /* JADX INFO: renamed from: a */
                    public final Object mo74a(InterfaceC2616e interfaceC2616e) {
                        return C1325b.m5702b(strM12334i, c2614cM12340r, interfaceC2616e);
                    }
                });
            }
            arrayList.add(c2614cM12340r);
        }
        return arrayList;
    }
}
