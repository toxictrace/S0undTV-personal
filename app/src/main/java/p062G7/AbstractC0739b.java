package p062G7;

import p017B7.InterfaceC0206a;
import p017B7.InterfaceC0210e;
import p071H7.AbstractC0980A;
import p071H7.AbstractC1005u;
import p071H7.C0995k;
import p071H7.C1006v;
import p071H7.C1008x;
import p071H7.C1010z;
import p071H7.EnumC0983D;
import p080I7.AbstractC1179b;
import p080I7.AbstractC1180c;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: G7.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0739b {

    /* JADX INFO: renamed from: d */
    public static final a f3216d = new a(null);

    /* JADX INFO: renamed from: a */
    private final C0741d f3217a;

    /* JADX INFO: renamed from: b */
    private final AbstractC1179b f3218b;

    /* JADX INFO: renamed from: c */
    private final C0995k f3219c;

    /* JADX INFO: renamed from: G7.b$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a extends AbstractC0739b {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        private a() {
            super(new C0741d(false, false, false, false, false, false, null, false, false, null, false, false, null, false, false, false, null, 131071, null), AbstractC1180c.m5226a(), null);
        }
    }

    public /* synthetic */ AbstractC0739b(C0741d c0741d, AbstractC1179b abstractC1179b, AbstractC6226h abstractC6226h) {
        this(c0741d, abstractC1179b);
    }

    /* JADX INFO: renamed from: a */
    public final Object m3485a(InterfaceC0206a interfaceC0206a, String str) {
        AbstractC6232n.m31003e(interfaceC0206a, "deserializer");
        AbstractC6232n.m31003e(str, "string");
        C1010z c1010zM4258a = AbstractC0980A.m4258a(this, str);
        Object objMo1948j = new C1008x(this, EnumC0983D.OBJ, c1010zM4258a, interfaceC0206a.mo758a(), null).mo1948j(interfaceC0206a);
        c1010zM4258a.m4302t();
        return objMo1948j;
    }

    /* JADX INFO: renamed from: b */
    public final String m3486b(InterfaceC0210e interfaceC0210e, Object obj) {
        AbstractC6232n.m31003e(interfaceC0210e, "serializer");
        C1006v c1006v = new C1006v();
        try {
            AbstractC1005u.m4374a(this, c1006v, interfaceC0210e, obj);
            return c1006v.toString();
        } finally {
            c1006v.m4378g();
        }
    }

    /* JADX INFO: renamed from: c */
    public final C0741d m3487c() {
        return this.f3217a;
    }

    /* JADX INFO: renamed from: d */
    public AbstractC1179b m3488d() {
        return this.f3218b;
    }

    /* JADX INFO: renamed from: e */
    public final C0995k m3489e() {
        return this.f3219c;
    }

    private AbstractC0739b(C0741d c0741d, AbstractC1179b abstractC1179b) {
        this.f3217a = c0741d;
        this.f3218b = abstractC1179b;
        this.f3219c = new C0995k();
    }
}
