package p080I7;

import android.support.v4.media.session.AbstractC3307b;
import androidx.activity.AbstractC3325r;
import java.util.List;
import java.util.Map;
import p017B7.InterfaceC0207b;
import p305g7.AbstractC6232n;
import p361m7.InterfaceC6677b;

/* JADX INFO: renamed from: I7.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1178a extends AbstractC1179b {

    /* JADX INFO: renamed from: a */
    private final Map f4700a;

    /* JADX INFO: renamed from: b */
    public final Map f4701b;

    /* JADX INFO: renamed from: c */
    private final Map f4702c;

    /* JADX INFO: renamed from: d */
    private final Map f4703d;

    /* JADX INFO: renamed from: e */
    private final Map f4704e;

    /* JADX INFO: renamed from: f */
    private final boolean f4705f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1178a(Map map, Map map2, Map map3, Map map4, Map map5, boolean z8) {
        super(null);
        AbstractC6232n.m31003e(map, "class2ContextualFactory");
        AbstractC6232n.m31003e(map2, "polyBase2Serializers");
        AbstractC6232n.m31003e(map3, "polyBase2DefaultSerializerProvider");
        AbstractC6232n.m31003e(map4, "polyBase2NamedSerializers");
        AbstractC6232n.m31003e(map5, "polyBase2DefaultDeserializerProvider");
        this.f4700a = map;
        this.f4701b = map2;
        this.f4702c = map3;
        this.f4703d = map4;
        this.f4704e = map5;
        this.f4705f = z8;
    }

    @Override // p080I7.AbstractC1179b
    /* JADX INFO: renamed from: a */
    public InterfaceC0207b mo5224a(InterfaceC6677b interfaceC6677b, List list) {
        AbstractC6232n.m31003e(interfaceC6677b, "kClass");
        AbstractC6232n.m31003e(list, "typeArgumentsSerializers");
        AbstractC3307b.m14783a(this.f4700a.get(interfaceC6677b));
        if (AbstractC3325r.m14835a(null)) {
            throw null;
        }
        return null;
    }
}
