package p200W1;

import java.util.List;
import p160R6.C2267A;
import p169S6.AbstractC2370p;
import p227Z1.AbstractC3040a;
import p227Z1.InterfaceC3041b;
import p227Z1.InterfaceC3044e;
import p275d7.AbstractC5886a;
import p305g7.AbstractC6232n;
import p379o7.AbstractC6817n;

/* JADX INFO: renamed from: W1.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract /* synthetic */ class AbstractC2667c {
    /* JADX INFO: renamed from: a */
    public static final void m12590a(InterfaceC3041b interfaceC3041b) {
        AbstractC6232n.m31003e(interfaceC3041b, "connection");
        List listC = AbstractC2370p.m11029c();
        InterfaceC3044e interfaceC3044eMo11331b1 = interfaceC3041b.mo11331b1("SELECT name FROM sqlite_master WHERE type = 'trigger'");
        while (interfaceC3044eMo11331b1.mo11340U0()) {
            try {
                listC.add(interfaceC3044eMo11331b1.mo11345x0(0));
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC5886a.m29544a(interfaceC3044eMo11331b1, th);
                    throw th2;
                }
            }
        }
        C2267A c2267a = C2267A.f9604a;
        AbstractC5886a.m29544a(interfaceC3044eMo11331b1, null);
        for (String str : AbstractC2370p.m11027a(listC)) {
            if (AbstractC6817n.m32633N(str, "room_fts_content_sync_", false, 2, null)) {
                AbstractC3040a.m14027a(interfaceC3041b, "DROP TRIGGER IF EXISTS " + str);
            }
        }
    }
}
