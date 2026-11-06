package p474z2;

import java.util.ArrayList;
import java.util.List;
import p039E2.C0383i;

/* JADX INFO: renamed from: z2.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7984h {

    /* JADX INFO: renamed from: a */
    private final List f35375a;

    /* JADX INFO: renamed from: b */
    private final List f35376b;

    /* JADX INFO: renamed from: c */
    private final List f35377c;

    public C7984h(List list) {
        this.f35377c = list;
        this.f35375a = new ArrayList(list.size());
        this.f35376b = new ArrayList(list.size());
        for (int i8 = 0; i8 < list.size(); i8++) {
            this.f35375a.add(((C0383i) list.get(i8)).m1708b().mo1297a());
            this.f35376b.add(((C0383i) list.get(i8)).m1709c().mo1297a());
        }
    }

    /* JADX INFO: renamed from: a */
    public List m37461a() {
        return this.f35375a;
    }

    /* JADX INFO: renamed from: b */
    public List m37462b() {
        return this.f35377c;
    }

    /* JADX INFO: renamed from: c */
    public List m37463c() {
        return this.f35376b;
    }
}
