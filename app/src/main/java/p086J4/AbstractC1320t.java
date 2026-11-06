package p086J4;

import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: J4.t */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1320t {
    /* JADX INFO: renamed from: a */
    public static String m5694a(String str) {
        return AbstractC1314n.m5641a(str);
    }

    /* JADX INFO: renamed from: b */
    public static String m5695b(String str, Object... objArr) {
        int iIndexOf;
        String strValueOf = String.valueOf(str);
        int i8 = 0;
        if (objArr == null) {
            objArr = new Object[]{"(Object[])null"};
        } else {
            for (int i9 = 0; i9 < objArr.length; i9++) {
                objArr[i9] = m5696c(objArr[i9]);
            }
        }
        StringBuilder sb = new StringBuilder(strValueOf.length() + (objArr.length * 16));
        int i10 = 0;
        while (i8 < objArr.length && (iIndexOf = strValueOf.indexOf("%s", i10)) != -1) {
            sb.append((CharSequence) strValueOf, i10, iIndexOf);
            sb.append(objArr[i8]);
            i10 = iIndexOf + 2;
            i8++;
        }
        sb.append((CharSequence) strValueOf, i10, strValueOf.length());
        if (i8 < objArr.length) {
            sb.append(" [");
            sb.append(objArr[i8]);
            for (int i11 = i8 + 1; i11 < objArr.length; i11++) {
                sb.append(", ");
                sb.append(objArr[i11]);
            }
            sb.append(']');
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: c */
    private static String m5696c(Object obj) {
        if (obj == null) {
            return "null";
        }
        try {
            return obj.toString();
        } catch (Exception e9) {
            String str = obj.getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(obj));
            Logger.getLogger("com.google.common.base.Strings").log(Level.WARNING, "Exception during lenientFormat for " + str, (Throwable) e9);
            return "<" + str + " threw " + e9.getClass().getName() + ">";
        }
    }

    /* JADX INFO: renamed from: d */
    public static String m5697d(String str) {
        return AbstractC1314n.m5643c(str);
    }

    /* JADX INFO: renamed from: e */
    public static String m5698e(String str, int i8) {
        AbstractC1315o.m5662p(str);
        if (i8 <= 1) {
            AbstractC1315o.m5653g(i8 >= 0, "invalid count: %s", i8);
            return i8 == 0 ? "" : str;
        }
        int length = str.length();
        long j8 = ((long) length) * ((long) i8);
        int i9 = (int) j8;
        if (i9 != j8) {
            throw new ArrayIndexOutOfBoundsException("Required array size too large: " + j8);
        }
        char[] cArr = new char[i9];
        str.getChars(0, length, cArr, 0);
        while (true) {
            int i10 = i9 - length;
            if (length >= i10) {
                System.arraycopy(cArr, 0, cArr, length, i10);
                return new String(cArr);
            }
            System.arraycopy(cArr, 0, cArr, length, length);
            length <<= 1;
        }
    }
}
