package p341k5;

import java.util.HashMap;

/* JADX INFO: renamed from: k5.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C6536c implements InterfaceC6537d {

    /* JADX INFO: renamed from: a */
    private final int f28802a;

    public C6536c(int i8) {
        this.f28802a = i8;
    }

    /* JADX INFO: renamed from: b */
    private static boolean m31921b(StackTraceElement[] stackTraceElementArr, int i8, int i9) {
        int i10 = i9 - i8;
        if (i9 + i10 > stackTraceElementArr.length) {
            return false;
        }
        for (int i11 = 0; i11 < i10; i11++) {
            if (!stackTraceElementArr[i8 + i11].equals(stackTraceElementArr[i9 + i11])) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    private static StackTraceElement[] m31922c(StackTraceElement[] stackTraceElementArr, int i8) {
        int i9;
        HashMap map = new HashMap();
        StackTraceElement[] stackTraceElementArr2 = new StackTraceElement[stackTraceElementArr.length];
        int i10 = 0;
        int i11 = 0;
        int i12 = 1;
        while (i10 < stackTraceElementArr.length) {
            StackTraceElement stackTraceElement = stackTraceElementArr[i10];
            Integer num = (Integer) map.get(stackTraceElement);
            if (num == null || !m31921b(stackTraceElementArr, num.intValue(), i10)) {
                stackTraceElementArr2[i11] = stackTraceElementArr[i10];
                i11++;
                i12 = 1;
                i9 = i10;
            } else {
                int iIntValue = i10 - num.intValue();
                if (i12 < i8) {
                    System.arraycopy(stackTraceElementArr, i10, stackTraceElementArr2, i11, iIntValue);
                    i11 += iIntValue;
                    i12++;
                }
                i9 = (iIntValue - 1) + i10;
            }
            map.put(stackTraceElement, Integer.valueOf(i10));
            i10 = i9 + 1;
        }
        StackTraceElement[] stackTraceElementArr3 = new StackTraceElement[i11];
        System.arraycopy(stackTraceElementArr2, 0, stackTraceElementArr3, 0, i11);
        return stackTraceElementArr3;
    }

    @Override // p341k5.InterfaceC6537d
    /* JADX INFO: renamed from: a */
    public StackTraceElement[] mo31920a(StackTraceElement[] stackTraceElementArr) {
        StackTraceElement[] stackTraceElementArrM31922c = m31922c(stackTraceElementArr, this.f28802a);
        return stackTraceElementArrM31922c.length < stackTraceElementArr.length ? stackTraceElementArrM31922c : stackTraceElementArr;
    }
}
