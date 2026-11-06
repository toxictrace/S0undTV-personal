package androidx.room;

import androidx.activity.AbstractC3325r;
import java.util.Iterator;
import java.util.Set;
import p169S6.AbstractC2351M;
import p305g7.AbstractC6232n;
import p379o7.AbstractC6817n;

/* JADX INFO: renamed from: androidx.room.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4134e {

    /* JADX INFO: renamed from: a */
    private final C4132c.b f19333a;

    /* JADX INFO: renamed from: b */
    private final int[] f19334b;

    /* JADX INFO: renamed from: c */
    private final String[] f19335c;

    /* JADX INFO: renamed from: d */
    private final Set f19336d;

    public C4134e(C4132c.b bVar, int[] iArr, String[] strArr) {
        AbstractC6232n.m31003e(bVar, "observer");
        AbstractC6232n.m31003e(iArr, "tableIds");
        AbstractC6232n.m31003e(strArr, "tableNames");
        this.f19333a = bVar;
        this.f19334b = iArr;
        this.f19335c = strArr;
        if (iArr.length != strArr.length) {
            throw new IllegalStateException("Check failed.");
        }
        this.f19336d = !(strArr.length == 0) ? AbstractC2351M.m10939c(strArr[0]) : AbstractC2351M.m10940d();
    }

    /* JADX INFO: renamed from: a */
    public final C4132c.b m21701a() {
        return this.f19333a;
    }

    /* JADX INFO: renamed from: b */
    public final int[] m21702b() {
        return this.f19334b;
    }

    /* JADX INFO: renamed from: c */
    public final void m21703c(Set set) {
        Set setD;
        AbstractC6232n.m31003e(set, "invalidatedTablesIds");
        int[] iArr = this.f19334b;
        int length = iArr.length;
        if (length != 0) {
            int i8 = 0;
            if (length != 1) {
                Set setB = AbstractC2351M.m10938b();
                int[] iArr2 = this.f19334b;
                int length2 = iArr2.length;
                int i9 = 0;
                while (i8 < length2) {
                    int i10 = i9 + 1;
                    if (set.contains(Integer.valueOf(iArr2[i8]))) {
                        setB.add(this.f19335c[i9]);
                    }
                    i8++;
                    i9 = i10;
                }
                setD = AbstractC2351M.m10937a(setB);
            } else {
                setD = set.contains(Integer.valueOf(iArr[0])) ? this.f19336d : AbstractC2351M.m10940d();
            }
        } else {
            setD = AbstractC2351M.m10940d();
        }
        if (setD.isEmpty()) {
            return;
        }
        this.f19333a.mo21684c(setD);
    }

    /* JADX INFO: renamed from: d */
    public final void m21704d(Set set) {
        Set setD;
        AbstractC6232n.m31003e(set, "invalidatedTablesNames");
        int length = this.f19335c.length;
        if (length == 0) {
            setD = AbstractC2351M.m10940d();
        } else if (length != 1) {
            Set setB = AbstractC2351M.m10938b();
            Iterator it = set.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                for (String str2 : this.f19335c) {
                    if (AbstractC6817n.m32622C(str2, str, true)) {
                        setB.add(str2);
                        break;
                    }
                }
            }
            setD = AbstractC2351M.m10937a(setB);
        } else if (!AbstractC3325r.m14835a(set) || !set.isEmpty()) {
            Iterator it2 = set.iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (AbstractC6817n.m32622C((String) it2.next(), this.f19335c[0], true)) {
                        setD = this.f19336d;
                        break;
                    }
                } else {
                    setD = AbstractC2351M.m10940d();
                    break;
                }
            }
        } else {
            setD = AbstractC2351M.m10940d();
            break;
        }
        if (setD.isEmpty()) {
            return;
        }
        this.f19333a.mo21684c(setD);
    }
}
