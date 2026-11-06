package p183U2;

import android.graphics.Bitmap;
import android.os.Build;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;
import p366n3.AbstractC6726l;

/* JADX INFO: renamed from: U2.n */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C2541n implements InterfaceC2538k {

    /* JADX INFO: renamed from: d */
    private static final Bitmap.Config[] f10818d;

    /* JADX INFO: renamed from: e */
    private static final Bitmap.Config[] f10819e;

    /* JADX INFO: renamed from: f */
    private static final Bitmap.Config[] f10820f;

    /* JADX INFO: renamed from: g */
    private static final Bitmap.Config[] f10821g;

    /* JADX INFO: renamed from: h */
    private static final Bitmap.Config[] f10822h;

    /* JADX INFO: renamed from: a */
    private final c f10823a = new c();

    /* JADX INFO: renamed from: b */
    private final C2534g f10824b = new C2534g();

    /* JADX INFO: renamed from: c */
    private final Map f10825c = new HashMap();

    /* JADX INFO: renamed from: U2.n$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f10826a;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            f10826a = iArr;
            try {
                iArr[Bitmap.Config.ARGB_8888.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10826a[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10826a[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f10826a[Bitmap.Config.ALPHA_8.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: U2.n$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b implements InterfaceC2539l {

        /* JADX INFO: renamed from: a */
        private final c f10827a;

        /* JADX INFO: renamed from: b */
        int f10828b;

        /* JADX INFO: renamed from: c */
        private Bitmap.Config f10829c;

        public b(c cVar) {
            this.f10827a = cVar;
        }

        @Override // p183U2.InterfaceC2539l
        /* JADX INFO: renamed from: a */
        public void mo12090a() {
            this.f10827a.m12058c(this);
        }

        /* JADX INFO: renamed from: b */
        public void m12119b(int i8, Bitmap.Config config) {
            this.f10828b = i8;
            this.f10829c = config;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (this.f10828b == bVar.f10828b && AbstractC6726l.m32308e(this.f10829c, bVar.f10829c)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            int i8 = this.f10828b * 31;
            Bitmap.Config config = this.f10829c;
            return i8 + (config != null ? config.hashCode() : 0);
        }

        public String toString() {
            return C2541n.m12116h(this.f10828b, this.f10829c);
        }
    }

    /* JADX INFO: renamed from: U2.n$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class c extends AbstractC2530c {
        c() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p183U2.AbstractC2530c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public b mo12056a() {
            return new b(this);
        }

        /* JADX INFO: renamed from: e */
        public b m12121e(int i8, Bitmap.Config config) {
            b bVar = (b) m12057b();
            bVar.m12119b(i8, config);
            return bVar;
        }
    }

    static {
        Bitmap.Config[] configArr = {Bitmap.Config.ARGB_8888, null};
        if (Build.VERSION.SDK_INT >= 26) {
            configArr = (Bitmap.Config[]) Arrays.copyOf(configArr, 3);
            configArr[configArr.length - 1] = Bitmap.Config.RGBA_F16;
        }
        f10818d = configArr;
        f10819e = configArr;
        f10820f = new Bitmap.Config[]{Bitmap.Config.RGB_565};
        f10821g = new Bitmap.Config[]{Bitmap.Config.ARGB_4444};
        f10822h = new Bitmap.Config[]{Bitmap.Config.ALPHA_8};
    }

    /* JADX INFO: renamed from: f */
    private void m12114f(Integer num, Bitmap bitmap) {
        NavigableMap navigableMapM12118j = m12118j(bitmap.getConfig());
        Integer num2 = (Integer) navigableMapM12118j.get(num);
        if (num2 != null) {
            if (num2.intValue() == 1) {
                navigableMapM12118j.remove(num);
                return;
            } else {
                navigableMapM12118j.put(num, Integer.valueOf(num2.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + num + ", removed: " + mo12110c(bitmap) + ", this: " + this);
    }

    /* JADX INFO: renamed from: g */
    private b m12115g(int i8, Bitmap.Config config) {
        b bVarM12121e = this.f10823a.m12121e(i8, config);
        for (Bitmap.Config config2 : m12117i(config)) {
            Integer num = (Integer) m12118j(config2).ceilingKey(Integer.valueOf(i8));
            if (num != null && num.intValue() <= i8 * 8) {
                if (num.intValue() == i8 && (config2 != null ? config2.equals(config) : config == null)) {
                    break;
                    break;
                }
                this.f10823a.m12058c(bVarM12121e);
                return this.f10823a.m12121e(num.intValue(), config2);
            }
        }
        return bVarM12121e;
    }

    /* JADX INFO: renamed from: h */
    static String m12116h(int i8, Bitmap.Config config) {
        return "[" + i8 + "](" + config + ")";
    }

    /* JADX INFO: renamed from: i */
    private static Bitmap.Config[] m12117i(Bitmap.Config config) {
        if (Build.VERSION.SDK_INT >= 26 && Bitmap.Config.RGBA_F16.equals(config)) {
            return f10819e;
        }
        int i8 = a.f10826a[config.ordinal()];
        if (i8 == 1) {
            return f10818d;
        }
        if (i8 == 2) {
            return f10820f;
        }
        if (i8 != 3) {
            return i8 != 4 ? new Bitmap.Config[]{config} : f10822h;
        }
        return f10821g;
    }

    /* JADX INFO: renamed from: j */
    private NavigableMap m12118j(Bitmap.Config config) {
        NavigableMap navigableMap = (NavigableMap) this.f10825c.get(config);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.f10825c.put(config, treeMap);
        return treeMap;
    }

    @Override // p183U2.InterfaceC2538k
    /* JADX INFO: renamed from: a */
    public String mo12108a(int i8, int i9, Bitmap.Config config) {
        return m12116h(AbstractC6726l.m32311h(i8, i9, config), config);
    }

    @Override // p183U2.InterfaceC2538k
    /* JADX INFO: renamed from: b */
    public int mo12109b(Bitmap bitmap) {
        return AbstractC6726l.m32312i(bitmap);
    }

    @Override // p183U2.InterfaceC2538k
    /* JADX INFO: renamed from: c */
    public String mo12110c(Bitmap bitmap) {
        return m12116h(AbstractC6726l.m32312i(bitmap), bitmap.getConfig());
    }

    @Override // p183U2.InterfaceC2538k
    /* JADX INFO: renamed from: d */
    public void mo12111d(Bitmap bitmap) {
        b bVarM12121e = this.f10823a.m12121e(AbstractC6726l.m32312i(bitmap), bitmap.getConfig());
        this.f10824b.m12072d(bVarM12121e, bitmap);
        NavigableMap navigableMapM12118j = m12118j(bitmap.getConfig());
        Integer num = (Integer) navigableMapM12118j.get(Integer.valueOf(bVarM12121e.f10828b));
        navigableMapM12118j.put(Integer.valueOf(bVarM12121e.f10828b), Integer.valueOf(num != null ? 1 + num.intValue() : 1));
    }

    @Override // p183U2.InterfaceC2538k
    /* JADX INFO: renamed from: e */
    public Bitmap mo12112e(int i8, int i9, Bitmap.Config config) {
        b bVarM12115g = m12115g(AbstractC6726l.m32311h(i8, i9, config), config);
        Bitmap bitmap = (Bitmap) this.f10824b.m12071a(bVarM12115g);
        if (bitmap != null) {
            m12114f(Integer.valueOf(bVarM12115g.f10828b), bitmap);
            bitmap.reconfigure(i8, i9, config);
        }
        return bitmap;
    }

    @Override // p183U2.InterfaceC2538k
    public Bitmap removeLast() {
        Bitmap bitmap = (Bitmap) this.f10824b.m12073f();
        if (bitmap != null) {
            m12114f(Integer.valueOf(AbstractC6726l.m32312i(bitmap)), bitmap);
        }
        return bitmap;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("SizeConfigStrategy{groupedMap=");
        sb.append(this.f10824b);
        sb.append(", sortedSizes=(");
        for (Map.Entry entry : this.f10825c.entrySet()) {
            sb.append(entry.getKey());
            sb.append('[');
            sb.append(entry.getValue());
            sb.append("], ");
        }
        if (!this.f10825c.isEmpty()) {
            sb.replace(sb.length() - 2, sb.length(), "");
        }
        sb.append(")}");
        return sb.toString();
    }
}
