package p080I7;

import java.util.List;
import p017B7.InterfaceC0207b;
import p169S6.AbstractC2370p;
import p305g7.AbstractC6226h;
import p361m7.InterfaceC6677b;

/* JADX INFO: renamed from: I7.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1179b {
    public /* synthetic */ AbstractC1179b(AbstractC6226h abstractC6226h) {
        this();
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC0207b m5225b(AbstractC1179b abstractC1179b, InterfaceC6677b interfaceC6677b, List list, int i8, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getContextual");
        }
        if ((i8 & 2) != 0) {
            list = AbstractC2370p.m11036j();
        }
        return abstractC1179b.mo5224a(interfaceC6677b, list);
    }

    /* JADX INFO: renamed from: a */
    public abstract InterfaceC0207b mo5224a(InterfaceC6677b interfaceC6677b, List list);

    private AbstractC1179b() {
    }
}
