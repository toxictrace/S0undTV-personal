package p415s6;

import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p141P5.C1990q;
import p141P5.C1992s;
import p141P5.EnumC1974a;

/* JADX INFO: renamed from: s6.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C7252c {

    /* JADX INFO: renamed from: a */
    protected C1990q f31404a;

    /* JADX INFO: renamed from: b */
    protected C7267r f31405b;

    /* JADX INFO: renamed from: c */
    private final int f31406c = 2;

    public C7252c(C1990q c1990q, C7267r c7267r) {
        this.f31404a = c1990q;
        this.f31405b = c7267r;
    }

    /* JADX INFO: renamed from: e */
    public static List m34041e(List list, C7267r c7267r) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(c7267r.m34089f((C1992s) it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public EnumC1974a m34042a() {
        return this.f31404a.m9439b();
    }

    /* JADX INFO: renamed from: b */
    public Bitmap m34043b() {
        return this.f31405b.m34085b(null, 2);
    }

    /* JADX INFO: renamed from: c */
    public byte[] m34044c() {
        return this.f31404a.m9440c();
    }

    /* JADX INFO: renamed from: d */
    public Map m34045d() {
        return this.f31404a.m9441d();
    }

    public String toString() {
        return this.f31404a.m9443f();
    }
}
