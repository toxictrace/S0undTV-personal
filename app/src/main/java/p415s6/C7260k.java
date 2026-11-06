package p415s6;

import java.util.Collection;
import java.util.EnumMap;
import java.util.Map;
import p141P5.C1984k;
import p141P5.EnumC1978e;

/* JADX INFO: renamed from: s6.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C7260k implements InterfaceC7257h {

    /* JADX INFO: renamed from: a */
    private Collection f31426a;

    /* JADX INFO: renamed from: b */
    private Map f31427b;

    /* JADX INFO: renamed from: c */
    private String f31428c;

    /* JADX INFO: renamed from: d */
    private int f31429d;

    public C7260k() {
    }

    @Override // p415s6.InterfaceC7257h
    /* JADX INFO: renamed from: a */
    public C7256g mo34050a(Map map) {
        EnumMap enumMap = new EnumMap(EnumC1978e.class);
        enumMap.putAll(map);
        Map map2 = this.f31427b;
        if (map2 != null) {
            enumMap.putAll(map2);
        }
        Collection collection = this.f31426a;
        if (collection != null) {
            enumMap.put(EnumC1978e.POSSIBLE_FORMATS, collection);
        }
        String str = this.f31428c;
        if (str != null) {
            enumMap.put(EnumC1978e.CHARACTER_SET, str);
        }
        C1984k c1984k = new C1984k();
        c1984k.m9434e(enumMap);
        int i8 = this.f31429d;
        if (i8 == 0) {
            return new C7256g(c1984k);
        }
        if (i8 != 1) {
            return i8 != 2 ? new C7256g(c1984k) : new C7262m(c1984k);
        }
        return new C7261l(c1984k);
    }

    public C7260k(Collection collection, Map map, String str, int i8) {
        this.f31426a = collection;
        this.f31427b = map;
        this.f31428c = str;
        this.f31429d = i8;
    }
}
