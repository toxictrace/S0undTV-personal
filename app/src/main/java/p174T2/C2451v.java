package p174T2;

import com.bumptech.glide.load.data.InterfaceC4439e;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p126O.InterfaceC1767e;
import p156R2.C2256i;
import p366n3.AbstractC6725k;

/* JADX INFO: renamed from: T2.v */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C2451v {

    /* JADX INFO: renamed from: a */
    private final Class f10356a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC1767e f10357b;

    /* JADX INFO: renamed from: c */
    private final List f10358c;

    /* JADX INFO: renamed from: d */
    private final String f10359d;

    public C2451v(Class cls, Class cls2, Class cls3, List list, InterfaceC1767e interfaceC1767e) {
        this.f10356a = cls;
        this.f10357b = interfaceC1767e;
        this.f10358c = (List) AbstractC6725k.m32301d(list);
        this.f10359d = "Failed LoadPath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    /* JADX INFO: renamed from: b */
    private InterfaceC2453x m11541b(InterfaceC4439e interfaceC4439e, C2256i c2256i, int i8, int i9, C2440k.a aVar, List list) throws C2448s {
        int size = this.f10358c.size();
        InterfaceC2453x interfaceC2453xM11475a = null;
        for (int i10 = 0; i10 < size; i10++) {
            try {
                interfaceC2453xM11475a = ((C2440k) this.f10358c.get(i10)).m11475a(interfaceC4439e, i8, i9, c2256i, aVar);
            } catch (C2448s e9) {
                list.add(e9);
            }
            if (interfaceC2453xM11475a != null) {
                break;
            }
        }
        if (interfaceC2453xM11475a != null) {
            return interfaceC2453xM11475a;
        }
        throw new C2448s(this.f10359d, new ArrayList(list));
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC2453x m11542a(InterfaceC4439e interfaceC4439e, C2256i c2256i, int i8, int i9, C2440k.a aVar) {
        List list = (List) AbstractC6725k.m32302e((List) this.f10357b.mo8435b());
        try {
            return m11541b(interfaceC4439e, c2256i, i8, i9, aVar, list);
        } finally {
            this.f10357b.mo8434a(list);
        }
    }

    public String toString() {
        return "LoadPath{decodePaths=" + Arrays.toString(this.f10358c.toArray()) + '}';
    }
}
