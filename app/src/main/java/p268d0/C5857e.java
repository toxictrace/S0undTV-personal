package p268d0;

import java.io.File;
import java.util.List;
import p216Y.C2914j;
import p216Y.InterfaceC2898J;
import p216Y.InterfaceC2913i;
import p225Z.C2985b;
import p235a0.C3135d;
import p264c7.AbstractC4378h;
import p276d8.AbstractC5932l;
import p276d8.C5906U;
import p295f7.InterfaceC6112a;
import p305g7.AbstractC6232n;
import p305g7.AbstractC6233o;
import p398q7.InterfaceC7001O;

/* JADX INFO: renamed from: d0.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5857e {

    /* JADX INFO: renamed from: a */
    public static final C5857e f26278a = new C5857e();

    /* JADX INFO: renamed from: d0.e$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a extends AbstractC6233o implements InterfaceC6112a {

        /* JADX INFO: renamed from: o */
        final /* synthetic */ InterfaceC6112a f26279o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InterfaceC6112a interfaceC6112a) {
            super(0);
            this.f26279o = interfaceC6112a;
        }

        @Override // p295f7.InterfaceC6112a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final C5906U mo1354c() {
            File file = (File) this.f26279o.mo1354c();
            if (AbstractC6232n.m30999a(AbstractC4378h.m22955e(file), "preferences_pb")) {
                C5906U.a aVar = C5906U.f26374o;
                File absoluteFile = file.getAbsoluteFile();
                AbstractC6232n.m31002d(absoluteFile, "file.absoluteFile");
                return C5906U.a.m29611d(aVar, absoluteFile, false, 1, null);
            }
            throw new IllegalStateException(("File extension for file: " + file + " does not match required extension for Preferences file: preferences_pb").toString());
        }
    }

    private C5857e() {
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC2913i m29398a(InterfaceC2898J interfaceC2898J, C2985b c2985b, List list, InterfaceC7001O interfaceC7001O) {
        AbstractC6232n.m31003e(interfaceC2898J, "storage");
        AbstractC6232n.m31003e(list, "migrations");
        AbstractC6232n.m31003e(interfaceC7001O, "scope");
        return new C5856d(C2914j.f12043a.m13526b(interfaceC2898J, c2985b, list, interfaceC7001O));
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC2913i m29399b(C2985b c2985b, List list, InterfaceC7001O interfaceC7001O, InterfaceC6112a interfaceC6112a) {
        AbstractC6232n.m31003e(list, "migrations");
        AbstractC6232n.m31003e(interfaceC7001O, "scope");
        AbstractC6232n.m31003e(interfaceC6112a, "produceFile");
        return new C5856d(m29398a(new C3135d(AbstractC5932l.f26469o, C5862j.f26284a, null, new a(interfaceC6112a), 4, null), c2985b, list, interfaceC7001O));
    }
}
