package p198W;

import android.graphics.Rect;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: renamed from: W.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC2650b {

    /* JADX INFO: renamed from: W.b$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo12469a(Object obj, Rect rect);
    }

    /* JADX INFO: renamed from: W.b$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface b {
        /* JADX INFO: renamed from: a */
        Object mo12471a(Object obj, int i8);

        /* JADX INFO: renamed from: b */
        int mo12472b(Object obj);
    }

    /* JADX INFO: renamed from: W.b$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class c implements Comparator {

        /* JADX INFO: renamed from: n */
        private final Rect f11150n = new Rect();

        /* JADX INFO: renamed from: o */
        private final Rect f11151o = new Rect();

        /* JADX INFO: renamed from: p */
        private final boolean f11152p;

        /* JADX INFO: renamed from: q */
        private final a f11153q;

        c(boolean z8, a aVar) {
            this.f11152p = z8;
            this.f11153q = aVar;
        }

        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            Rect rect = this.f11150n;
            Rect rect2 = this.f11151o;
            this.f11153q.mo12469a(obj, rect);
            this.f11153q.mo12469a(obj2, rect2);
            int i8 = rect.top;
            int i9 = rect2.top;
            if (i8 < i9) {
                return -1;
            }
            if (i8 > i9) {
                return 1;
            }
            int i10 = rect.left;
            int i11 = rect2.left;
            if (i10 < i11) {
                return this.f11152p ? 1 : -1;
            }
            if (i10 > i11) {
                return this.f11152p ? -1 : 1;
            }
            int i12 = rect.bottom;
            int i13 = rect2.bottom;
            if (i12 < i13) {
                return -1;
            }
            if (i12 > i13) {
                return 1;
            }
            int i14 = rect.right;
            int i15 = rect2.right;
            if (i14 < i15) {
                return this.f11152p ? 1 : -1;
            }
            if (i14 > i15) {
                return this.f11152p ? -1 : 1;
            }
            return 0;
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m12475a(int i8, Rect rect, Rect rect2, Rect rect3) {
        boolean zM12476b = m12476b(i8, rect, rect2);
        if (m12476b(i8, rect, rect3) || !zM12476b) {
            return false;
        }
        return !m12484j(i8, rect, rect3) || i8 == 17 || i8 == 66 || m12485k(i8, rect, rect2) < m12487m(i8, rect, rect3);
    }

    /* JADX INFO: renamed from: b */
    private static boolean m12476b(int i8, Rect rect, Rect rect2) {
        if (i8 != 17) {
            if (i8 != 33) {
                if (i8 != 66) {
                    if (i8 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            return rect2.right >= rect.left && rect2.left <= rect.right;
        }
        return rect2.bottom >= rect.top && rect2.top <= rect.bottom;
    }

    /* JADX INFO: renamed from: c */
    public static Object m12477c(Object obj, b bVar, a aVar, Object obj2, Rect rect, int i8) {
        Rect rect2 = new Rect(rect);
        if (i8 == 17) {
            rect2.offset(rect.width() + 1, 0);
        } else if (i8 == 33) {
            rect2.offset(0, rect.height() + 1);
        } else if (i8 == 66) {
            rect2.offset(-(rect.width() + 1), 0);
        } else {
            if (i8 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            rect2.offset(0, -(rect.height() + 1));
        }
        int iMo12472b = bVar.mo12472b(obj);
        Rect rect3 = new Rect();
        Object obj3 = null;
        for (int i9 = 0; i9 < iMo12472b; i9++) {
            Object objMo12471a = bVar.mo12471a(obj, i9);
            if (objMo12471a != obj2) {
                aVar.mo12469a(objMo12471a, rect3);
                if (m12482h(i8, rect, rect3, rect2)) {
                    rect2.set(rect3);
                    obj3 = objMo12471a;
                }
            }
        }
        return obj3;
    }

    /* JADX INFO: renamed from: d */
    public static Object m12478d(Object obj, b bVar, a aVar, Object obj2, int i8, boolean z8, boolean z9) {
        int iMo12472b = bVar.mo12472b(obj);
        ArrayList arrayList = new ArrayList(iMo12472b);
        for (int i9 = 0; i9 < iMo12472b; i9++) {
            arrayList.add(bVar.mo12471a(obj, i9));
        }
        Collections.sort(arrayList, new c(z8, aVar));
        if (i8 == 1) {
            return m12480f(obj2, arrayList, z9);
        }
        if (i8 == 2) {
            return m12479e(obj2, arrayList, z9);
        }
        throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD}.");
    }

    /* JADX INFO: renamed from: e */
    private static Object m12479e(Object obj, ArrayList arrayList, boolean z8) {
        int size = arrayList.size();
        int iLastIndexOf = (obj == null ? -1 : arrayList.lastIndexOf(obj)) + 1;
        if (iLastIndexOf < size) {
            return arrayList.get(iLastIndexOf);
        }
        if (!z8 || size <= 0) {
            return null;
        }
        return arrayList.get(0);
    }

    /* JADX INFO: renamed from: f */
    private static Object m12480f(Object obj, ArrayList arrayList, boolean z8) {
        int size = arrayList.size();
        int iIndexOf = (obj == null ? size : arrayList.indexOf(obj)) - 1;
        if (iIndexOf >= 0) {
            return arrayList.get(iIndexOf);
        }
        if (!z8 || size <= 0) {
            return null;
        }
        return arrayList.get(size - 1);
    }

    /* JADX INFO: renamed from: g */
    private static int m12481g(int i8, int i9) {
        return (i8 * 13 * i8) + (i9 * i9);
    }

    /* JADX INFO: renamed from: h */
    private static boolean m12482h(int i8, Rect rect, Rect rect2, Rect rect3) {
        if (!m12483i(rect, rect2, i8)) {
            return false;
        }
        if (m12483i(rect, rect3, i8) && !m12475a(i8, rect, rect2, rect3)) {
            return !m12475a(i8, rect, rect3, rect2) && m12481g(m12485k(i8, rect, rect2), m12489o(i8, rect, rect2)) < m12481g(m12485k(i8, rect, rect3), m12489o(i8, rect, rect3));
        }
        return true;
    }

    /* JADX INFO: renamed from: i */
    private static boolean m12483i(Rect rect, Rect rect2, int i8) {
        if (i8 == 17) {
            int i9 = rect.right;
            int i10 = rect2.right;
            return (i9 > i10 || rect.left >= i10) && rect.left > rect2.left;
        }
        if (i8 == 33) {
            int i11 = rect.bottom;
            int i12 = rect2.bottom;
            return (i11 > i12 || rect.top >= i12) && rect.top > rect2.top;
        }
        if (i8 == 66) {
            int i13 = rect.left;
            int i14 = rect2.left;
            return (i13 < i14 || rect.right <= i14) && rect.right < rect2.right;
        }
        if (i8 != 130) {
            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        }
        int i15 = rect.top;
        int i16 = rect2.top;
        return (i15 < i16 || rect.bottom <= i16) && rect.bottom < rect2.bottom;
    }

    /* JADX INFO: renamed from: j */
    private static boolean m12484j(int i8, Rect rect, Rect rect2) {
        if (i8 == 17) {
            return rect.left >= rect2.right;
        }
        if (i8 == 33) {
            return rect.top >= rect2.bottom;
        }
        if (i8 == 66) {
            return rect.right <= rect2.left;
        }
        if (i8 == 130) {
            return rect.bottom <= rect2.top;
        }
        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
    }

    /* JADX INFO: renamed from: k */
    private static int m12485k(int i8, Rect rect, Rect rect2) {
        return Math.max(0, m12486l(i8, rect, rect2));
    }

    /* JADX INFO: renamed from: l */
    private static int m12486l(int i8, Rect rect, Rect rect2) {
        int i9;
        int i10;
        if (i8 == 17) {
            i9 = rect.left;
            i10 = rect2.right;
        } else if (i8 == 33) {
            i9 = rect.top;
            i10 = rect2.bottom;
        } else if (i8 == 66) {
            i9 = rect2.left;
            i10 = rect.right;
        } else {
            if (i8 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            i9 = rect2.top;
            i10 = rect.bottom;
        }
        return i9 - i10;
    }

    /* JADX INFO: renamed from: m */
    private static int m12487m(int i8, Rect rect, Rect rect2) {
        return Math.max(1, m12488n(i8, rect, rect2));
    }

    /* JADX INFO: renamed from: n */
    private static int m12488n(int i8, Rect rect, Rect rect2) {
        int i9;
        int i10;
        if (i8 == 17) {
            i9 = rect.left;
            i10 = rect2.left;
        } else if (i8 == 33) {
            i9 = rect.top;
            i10 = rect2.top;
        } else if (i8 == 66) {
            i9 = rect2.right;
            i10 = rect.right;
        } else {
            if (i8 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            i9 = rect2.bottom;
            i10 = rect.bottom;
        }
        return i9 - i10;
    }

    /* JADX INFO: renamed from: o */
    private static int m12489o(int i8, Rect rect, Rect rect2) {
        if (i8 != 17) {
            if (i8 != 33) {
                if (i8 != 66) {
                    if (i8 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            return Math.abs((rect.left + (rect.width() / 2)) - (rect2.left + (rect2.width() / 2)));
        }
        return Math.abs((rect.top + (rect.height() / 2)) - (rect2.top + (rect2.height() / 2)));
    }
}
