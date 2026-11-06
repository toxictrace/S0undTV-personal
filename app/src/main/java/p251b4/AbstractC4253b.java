package p251b4;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: renamed from: b4.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4253b {

    /* JADX INFO: renamed from: b4.b$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class a extends RuntimeException {
        public a(String str, Parcel parcel) {
            super(str + " Parcel: pos=" + parcel.dataPosition() + " size=" + parcel.dataSize());
        }
    }

    /* JADX INFO: renamed from: a */
    public static Bundle m22294a(Parcel parcel, int i8) {
        int iM22314u = m22314u(parcel, i8);
        int iDataPosition = parcel.dataPosition();
        if (iM22314u == 0) {
            return null;
        }
        Bundle bundle = parcel.readBundle();
        parcel.setDataPosition(iDataPosition + iM22314u);
        return bundle;
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m22295b(Parcel parcel, int i8) {
        int iM22314u = m22314u(parcel, i8);
        int iDataPosition = parcel.dataPosition();
        if (iM22314u == 0) {
            return null;
        }
        byte[] bArrCreateByteArray = parcel.createByteArray();
        parcel.setDataPosition(iDataPosition + iM22314u);
        return bArrCreateByteArray;
    }

    /* JADX INFO: renamed from: c */
    public static int[] m22296c(Parcel parcel, int i8) {
        int iM22314u = m22314u(parcel, i8);
        int iDataPosition = parcel.dataPosition();
        if (iM22314u == 0) {
            return null;
        }
        int[] iArrCreateIntArray = parcel.createIntArray();
        parcel.setDataPosition(iDataPosition + iM22314u);
        return iArrCreateIntArray;
    }

    /* JADX INFO: renamed from: d */
    public static ArrayList m22297d(Parcel parcel, int i8) {
        int iM22314u = m22314u(parcel, i8);
        int iDataPosition = parcel.dataPosition();
        if (iM22314u == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i9 = parcel.readInt();
        for (int i10 = 0; i10 < i9; i10++) {
            arrayList.add(Integer.valueOf(parcel.readInt()));
        }
        parcel.setDataPosition(iDataPosition + iM22314u);
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public static Parcelable m22298e(Parcel parcel, int i8, Parcelable.Creator creator) {
        int iM22314u = m22314u(parcel, i8);
        int iDataPosition = parcel.dataPosition();
        if (iM22314u == 0) {
            return null;
        }
        Parcelable parcelable = (Parcelable) creator.createFromParcel(parcel);
        parcel.setDataPosition(iDataPosition + iM22314u);
        return parcelable;
    }

    /* JADX INFO: renamed from: f */
    public static String m22299f(Parcel parcel, int i8) {
        int iM22314u = m22314u(parcel, i8);
        int iDataPosition = parcel.dataPosition();
        if (iM22314u == 0) {
            return null;
        }
        String string = parcel.readString();
        parcel.setDataPosition(iDataPosition + iM22314u);
        return string;
    }

    /* JADX INFO: renamed from: g */
    public static ArrayList m22300g(Parcel parcel, int i8) {
        int iM22314u = m22314u(parcel, i8);
        int iDataPosition = parcel.dataPosition();
        if (iM22314u == 0) {
            return null;
        }
        ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
        parcel.setDataPosition(iDataPosition + iM22314u);
        return arrayListCreateStringArrayList;
    }

    /* JADX INFO: renamed from: h */
    public static Object[] m22301h(Parcel parcel, int i8, Parcelable.Creator creator) {
        int iM22314u = m22314u(parcel, i8);
        int iDataPosition = parcel.dataPosition();
        if (iM22314u == 0) {
            return null;
        }
        Object[] objArrCreateTypedArray = parcel.createTypedArray(creator);
        parcel.setDataPosition(iDataPosition + iM22314u);
        return objArrCreateTypedArray;
    }

    /* JADX INFO: renamed from: i */
    public static ArrayList m22302i(Parcel parcel, int i8, Parcelable.Creator creator) {
        int iM22314u = m22314u(parcel, i8);
        int iDataPosition = parcel.dataPosition();
        if (iM22314u == 0) {
            return null;
        }
        ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(creator);
        parcel.setDataPosition(iDataPosition + iM22314u);
        return arrayListCreateTypedArrayList;
    }

    /* JADX INFO: renamed from: j */
    public static void m22303j(Parcel parcel, int i8) {
        if (parcel.dataPosition() == i8) {
            return;
        }
        throw new a("Overread allowed size end=" + i8, parcel);
    }

    /* JADX INFO: renamed from: k */
    public static int m22304k(int i8) {
        return (char) i8;
    }

    /* JADX INFO: renamed from: l */
    public static boolean m22305l(Parcel parcel, int i8) {
        m22318y(parcel, i8, 4);
        return parcel.readInt() != 0;
    }

    /* JADX INFO: renamed from: m */
    public static Boolean m22306m(Parcel parcel, int i8) {
        int iM22314u = m22314u(parcel, i8);
        if (iM22314u == 0) {
            return null;
        }
        m22317x(parcel, i8, iM22314u, 4);
        return Boolean.valueOf(parcel.readInt() != 0);
    }

    /* JADX INFO: renamed from: n */
    public static Double m22307n(Parcel parcel, int i8) {
        int iM22314u = m22314u(parcel, i8);
        if (iM22314u == 0) {
            return null;
        }
        m22317x(parcel, i8, iM22314u, 8);
        return Double.valueOf(parcel.readDouble());
    }

    /* JADX INFO: renamed from: o */
    public static Float m22308o(Parcel parcel, int i8) {
        int iM22314u = m22314u(parcel, i8);
        if (iM22314u == 0) {
            return null;
        }
        m22317x(parcel, i8, iM22314u, 4);
        return Float.valueOf(parcel.readFloat());
    }

    /* JADX INFO: renamed from: p */
    public static int m22309p(Parcel parcel) {
        return parcel.readInt();
    }

    /* JADX INFO: renamed from: q */
    public static IBinder m22310q(Parcel parcel, int i8) {
        int iM22314u = m22314u(parcel, i8);
        int iDataPosition = parcel.dataPosition();
        if (iM22314u == 0) {
            return null;
        }
        IBinder strongBinder = parcel.readStrongBinder();
        parcel.setDataPosition(iDataPosition + iM22314u);
        return strongBinder;
    }

    /* JADX INFO: renamed from: r */
    public static int m22311r(Parcel parcel, int i8) {
        m22318y(parcel, i8, 4);
        return parcel.readInt();
    }

    /* JADX INFO: renamed from: s */
    public static long m22312s(Parcel parcel, int i8) {
        m22318y(parcel, i8, 8);
        return parcel.readLong();
    }

    /* JADX INFO: renamed from: t */
    public static Long m22313t(Parcel parcel, int i8) {
        int iM22314u = m22314u(parcel, i8);
        if (iM22314u == 0) {
            return null;
        }
        m22317x(parcel, i8, iM22314u, 8);
        return Long.valueOf(parcel.readLong());
    }

    /* JADX INFO: renamed from: u */
    public static int m22314u(Parcel parcel, int i8) {
        return (i8 & (-65536)) != -65536 ? (char) (i8 >> 16) : parcel.readInt();
    }

    /* JADX INFO: renamed from: v */
    public static void m22315v(Parcel parcel, int i8) {
        parcel.setDataPosition(parcel.dataPosition() + m22314u(parcel, i8));
    }

    /* JADX INFO: renamed from: w */
    public static int m22316w(Parcel parcel) {
        int iM22309p = m22309p(parcel);
        int iM22314u = m22314u(parcel, iM22309p);
        int iM22304k = m22304k(iM22309p);
        int iDataPosition = parcel.dataPosition();
        if (iM22304k != 20293) {
            throw new a("Expected object header. Got 0x".concat(String.valueOf(Integer.toHexString(iM22309p))), parcel);
        }
        int i8 = iM22314u + iDataPosition;
        if (i8 >= iDataPosition && i8 <= parcel.dataSize()) {
            return i8;
        }
        throw new a("Size read is invalid start=" + iDataPosition + " end=" + i8, parcel);
    }

    /* JADX INFO: renamed from: x */
    private static void m22317x(Parcel parcel, int i8, int i9, int i10) {
        if (i9 == i10) {
            return;
        }
        throw new a("Expected size " + i10 + " got " + i9 + " (0x" + Integer.toHexString(i9) + ")", parcel);
    }

    /* JADX INFO: renamed from: y */
    private static void m22318y(Parcel parcel, int i8, int i9) {
        int iM22314u = m22314u(parcel, i8);
        if (iM22314u == i9) {
            return;
        }
        throw new a("Expected size " + i9 + " got " + iM22314u + " (0x" + Integer.toHexString(iM22314u) + ")", parcel);
    }
}
