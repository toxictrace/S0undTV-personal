package p169S6;

import java.util.AbstractCollection;
import java.util.Collection;

/* JADX INFO: renamed from: S6.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2359e extends AbstractCollection implements Collection {
    protected AbstractC2359e() {
    }

    /* JADX INFO: renamed from: b */
    public abstract int mo10960b();

    @Override // java.util.AbstractCollection, java.util.Collection
    public final /* bridge */ int size() {
        return mo10960b();
    }
}
