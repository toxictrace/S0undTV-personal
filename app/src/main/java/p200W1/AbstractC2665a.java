package p200W1;

import android.database.Cursor;
import android.database.MatrixCursor;
import android.os.Build;
import android.util.Log;
import java.io.IOException;
import p169S6.AbstractC2364j;
import p264c7.AbstractC4373c;
import p305g7.AbstractC6232n;
import p379o7.AbstractC6817n;

/* JADX INFO: renamed from: W1.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2665a {
    /* JADX INFO: renamed from: a */
    public static final Cursor m12578a(Cursor cursor) throws IOException {
        AbstractC6232n.m31003e(cursor, "c");
        try {
            MatrixCursor matrixCursor = new MatrixCursor(cursor.getColumnNames(), cursor.getCount());
            while (cursor.moveToNext()) {
                Object[] objArr = new Object[cursor.getColumnCount()];
                int columnCount = cursor.getColumnCount();
                for (int i8 = 0; i8 < columnCount; i8++) {
                    int type = cursor.getType(i8);
                    if (type == 0) {
                        objArr[i8] = null;
                    } else if (type == 1) {
                        objArr[i8] = Long.valueOf(cursor.getLong(i8));
                    } else if (type == 2) {
                        objArr[i8] = Double.valueOf(cursor.getDouble(i8));
                    } else if (type == 3) {
                        objArr[i8] = cursor.getString(i8);
                    } else {
                        if (type != 4) {
                            throw new IllegalStateException();
                        }
                        objArr[i8] = cursor.getBlob(i8);
                    }
                }
                matrixCursor.addRow(objArr);
            }
            AbstractC4373c.m22937a(cursor, null);
            return matrixCursor;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC4373c.m22937a(cursor, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private static final int m12579b(Cursor cursor, String str) {
        if (Build.VERSION.SDK_INT > 25 || str.length() == 0) {
            return -1;
        }
        String[] columnNames = cursor.getColumnNames();
        AbstractC6232n.m31000b(columnNames);
        return m12580c(columnNames, str);
    }

    /* JADX INFO: renamed from: c */
    public static final int m12580c(String[] strArr, String str) {
        AbstractC6232n.m31003e(strArr, "columnNames");
        AbstractC6232n.m31003e(str, "name");
        String str2 = '.' + str;
        String str3 = '.' + str + '`';
        int length = strArr.length;
        int i8 = 0;
        int i9 = 0;
        while (i8 < length) {
            String str4 = strArr[i8];
            int i10 = i9 + 1;
            if (str4.length() >= str.length() + 2 && (AbstractC6817n.m32621B(str4, str2, false, 2, null) || (str4.charAt(0) == '`' && AbstractC6817n.m32621B(str4, str3, false, 2, null)))) {
                return i9;
            }
            i8++;
            i9 = i10;
        }
        return -1;
    }

    /* JADX INFO: renamed from: d */
    public static final int m12581d(Cursor cursor, String str) {
        AbstractC6232n.m31003e(cursor, "c");
        AbstractC6232n.m31003e(str, "name");
        int columnIndex = cursor.getColumnIndex(str);
        if (columnIndex >= 0) {
            return columnIndex;
        }
        int columnIndex2 = cursor.getColumnIndex('`' + str + '`');
        return columnIndex2 >= 0 ? columnIndex2 : m12579b(cursor, str);
    }

    /* JADX INFO: renamed from: e */
    public static final int m12582e(Cursor cursor, String str) {
        String strM;
        AbstractC6232n.m31003e(cursor, "c");
        AbstractC6232n.m31003e(str, "name");
        int iM12581d = m12581d(cursor, str);
        if (iM12581d >= 0) {
            return iM12581d;
        }
        try {
            String[] columnNames = cursor.getColumnNames();
            AbstractC6232n.m31002d(columnNames, "getColumnNames(...)");
            strM = AbstractC2364j.m11013M(columnNames, null, null, null, 0, null, null, 63, null);
        } catch (Exception e9) {
            Log.d("RoomCursorUtil", "Cannot collect column names for debug purposes", e9);
            strM = "unknown";
        }
        throw new IllegalArgumentException("column '" + str + "' does not exist. Available columns: " + strM);
    }
}
