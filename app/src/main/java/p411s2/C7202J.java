package p411s2;

import androidx.work.impl.WorkDatabase;
import p320i2.AbstractC6340v;
import p320i2.InterfaceC6302G;
import p420t2.InterfaceC7330c;

/* JADX INFO: renamed from: s2.J */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7202J implements InterfaceC6302G {

    /* JADX INFO: renamed from: c */
    static final String f31349c = AbstractC6340v.m31331i("WorkProgressUpdater");

    /* JADX INFO: renamed from: a */
    final WorkDatabase f31350a;

    /* JADX INFO: renamed from: b */
    final InterfaceC7330c f31351b;

    public C7202J(WorkDatabase workDatabase, InterfaceC7330c interfaceC7330c) {
        this.f31350a = workDatabase;
        this.f31351b = interfaceC7330c;
    }
}
