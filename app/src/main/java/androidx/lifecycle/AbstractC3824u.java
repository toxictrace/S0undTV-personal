package androidx.lifecycle;

/* JADX INFO: renamed from: androidx.lifecycle.u */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3824u {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m19044c(InterfaceC3820q interfaceC3820q, AbstractC3816m.b bVar, AbstractC3816m.b bVar2) {
        if (bVar == AbstractC3816m.b.INITIALIZED && bVar2 == AbstractC3816m.b.DESTROYED) {
            throw new IllegalStateException(("State must be at least '" + AbstractC3816m.b.CREATED + "' to be moved to '" + bVar2 + "' in component " + interfaceC3820q).toString());
        }
        AbstractC3816m.b bVar3 = AbstractC3816m.b.DESTROYED;
        if (bVar != bVar3 || bVar == bVar2) {
            return;
        }
        throw new IllegalStateException(("State is '" + bVar3 + "' and cannot be moved to `" + bVar2 + "` in component " + interfaceC3820q).toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final AbstractC3816m.b m19045d(AbstractC3816m.b bVar, AbstractC3816m.b bVar2) {
        return (bVar2 == null || bVar2.compareTo(bVar) >= 0) ? bVar : bVar2;
    }
}
