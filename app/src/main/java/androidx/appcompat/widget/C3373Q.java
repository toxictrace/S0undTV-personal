package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.transition.Transition;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import androidx.appcompat.view.menu.C3336c;
import androidx.appcompat.view.menu.C3337d;
import androidx.appcompat.view.menu.C3338e;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: androidx.appcompat.widget.Q */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3373Q extends AbstractC3371O implements InterfaceC3372P {

    /* JADX INFO: renamed from: X */
    private static Method f13836X;

    /* JADX INFO: renamed from: W */
    private InterfaceC3372P f13837W;

    /* JADX INFO: renamed from: androidx.appcompat.widget.Q$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class a {
        /* JADX INFO: renamed from: a */
        static void m15220a(PopupWindow popupWindow, boolean z8) {
            popupWindow.setTouchModal(z8);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.Q$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class b extends AbstractC3367K {

        /* JADX INFO: renamed from: A */
        final int f13838A;

        /* JADX INFO: renamed from: B */
        private InterfaceC3372P f13839B;

        /* JADX INFO: renamed from: C */
        private MenuItem f13840C;

        /* JADX INFO: renamed from: z */
        final int f13841z;

        public b(Context context, boolean z8) {
            super(context, z8);
            if (1 == context.getResources().getConfiguration().getLayoutDirection()) {
                this.f13841z = 21;
                this.f13838A = 22;
            } else {
                this.f13841z = 22;
                this.f13838A = 21;
            }
        }

        @Override // androidx.appcompat.widget.AbstractC3367K
        /* JADX INFO: renamed from: d */
        public /* bridge */ /* synthetic */ int mo15151d(int i8, int i9, int i10, int i11, int i12) {
            return super.mo15151d(i8, i9, i10, i11, i12);
        }

        @Override // androidx.appcompat.widget.AbstractC3367K
        /* JADX INFO: renamed from: e */
        public /* bridge */ /* synthetic */ boolean mo15152e(MotionEvent motionEvent, int i8) {
            return super.mo15152e(motionEvent, i8);
        }

        @Override // androidx.appcompat.widget.AbstractC3367K, android.view.ViewGroup, android.view.View
        public /* bridge */ /* synthetic */ boolean hasFocus() {
            return super.hasFocus();
        }

        @Override // androidx.appcompat.widget.AbstractC3367K, android.view.View
        public /* bridge */ /* synthetic */ boolean hasWindowFocus() {
            return super.hasWindowFocus();
        }

        @Override // androidx.appcompat.widget.AbstractC3367K, android.view.View
        public /* bridge */ /* synthetic */ boolean isFocused() {
            return super.isFocused();
        }

        @Override // androidx.appcompat.widget.AbstractC3367K, android.view.View
        public /* bridge */ /* synthetic */ boolean isInTouchMode() {
            return super.isInTouchMode();
        }

        @Override // androidx.appcompat.widget.AbstractC3367K, android.view.View
        public boolean onHoverEvent(MotionEvent motionEvent) {
            C3336c c3336c;
            int headersCount;
            int iPointToPosition;
            int i8;
            if (this.f13839B != null) {
                ListAdapter adapter = getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    headersCount = headerViewListAdapter.getHeadersCount();
                    c3336c = (C3336c) headerViewListAdapter.getWrappedAdapter();
                } else {
                    c3336c = (C3336c) adapter;
                    headersCount = 0;
                }
                C3338e item = (motionEvent.getAction() == 10 || (iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i8 = iPointToPosition - headersCount) < 0 || i8 >= c3336c.getCount()) ? null : c3336c.getItem(i8);
                MenuItem menuItem = this.f13840C;
                if (menuItem != item) {
                    C3337d c3337dM14922b = c3336c.m14922b();
                    if (menuItem != null) {
                        this.f13839B.mo14919b(c3337dM14922b, menuItem);
                    }
                    this.f13840C = item;
                    if (item != null) {
                        this.f13839B.mo14918a(c3337dM14922b, item);
                    }
                }
            }
            return super.onHoverEvent(motionEvent);
        }

        @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
        public boolean onKeyDown(int i8, KeyEvent keyEvent) {
            ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
            if (listMenuItemView != null && i8 == this.f13841z) {
                if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                    performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
                }
                return true;
            }
            if (listMenuItemView == null || i8 != this.f13838A) {
                return super.onKeyDown(i8, keyEvent);
            }
            setSelection(-1);
            ListAdapter adapter = getAdapter();
            (adapter instanceof HeaderViewListAdapter ? (C3336c) ((HeaderViewListAdapter) adapter).getWrappedAdapter() : (C3336c) adapter).m14922b().m14956d(false);
            return true;
        }

        @Override // androidx.appcompat.widget.AbstractC3367K, android.widget.AbsListView, android.view.View
        public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent motionEvent) {
            return super.onTouchEvent(motionEvent);
        }

        public void setHoverListener(InterfaceC3372P interfaceC3372P) {
            this.f13839B = interfaceC3372P;
        }

        @Override // androidx.appcompat.widget.AbstractC3367K, android.widget.AbsListView
        public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
            super.setSelector(drawable);
        }
    }

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                f13836X = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
            Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    public C3373Q(Context context, AttributeSet attributeSet, int i8, int i9) {
        super(context, attributeSet, i8, i9);
    }

    /* JADX INFO: renamed from: E */
    public void m15216E(Object obj) {
        this.f13815S.setEnterTransition((Transition) obj);
    }

    /* JADX INFO: renamed from: F */
    public void m15217F(Object obj) {
        this.f13815S.setExitTransition((Transition) obj);
    }

    /* JADX INFO: renamed from: G */
    public void m15218G(InterfaceC3372P interfaceC3372P) {
        this.f13837W = interfaceC3372P;
    }

    /* JADX INFO: renamed from: H */
    public void m15219H(boolean z8) {
        if (Build.VERSION.SDK_INT > 28) {
            a.m15220a(this.f13815S, z8);
            return;
        }
        Method method = f13836X;
        if (method != null) {
            try {
                method.invoke(this.f13815S, Boolean.valueOf(z8));
            } catch (Exception unused) {
                Log.i("MenuPopupWindow", "Could not invoke setTouchModal() on PopupWindow. Oh well.");
            }
        }
    }

    @Override // androidx.appcompat.widget.InterfaceC3372P
    /* JADX INFO: renamed from: a */
    public void mo14918a(C3337d c3337d, MenuItem menuItem) {
        InterfaceC3372P interfaceC3372P = this.f13837W;
        if (interfaceC3372P != null) {
            interfaceC3372P.mo14918a(c3337d, menuItem);
        }
    }

    @Override // androidx.appcompat.widget.InterfaceC3372P
    /* JADX INFO: renamed from: b */
    public void mo14919b(C3337d c3337d, MenuItem menuItem) {
        InterfaceC3372P interfaceC3372P = this.f13837W;
        if (interfaceC3372P != null) {
            interfaceC3372P.mo14919b(c3337d, menuItem);
        }
    }

    @Override // androidx.appcompat.widget.AbstractC3371O
    /* JADX INFO: renamed from: f */
    AbstractC3367K mo15196f(Context context, boolean z8) {
        b bVar = new b(context, z8);
        bVar.setHoverListener(this);
        return bVar;
    }
}
