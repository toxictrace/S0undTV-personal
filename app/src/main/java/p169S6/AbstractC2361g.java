package p169S6;

import java.util.AbstractSet;
import java.util.Set;

/* JADX INFO: renamed from: S6.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2361g extends AbstractSet implements Set {
    protected AbstractC2361g() {
    }

    /* JADX INFO: renamed from: b */
    public abstract int mo10963b();

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ int size() {
        return mo10963b();
    }
}
