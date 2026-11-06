package p099L;

import android.os.LocaleList;
import java.util.Locale;

/* JADX INFO: renamed from: L.q */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C1509q implements InterfaceC1503k {

    /* JADX INFO: renamed from: a */
    private final LocaleList f6170a;

    C1509q(Object obj) {
        this.f6170a = AbstractC1508p.m6995a(obj);
    }

    @Override // p099L.InterfaceC1503k
    /* JADX INFO: renamed from: a */
    public Object mo6990a() {
        return this.f6170a;
    }

    public boolean equals(Object obj) {
        return this.f6170a.equals(((InterfaceC1503k) obj).mo6990a());
    }

    @Override // p099L.InterfaceC1503k
    public Locale get(int i8) {
        return this.f6170a.get(i8);
    }

    public int hashCode() {
        return this.f6170a.hashCode();
    }

    public String toString() {
        return this.f6170a.toString();
    }
}
