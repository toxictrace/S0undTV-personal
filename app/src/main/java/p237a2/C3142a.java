package p237a2;

import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: a2.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3142a implements InterfaceC3148g {

    /* JADX INFO: renamed from: p */
    public static final a f12945p = new a(null);

    /* JADX INFO: renamed from: n */
    private final String f12946n;

    /* JADX INFO: renamed from: o */
    private final Object[] f12947o;

    /* JADX INFO: renamed from: a2.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: renamed from: a */
        private final void m14288a(InterfaceC3147f interfaceC3147f, int i8, Object obj) {
            if (obj == null) {
                interfaceC3147f.mo10403h(i8);
                return;
            }
            if (obj instanceof byte[]) {
                interfaceC3147f.mo10404j0(i8, (byte[]) obj);
                return;
            }
            if (obj instanceof Float) {
                interfaceC3147f.mo10399K(i8, ((Number) obj).floatValue());
                return;
            }
            if (obj instanceof Double) {
                interfaceC3147f.mo10399K(i8, ((Number) obj).doubleValue());
                return;
            }
            if (obj instanceof Long) {
                interfaceC3147f.mo10402g(i8, ((Number) obj).longValue());
                return;
            }
            if (obj instanceof Integer) {
                interfaceC3147f.mo10402g(i8, ((Number) obj).intValue());
                return;
            }
            if (obj instanceof Short) {
                interfaceC3147f.mo10402g(i8, ((Number) obj).shortValue());
                return;
            }
            if (obj instanceof Byte) {
                interfaceC3147f.mo10402g(i8, ((Number) obj).byteValue());
                return;
            }
            if (obj instanceof String) {
                interfaceC3147f.mo10398C(i8, (String) obj);
                return;
            }
            if (obj instanceof Boolean) {
                interfaceC3147f.mo10402g(i8, ((Boolean) obj).booleanValue() ? 1L : 0L);
                return;
            }
            throw new IllegalArgumentException("Cannot bind " + obj + " at index " + i8 + " Supported types: Null, ByteArray, Float, Double, Long, Int, Short, Byte, String");
        }

        /* JADX INFO: renamed from: b */
        public final void m14289b(InterfaceC3147f interfaceC3147f, Object[] objArr) {
            AbstractC6232n.m31003e(interfaceC3147f, "statement");
            if (objArr == null) {
                return;
            }
            int length = objArr.length;
            int i8 = 0;
            while (i8 < length) {
                Object obj = objArr[i8];
                i8++;
                m14288a(interfaceC3147f, i8, obj);
            }
        }

        private a() {
        }
    }

    public C3142a(String str, Object[] objArr) {
        AbstractC6232n.m31003e(str, "query");
        this.f12946n = str;
        this.f12947o = objArr;
    }

    @Override // p237a2.InterfaceC3148g
    /* JADX INFO: renamed from: a */
    public void mo10400a(InterfaceC3147f interfaceC3147f) {
        AbstractC6232n.m31003e(interfaceC3147f, "statement");
        f12945p.m14289b(interfaceC3147f, this.f12947o);
    }

    @Override // p237a2.InterfaceC3148g
    /* JADX INFO: renamed from: b */
    public String mo10401b() {
        return this.f12946n;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C3142a(String str) {
        this(str, null);
        AbstractC6232n.m31003e(str, "query");
    }
}
