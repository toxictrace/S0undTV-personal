package p178T6;

import java.util.Map;
import p169S6.AbstractC2361g;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: T6.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2468a extends AbstractC2361g {
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            return m11601d((Map.Entry) obj);
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m11601d(Map.Entry entry) {
        AbstractC6232n.m31003e(entry, "element");
        return mo11602e(entry);
    }

    /* JADX INFO: renamed from: e */
    public abstract boolean mo11602e(Map.Entry entry);

    /* JADX INFO: renamed from: f */
    public abstract /* bridge */ boolean mo11603f(Map.Entry entry);

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof Map.Entry) {
            return mo11603f((Map.Entry) obj);
        }
        return false;
    }
}
