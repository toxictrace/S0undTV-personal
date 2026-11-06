package p169S6;

import java.util.AbstractList;
import java.util.List;

/* JADX INFO: renamed from: S6.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2360f extends AbstractList implements List {
    protected AbstractC2360f() {
    }

    /* JADX INFO: renamed from: b */
    public abstract int mo10961b();

    /* JADX INFO: renamed from: d */
    public abstract Object mo10962d(int i8);

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ Object remove(int i8) {
        return mo10962d(i8);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return mo10961b();
    }
}
