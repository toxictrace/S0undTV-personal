package p141P5;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import p150Q5.C2190b;
import p231Z5.C3119a;
import p274d6.C5885a;
import p294f6.C6101p;
import p333j6.C6497b;
import p378o6.C6797a;

/* JADX INFO: renamed from: P5.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1984k implements InterfaceC1988o {

    /* JADX INFO: renamed from: c */
    private static final InterfaceC1988o[] f8469c = new InterfaceC1988o[0];

    /* JADX INFO: renamed from: a */
    private Map f8470a;

    /* JADX INFO: renamed from: b */
    private InterfaceC1988o[] f8471b;

    /* JADX INFO: renamed from: c */
    private C1990q m9430c(C1976c c1976c) throws C1986m {
        InterfaceC1988o[] interfaceC1988oArr = this.f8471b;
        if (interfaceC1988oArr != null) {
            for (InterfaceC1988o interfaceC1988o : interfaceC1988oArr) {
                if (Thread.currentThread().isInterrupted()) {
                    throw C1986m.m9436a();
                }
                try {
                    return interfaceC1988o.mo9432b(c1976c, this.f8470a);
                } catch (AbstractC1989p unused) {
                }
            }
            Map map = this.f8470a;
            if (map != null && map.containsKey(EnumC1978e.ALSO_INVERTED)) {
                c1976c.m9411a().m12698d();
                for (InterfaceC1988o interfaceC1988o2 : this.f8471b) {
                    if (Thread.currentThread().isInterrupted()) {
                        throw C1986m.m9436a();
                    }
                    try {
                        return interfaceC1988o2.mo9432b(c1976c, this.f8470a);
                    } catch (AbstractC1989p unused2) {
                    }
                }
            }
        }
        throw C1986m.m9436a();
    }

    @Override // p141P5.InterfaceC1988o
    /* JADX INFO: renamed from: a */
    public C1990q mo9431a(C1976c c1976c) {
        m9434e(null);
        return m9430c(c1976c);
    }

    @Override // p141P5.InterfaceC1988o
    /* JADX INFO: renamed from: b */
    public C1990q mo9432b(C1976c c1976c, Map map) {
        m9434e(map);
        return m9430c(c1976c);
    }

    /* JADX INFO: renamed from: d */
    public C1990q m9433d(C1976c c1976c) {
        if (this.f8471b == null) {
            m9434e(null);
        }
        return m9430c(c1976c);
    }

    /* JADX INFO: renamed from: e */
    public void m9434e(Map map) {
        this.f8470a = map;
        boolean z8 = map != null && map.containsKey(EnumC1978e.TRY_HARDER);
        Collection collection = map == null ? null : (Collection) map.get(EnumC1978e.POSSIBLE_FORMATS);
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            boolean z9 = collection.contains(EnumC1974a.UPC_A) || collection.contains(EnumC1974a.UPC_E) || collection.contains(EnumC1974a.EAN_13) || collection.contains(EnumC1974a.EAN_8) || collection.contains(EnumC1974a.CODABAR) || collection.contains(EnumC1974a.CODE_39) || collection.contains(EnumC1974a.CODE_93) || collection.contains(EnumC1974a.CODE_128) || collection.contains(EnumC1974a.ITF) || collection.contains(EnumC1974a.RSS_14) || collection.contains(EnumC1974a.RSS_EXPANDED);
            if (z9 && !z8) {
                arrayList.add(new C6101p(map));
            }
            if (collection.contains(EnumC1974a.QR_CODE)) {
                arrayList.add(new C6797a());
            }
            if (collection.contains(EnumC1974a.DATA_MATRIX)) {
                arrayList.add(new C3119a());
            }
            if (collection.contains(EnumC1974a.AZTEC)) {
                arrayList.add(new C2190b());
            }
            if (collection.contains(EnumC1974a.PDF_417)) {
                arrayList.add(new C6497b());
            }
            if (collection.contains(EnumC1974a.MAXICODE)) {
                arrayList.add(new C5885a());
            }
            if (z9 && z8) {
                arrayList.add(new C6101p(map));
            }
        }
        if (arrayList.isEmpty()) {
            if (!z8) {
                arrayList.add(new C6101p(map));
            }
            arrayList.add(new C6797a());
            arrayList.add(new C3119a());
            arrayList.add(new C2190b());
            arrayList.add(new C6497b());
            arrayList.add(new C5885a());
            if (z8) {
                arrayList.add(new C6101p(map));
            }
        }
        this.f8471b = (InterfaceC1988o[]) arrayList.toArray(f8469c);
    }

    @Override // p141P5.InterfaceC1988o
    public void reset() {
        InterfaceC1988o[] interfaceC1988oArr = this.f8471b;
        if (interfaceC1988oArr != null) {
            for (InterfaceC1988o interfaceC1988o : interfaceC1988oArr) {
                interfaceC1988o.reset();
            }
        }
    }
}
