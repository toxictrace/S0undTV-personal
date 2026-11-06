package p210X2;

import com.bumptech.glide.EnumC4429j;
import com.bumptech.glide.load.data.InterfaceC4438d;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import p126O.InterfaceC1767e;
import p156R2.C2256i;
import p156R2.EnumC2248a;
import p156R2.InterfaceC2253f;
import p174T2.C2448s;
import p366n3.AbstractC6725k;

/* JADX INFO: renamed from: X2.q */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C2810q implements InterfaceC2807n {

    /* JADX INFO: renamed from: a */
    private final List f11795a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC1767e f11796b;

    /* JADX INFO: renamed from: X2.q$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class a implements InterfaceC4438d, InterfaceC4438d.a {

        /* JADX INFO: renamed from: n */
        private final List f11797n;

        /* JADX INFO: renamed from: o */
        private final InterfaceC1767e f11798o;

        /* JADX INFO: renamed from: p */
        private int f11799p;

        /* JADX INFO: renamed from: q */
        private EnumC4429j f11800q;

        /* JADX INFO: renamed from: r */
        private InterfaceC4438d.a f11801r;

        /* JADX INFO: renamed from: s */
        private List f11802s;

        /* JADX INFO: renamed from: t */
        private boolean f11803t;

        a(List list, InterfaceC1767e interfaceC1767e) {
            this.f11798o = interfaceC1767e;
            AbstractC6725k.m32301d(list);
            this.f11797n = list;
            this.f11799p = 0;
        }

        /* JADX INFO: renamed from: g */
        private void m13278g() {
            if (this.f11803t) {
                return;
            }
            if (this.f11799p < this.f11797n.size() - 1) {
                this.f11799p++;
                mo10858e(this.f11800q, this.f11801r);
            } else {
                AbstractC6725k.m32302e(this.f11802s);
                this.f11801r.mo11392c(new C2448s("Fetch failed", new ArrayList(this.f11802s)));
            }
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4438d
        /* JADX INFO: renamed from: a */
        public Class mo10855a() {
            return ((InterfaceC4438d) this.f11797n.get(0)).mo10855a();
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4438d
        /* JADX INFO: renamed from: b */
        public void mo10856b() {
            List list = this.f11802s;
            if (list != null) {
                this.f11798o.mo8434a(list);
            }
            this.f11802s = null;
            Iterator it = this.f11797n.iterator();
            while (it.hasNext()) {
                ((InterfaceC4438d) it.next()).mo10856b();
            }
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4438d.a
        /* JADX INFO: renamed from: c */
        public void mo11392c(Exception exc) {
            ((List) AbstractC6725k.m32302e(this.f11802s)).add(exc);
            m13278g();
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4438d
        public void cancel() {
            this.f11803t = true;
            Iterator it = this.f11797n.iterator();
            while (it.hasNext()) {
                ((InterfaceC4438d) it.next()).cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4438d
        /* JADX INFO: renamed from: d */
        public EnumC2248a mo10857d() {
            return ((InterfaceC4438d) this.f11797n.get(0)).mo10857d();
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4438d
        /* JADX INFO: renamed from: e */
        public void mo10858e(EnumC4429j enumC4429j, InterfaceC4438d.a aVar) {
            this.f11800q = enumC4429j;
            this.f11801r = aVar;
            this.f11802s = (List) this.f11798o.mo8435b();
            ((InterfaceC4438d) this.f11797n.get(this.f11799p)).mo10858e(enumC4429j, this);
            if (this.f11803t) {
                cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4438d.a
        /* JADX INFO: renamed from: f */
        public void mo11393f(Object obj) {
            if (obj != null) {
                this.f11801r.mo11393f(obj);
            } else {
                m13278g();
            }
        }
    }

    C2810q(List list, InterfaceC1767e interfaceC1767e) {
        this.f11795a = list;
        this.f11796b = interfaceC1767e;
    }

    @Override // p210X2.InterfaceC2807n
    /* JADX INFO: renamed from: a */
    public boolean mo13206a(Object obj) {
        Iterator it = this.f11795a.iterator();
        while (it.hasNext()) {
            if (((InterfaceC2807n) it.next()).mo13206a(obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // p210X2.InterfaceC2807n
    /* JADX INFO: renamed from: b */
    public InterfaceC2807n.a mo13207b(Object obj, int i8, int i9, C2256i c2256i) {
        InterfaceC2807n.a aVarMo13207b;
        int size = this.f11795a.size();
        ArrayList arrayList = new ArrayList(size);
        InterfaceC2253f interfaceC2253f = null;
        for (int i10 = 0; i10 < size; i10++) {
            InterfaceC2807n interfaceC2807n = (InterfaceC2807n) this.f11795a.get(i10);
            if (interfaceC2807n.mo13206a(obj) && (aVarMo13207b = interfaceC2807n.mo13207b(obj, i8, i9, c2256i)) != null) {
                interfaceC2253f = aVarMo13207b.f11788a;
                arrayList.add(aVarMo13207b.f11790c);
            }
        }
        if (arrayList.isEmpty() || interfaceC2253f == null) {
            return null;
        }
        return new InterfaceC2807n.a(interfaceC2253f, new a(arrayList, this.f11796b));
    }

    public String toString() {
        return "MultiModelLoader{modelLoaders=" + Arrays.toString(this.f11795a.toArray()) + '}';
    }
}
