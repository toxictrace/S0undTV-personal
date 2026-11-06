package p135P;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.List;
import p009B.AbstractC0108b;
import p144Q.C2031y;
import p144Q.C2032z;

/* JADX INFO: renamed from: P.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C1882a {

    /* JADX INFO: renamed from: c */
    private static final View.AccessibilityDelegate f8158c = new View.AccessibilityDelegate();

    /* JADX INFO: renamed from: a */
    private final View.AccessibilityDelegate f8159a;

    /* JADX INFO: renamed from: b */
    private final View.AccessibilityDelegate f8160b;

    /* JADX INFO: renamed from: P.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a extends View.AccessibilityDelegate {

        /* JADX INFO: renamed from: a */
        final C1882a f8161a;

        a(C1882a c1882a) {
            this.f8161a = c1882a;
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            return this.f8161a.mo8950a(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public AccessibilityNodeProvider getAccessibilityNodeProvider(View view) {
            C2032z c2032zMo8951b = this.f8161a.mo8951b(view);
            if (c2032zMo8951b != null) {
                return (AccessibilityNodeProvider) c2032zMo8951b.m9621e();
            }
            return null;
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.f8161a.mo8953f(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            C2031y c2031yM9499S0 = C2031y.m9499S0(accessibilityNodeInfo);
            c2031yM9499S0.m9530J0(AbstractC1883a0.m8970M(view));
            c2031yM9499S0.m9514A0(AbstractC1883a0.m8967J(view));
            c2031yM9499S0.m9522F0(AbstractC1883a0.m9008m(view));
            c2031yM9499S0.m9536N0(AbstractC1883a0.m8959B(view));
            this.f8161a.mo7233g(view, c2031yM9499S0);
            c2031yM9499S0.m9560e(accessibilityNodeInfo.getText(), view);
            List listM8947c = C1882a.m8947c(view);
            for (int i8 = 0; i8 < listM8947c.size(); i8++) {
                c2031yM9499S0.m9555b((C2031y.a) listM8947c.get(i8));
            }
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.f8161a.mo8954h(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            return this.f8161a.mo8955i(viewGroup, view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean performAccessibilityAction(View view, int i8, Bundle bundle) {
            return this.f8161a.mo7234j(view, i8, bundle);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void sendAccessibilityEvent(View view, int i8) {
            this.f8161a.mo8956l(view, i8);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
            this.f8161a.mo8957m(view, accessibilityEvent);
        }
    }

    public C1882a() {
        this(f8158c);
    }

    /* JADX INFO: renamed from: c */
    static List m8947c(View view) {
        List list = (List) view.getTag(AbstractC0108b.f291H);
        return list == null ? Collections.EMPTY_LIST : list;
    }

    /* JADX INFO: renamed from: e */
    private boolean m8948e(ClickableSpan clickableSpan, View view) {
        if (clickableSpan != null) {
            ClickableSpan[] clickableSpanArrM9511s = C2031y.m9511s(view.createAccessibilityNodeInfo().getText());
            for (int i8 = 0; clickableSpanArrM9511s != null && i8 < clickableSpanArrM9511s.length; i8++) {
                if (clickableSpan.equals(clickableSpanArrM9511s[i8])) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    private boolean m8949k(int i8, View view) {
        WeakReference weakReference;
        SparseArray sparseArray = (SparseArray) view.getTag(AbstractC0108b.f292I);
        if (sparseArray == null || (weakReference = (WeakReference) sparseArray.get(i8)) == null) {
            return false;
        }
        ClickableSpan clickableSpan = (ClickableSpan) weakReference.get();
        if (!m8948e(clickableSpan, view)) {
            return false;
        }
        clickableSpan.onClick(view);
        return true;
    }

    /* JADX INFO: renamed from: a */
    public boolean mo8950a(View view, AccessibilityEvent accessibilityEvent) {
        return this.f8159a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    /* JADX INFO: renamed from: b */
    public C2032z mo8951b(View view) {
        AccessibilityNodeProvider accessibilityNodeProvider = this.f8159a.getAccessibilityNodeProvider(view);
        if (accessibilityNodeProvider != null) {
            return new C2032z(accessibilityNodeProvider);
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    View.AccessibilityDelegate m8952d() {
        return this.f8160b;
    }

    /* JADX INFO: renamed from: f */
    public void mo8953f(View view, AccessibilityEvent accessibilityEvent) {
        this.f8159a.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    /* JADX INFO: renamed from: g */
    public void mo7233g(View view, C2031y c2031y) {
        this.f8159a.onInitializeAccessibilityNodeInfo(view, c2031y.m9544R0());
    }

    /* JADX INFO: renamed from: h */
    public void mo8954h(View view, AccessibilityEvent accessibilityEvent) {
        this.f8159a.onPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    /* JADX INFO: renamed from: i */
    public boolean mo8955i(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        return this.f8159a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    /* JADX INFO: renamed from: j */
    public boolean mo7234j(View view, int i8, Bundle bundle) {
        List listM8947c = m8947c(view);
        boolean zPerformAccessibilityAction = false;
        for (int i9 = 0; i9 < listM8947c.size(); i9++) {
            C2031y.a aVar = (C2031y.a) listM8947c.get(i9);
            if (aVar.m9593b() == i8) {
                zPerformAccessibilityAction = aVar.m9595d(view, bundle);
                break;
            }
        }
        if (!zPerformAccessibilityAction) {
            zPerformAccessibilityAction = this.f8159a.performAccessibilityAction(view, i8, bundle);
        }
        return (zPerformAccessibilityAction || i8 != AbstractC0108b.f305a || bundle == null) ? zPerformAccessibilityAction : m8949k(bundle.getInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", -1), view);
    }

    /* JADX INFO: renamed from: l */
    public void mo8956l(View view, int i8) {
        this.f8159a.sendAccessibilityEvent(view, i8);
    }

    /* JADX INFO: renamed from: m */
    public void mo8957m(View view, AccessibilityEvent accessibilityEvent) {
        this.f8159a.sendAccessibilityEventUnchecked(view, accessibilityEvent);
    }

    public C1882a(View.AccessibilityDelegate accessibilityDelegate) {
        this.f8159a = accessibilityDelegate;
        this.f8160b = new a(this);
    }
}
