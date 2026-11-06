package androidx.appcompat.widget;

import android.content.Context;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.PopupWindow;
import androidx.appcompat.view.menu.C3337d;
import androidx.appcompat.view.menu.C3340g;

/* JADX INFO: renamed from: androidx.appcompat.widget.S */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3374S {

    /* JADX INFO: renamed from: a */
    private final Context f13842a;

    /* JADX INFO: renamed from: b */
    private final C3337d f13843b;

    /* JADX INFO: renamed from: c */
    private final View f13844c;

    /* JADX INFO: renamed from: d */
    final C3340g f13845d;

    /* JADX INFO: renamed from: androidx.appcompat.widget.S$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b implements PopupWindow.OnDismissListener {
        b() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            C3374S.this.getClass();
        }
    }

    public C3374S(Context context, View view, int i8, int i9, int i10) {
        this.f13842a = context;
        this.f13844c = view;
        C3337d c3337d = new C3337d(context);
        this.f13843b = c3337d;
        c3337d.mo14944M(new a());
        C3340g c3340g = new C3340g(context, c3337d, view, false, i9, i10);
        this.f13845d = c3340g;
        c3340g.m15016h(i8);
        c3340g.m15017i(new b());
    }

    /* JADX INFO: renamed from: a */
    public Menu m15221a() {
        return this.f13843b;
    }

    /* JADX INFO: renamed from: b */
    public void m15222b(boolean z8) {
        this.f13845d.m15015g(z8);
    }

    /* JADX INFO: renamed from: c */
    public void m15223c() {
        this.f13845d.m15019k();
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.S$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements C3337d.a {
        a() {
        }

        @Override // androidx.appcompat.view.menu.C3337d.a
        /* JADX INFO: renamed from: a */
        public boolean mo14974a(C3337d c3337d, MenuItem menuItem) {
            C3374S.this.getClass();
            return false;
        }

        @Override // androidx.appcompat.view.menu.C3337d.a
        /* JADX INFO: renamed from: b */
        public void mo14975b(C3337d c3337d) {
        }
    }
}
