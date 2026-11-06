package p144Q;

import android.os.Build;
import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: Q.z */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C2032z {

    /* JADX INFO: renamed from: a */
    private final Object f8585a;

    /* JADX INFO: renamed from: Q.z$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class a extends AccessibilityNodeProvider {

        /* JADX INFO: renamed from: a */
        final C2032z f8586a;

        a(C2032z c2032z) {
            this.f8586a = c2032z;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo createAccessibilityNodeInfo(int i8) {
            C2031y c2031yMo9618b = this.f8586a.mo9618b(i8);
            if (c2031yMo9618b == null) {
                return null;
            }
            return c2031yMo9618b.m9544R0();
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public List findAccessibilityNodeInfosByText(String str, int i8) {
            List listM9619c = this.f8586a.m9619c(str, i8);
            if (listM9619c == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            int size = listM9619c.size();
            for (int i9 = 0; i9 < size; i9++) {
                arrayList.add(((C2031y) listM9619c.get(i9)).m9544R0());
            }
            return arrayList;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo findFocus(int i8) {
            C2031y c2031yMo9620d = this.f8586a.mo9620d(i8);
            if (c2031yMo9620d == null) {
                return null;
            }
            return c2031yMo9620d.m9544R0();
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public boolean performAction(int i8, int i9, Bundle bundle) {
            return this.f8586a.mo9622f(i8, i9, bundle);
        }
    }

    /* JADX INFO: renamed from: Q.z$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class b extends a {
        b(C2032z c2032z) {
            super(c2032z);
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public void addExtraDataToAccessibilityNodeInfo(int i8, AccessibilityNodeInfo accessibilityNodeInfo, String str, Bundle bundle) {
            this.f8586a.m9617a(i8, C2031y.m9499S0(accessibilityNodeInfo), str, bundle);
        }
    }

    public C2032z() {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f8585a = new b(this);
        } else {
            this.f8585a = new a(this);
        }
    }

    /* JADX INFO: renamed from: b */
    public C2031y mo9618b(int i8) {
        return null;
    }

    /* JADX INFO: renamed from: c */
    public List m9619c(String str, int i8) {
        return null;
    }

    /* JADX INFO: renamed from: d */
    public C2031y mo9620d(int i8) {
        return null;
    }

    /* JADX INFO: renamed from: e */
    public Object m9621e() {
        return this.f8585a;
    }

    /* JADX INFO: renamed from: f */
    public boolean mo9622f(int i8, int i9, Bundle bundle) {
        return false;
    }

    public C2032z(Object obj) {
        this.f8585a = obj;
    }

    /* JADX INFO: renamed from: a */
    public void m9617a(int i8, C2031y c2031y, String str, Bundle bundle) {
    }
}
