package p239a4;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import p251b4.AbstractC4252a;
import p251b4.AbstractC4254c;

/* JADX INFO: renamed from: a4.r */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3269r extends AbstractC4252a {
    public static final Parcelable.Creator<C3269r> CREATOR = new C3273v();

    /* JADX INFO: renamed from: n */
    private final int f13238n;

    /* JADX INFO: renamed from: o */
    private List f13239o;

    public C3269r(int i8, List list) {
        this.f13238n = i8;
        this.f13239o = list;
    }

    /* JADX INFO: renamed from: d */
    public final int m14661d() {
        return this.f13238n;
    }

    /* JADX INFO: renamed from: e */
    public final List m14662e() {
        return this.f13239o;
    }

    /* JADX INFO: renamed from: l */
    public final void m14663l(C3257l c3257l) {
        if (this.f13239o == null) {
            this.f13239o = new ArrayList();
        }
        this.f13239o.add(c3257l);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iM22319a = AbstractC4254c.m22319a(parcel);
        AbstractC4254c.m22328j(parcel, 1, this.f13238n);
        AbstractC4254c.m22337s(parcel, 2, this.f13239o, false);
        AbstractC4254c.m22320b(parcel, iM22319a);
    }
}
