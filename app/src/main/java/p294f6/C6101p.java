package p294f6;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import p141P5.AbstractC1989p;
import p141P5.C1986m;
import p141P5.C1990q;
import p141P5.EnumC1974a;
import p141P5.EnumC1978e;
import p204W5.C2697a;
import p304g6.C6211e;
import p314h6.C6280d;

/* JADX INFO: renamed from: f6.p */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6101p extends AbstractC6103r {

    /* JADX INFO: renamed from: b */
    private static final AbstractC6103r[] f27267b = new AbstractC6103r[0];

    /* JADX INFO: renamed from: a */
    private final AbstractC6103r[] f27268a;

    public C6101p(Map map) {
        Collection collection = map == null ? null : (Collection) map.get(EnumC1978e.POSSIBLE_FORMATS);
        boolean z8 = (map == null || map.get(EnumC1978e.ASSUME_CODE_39_CHECK_DIGIT) == null) ? false : true;
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            if (collection.contains(EnumC1974a.EAN_13) || collection.contains(EnumC1974a.UPC_A) || collection.contains(EnumC1974a.EAN_8) || collection.contains(EnumC1974a.UPC_E)) {
                arrayList.add(new C6102q(map));
            }
            if (collection.contains(EnumC1974a.CODE_39)) {
                arrayList.add(new C6090e(z8));
            }
            if (collection.contains(EnumC1974a.CODE_93)) {
                arrayList.add(new C6092g());
            }
            if (collection.contains(EnumC1974a.CODE_128)) {
                arrayList.add(new C6088c());
            }
            if (collection.contains(EnumC1974a.ITF)) {
                arrayList.add(new C6099n());
            }
            if (collection.contains(EnumC1974a.CODABAR)) {
                arrayList.add(new C6086a());
            }
            if (collection.contains(EnumC1974a.RSS_14)) {
                arrayList.add(new C6211e());
            }
            if (collection.contains(EnumC1974a.RSS_EXPANDED)) {
                arrayList.add(new C6280d());
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new C6102q(map));
            arrayList.add(new C6090e());
            arrayList.add(new C6086a());
            arrayList.add(new C6092g());
            arrayList.add(new C6088c());
            arrayList.add(new C6099n());
            arrayList.add(new C6211e());
            arrayList.add(new C6280d());
        }
        this.f27268a = (AbstractC6103r[]) arrayList.toArray(f27267b);
    }

    @Override // p294f6.AbstractC6103r
    /* JADX INFO: renamed from: c */
    public C1990q mo30644c(int i8, C2697a c2697a, Map map) throws C1986m {
        for (AbstractC6103r abstractC6103r : this.f27268a) {
            try {
                return abstractC6103r.mo30644c(i8, c2697a, map);
            } catch (AbstractC1989p unused) {
            }
        }
        throw C1986m.m9436a();
    }

    @Override // p294f6.AbstractC6103r, p141P5.InterfaceC1988o
    public void reset() {
        for (AbstractC6103r abstractC6103r : this.f27268a) {
            abstractC6103r.reset();
        }
    }
}
