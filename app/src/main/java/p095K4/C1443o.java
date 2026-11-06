package p095K4;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: renamed from: K4.o */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C1443o extends AbstractC1415V implements Serializable {

    /* JADX INFO: renamed from: n */
    final Comparator[] f6004n;

    C1443o(Comparator comparator, Comparator comparator2) {
        this.f6004n = new Comparator[]{comparator, comparator2};
    }

    @Override // p095K4.AbstractC1415V, java.util.Comparator
    public int compare(Object obj, Object obj2) {
        int i8 = 0;
        while (true) {
            Comparator[] comparatorArr = this.f6004n;
            if (i8 >= comparatorArr.length) {
                return 0;
            }
            int iCompare = comparatorArr[i8].compare(obj, obj2);
            if (iCompare != 0) {
                return iCompare;
            }
            i8++;
        }
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1443o) {
            return Arrays.equals(this.f6004n, ((C1443o) obj).f6004n);
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(this.f6004n);
    }

    public String toString() {
        return "Ordering.compound(" + Arrays.toString(this.f6004n) + ")";
    }
}
