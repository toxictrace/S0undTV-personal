package p100L0;

import java.util.Collections;
import java.util.List;
import p136P0.InterfaceC1938a;

/* JADX INFO: renamed from: L0.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1523j implements InterfaceC1938a {

    /* JADX INFO: renamed from: a */
    public final String f6339a;

    /* JADX INFO: renamed from: b */
    public final List f6340b;

    /* JADX INFO: renamed from: c */
    public final boolean f6341c;

    protected AbstractC1523j(String str, List list, boolean z8) {
        this.f6339a = str;
        this.f6340b = Collections.unmodifiableList(list);
        this.f6341c = z8;
    }
}
