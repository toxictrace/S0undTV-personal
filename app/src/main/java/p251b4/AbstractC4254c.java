package p251b4;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* JADX INFO: renamed from: b4.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4254c {
    /* JADX INFO: renamed from: a */
    public static int m22319a(Parcel parcel) {
        return m22338t(parcel, 20293);
    }

    /* JADX INFO: renamed from: b */
    public static void m22320b(Parcel parcel, int i8) {
        m22339u(parcel, i8);
    }

    /* JADX INFO: renamed from: c */
    public static void m22321c(Parcel parcel, int i8, boolean z8) {
        m22340v(parcel, i8, 4);
        parcel.writeInt(z8 ? 1 : 0);
    }

    /* JADX INFO: renamed from: d */
    public static void m22322d(Parcel parcel, int i8, Boolean bool, boolean z8) {
        if (bool != null) {
            m22340v(parcel, i8, 4);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        } else if (z8) {
            m22340v(parcel, i8, 0);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m22323e(Parcel parcel, int i8, Bundle bundle, boolean z8) {
        if (bundle == null) {
            if (z8) {
                m22340v(parcel, i8, 0);
            }
        } else {
            int iM22338t = m22338t(parcel, i8);
            parcel.writeBundle(bundle);
            m22339u(parcel, iM22338t);
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m22324f(Parcel parcel, int i8, byte[] bArr, boolean z8) {
        if (bArr == null) {
            if (z8) {
                m22340v(parcel, i8, 0);
            }
        } else {
            int iM22338t = m22338t(parcel, i8);
            parcel.writeByteArray(bArr);
            m22339u(parcel, iM22338t);
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m22325g(Parcel parcel, int i8, Double d9, boolean z8) {
        if (d9 != null) {
            m22340v(parcel, i8, 8);
            parcel.writeDouble(d9.doubleValue());
        } else if (z8) {
            m22340v(parcel, i8, 0);
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m22326h(Parcel parcel, int i8, Float f9, boolean z8) {
        if (f9 != null) {
            m22340v(parcel, i8, 4);
            parcel.writeFloat(f9.floatValue());
        } else if (z8) {
            m22340v(parcel, i8, 0);
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m22327i(Parcel parcel, int i8, IBinder iBinder, boolean z8) {
        if (iBinder == null) {
            if (z8) {
                m22340v(parcel, i8, 0);
            }
        } else {
            int iM22338t = m22338t(parcel, i8);
            parcel.writeStrongBinder(iBinder);
            m22339u(parcel, iM22338t);
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m22328j(Parcel parcel, int i8, int i9) {
        m22340v(parcel, i8, 4);
        parcel.writeInt(i9);
    }

    /* JADX INFO: renamed from: k */
    public static void m22329k(Parcel parcel, int i8, int[] iArr, boolean z8) {
        if (iArr == null) {
            if (z8) {
                m22340v(parcel, i8, 0);
            }
        } else {
            int iM22338t = m22338t(parcel, i8);
            parcel.writeIntArray(iArr);
            m22339u(parcel, iM22338t);
        }
    }

    /* JADX INFO: renamed from: l */
    public static void m22330l(Parcel parcel, int i8, List list, boolean z8) {
        if (list == null) {
            if (z8) {
                m22340v(parcel, i8, 0);
                return;
            }
            return;
        }
        int iM22338t = m22338t(parcel, i8);
        int size = list.size();
        parcel.writeInt(size);
        for (int i9 = 0; i9 < size; i9++) {
            parcel.writeInt(((Integer) list.get(i9)).intValue());
        }
        m22339u(parcel, iM22338t);
    }

    /* JADX INFO: renamed from: m */
    public static void m22331m(Parcel parcel, int i8, long j8) {
        m22340v(parcel, i8, 8);
        parcel.writeLong(j8);
    }

    /* JADX INFO: renamed from: n */
    public static void m22332n(Parcel parcel, int i8, Long l8, boolean z8) {
        if (l8 != null) {
            m22340v(parcel, i8, 8);
            parcel.writeLong(l8.longValue());
        } else if (z8) {
            m22340v(parcel, i8, 0);
        }
    }

    /* JADX INFO: renamed from: o */
    public static void m22333o(Parcel parcel, int i8, Parcelable parcelable, int i9, boolean z8) {
        if (parcelable == null) {
            if (z8) {
                m22340v(parcel, i8, 0);
            }
        } else {
            int iM22338t = m22338t(parcel, i8);
            parcelable.writeToParcel(parcel, i9);
            m22339u(parcel, iM22338t);
        }
    }

    /* JADX INFO: renamed from: p */
    public static void m22334p(Parcel parcel, int i8, String str, boolean z8) {
        if (str == null) {
            if (z8) {
                m22340v(parcel, i8, 0);
            }
        } else {
            int iM22338t = m22338t(parcel, i8);
            parcel.writeString(str);
            m22339u(parcel, iM22338t);
        }
    }

    /* JADX INFO: renamed from: q */
    public static void m22335q(Parcel parcel, int i8, List list, boolean z8) {
        if (list == null) {
            if (z8) {
                m22340v(parcel, i8, 0);
            }
        } else {
            int iM22338t = m22338t(parcel, i8);
            parcel.writeStringList(list);
            m22339u(parcel, iM22338t);
        }
    }

    /* JADX INFO: renamed from: r */
    public static void m22336r(Parcel parcel, int i8, Parcelable[] parcelableArr, int i9, boolean z8) {
        if (parcelableArr == null) {
            if (z8) {
                m22340v(parcel, i8, 0);
                return;
            }
            return;
        }
        int iM22338t = m22338t(parcel, i8);
        parcel.writeInt(parcelableArr.length);
        for (Parcelable parcelable : parcelableArr) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                m22341w(parcel, parcelable, i9);
            }
        }
        m22339u(parcel, iM22338t);
    }

    /* JADX INFO: renamed from: s */
    public static void m22337s(Parcel parcel, int i8, List list, boolean z8) {
        if (list == null) {
            if (z8) {
                m22340v(parcel, i8, 0);
                return;
            }
            return;
        }
        int iM22338t = m22338t(parcel, i8);
        int size = list.size();
        parcel.writeInt(size);
        for (int i9 = 0; i9 < size; i9++) {
            Parcelable parcelable = (Parcelable) list.get(i9);
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                m22341w(parcel, parcelable, 0);
            }
        }
        m22339u(parcel, iM22338t);
    }

    /* JADX INFO: renamed from: t */
    private static int m22338t(Parcel parcel, int i8) {
        parcel.writeInt(i8 | (-65536));
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    /* JADX INFO: renamed from: u */
    private static void m22339u(Parcel parcel, int i8) {
        int iDataPosition = parcel.dataPosition();
        parcel.setDataPosition(i8 - 4);
        parcel.writeInt(iDataPosition - i8);
        parcel.setDataPosition(iDataPosition);
    }

    /* JADX INFO: renamed from: v */
    private static void m22340v(Parcel parcel, int i8, int i9) {
        parcel.writeInt(i8 | (i9 << 16));
    }

    /* JADX INFO: renamed from: w */
    private static void m22341w(Parcel parcel, Parcelable parcelable, int i8) {
        int iDataPosition = parcel.dataPosition();
        parcel.writeInt(1);
        int iDataPosition2 = parcel.dataPosition();
        parcelable.writeToParcel(parcel, i8);
        int iDataPosition3 = parcel.dataPosition();
        parcel.setDataPosition(iDataPosition);
        parcel.writeInt(iDataPosition3 - iDataPosition2);
        parcel.setDataPosition(iDataPosition3);
    }
}
