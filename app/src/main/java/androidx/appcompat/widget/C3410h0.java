package androidx.appcompat.widget;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import p297g.AbstractC6154c;
import p297g.AbstractC6156e;
import p297g.AbstractC6157f;
import p297g.AbstractC6159h;

/* JADX INFO: renamed from: androidx.appcompat.widget.h0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C3410h0 {

    /* JADX INFO: renamed from: a */
    private final Context f14085a;

    /* JADX INFO: renamed from: b */
    private final View f14086b;

    /* JADX INFO: renamed from: c */
    private final TextView f14087c;

    /* JADX INFO: renamed from: d */
    private final WindowManager.LayoutParams f14088d;

    /* JADX INFO: renamed from: e */
    private final Rect f14089e;

    /* JADX INFO: renamed from: f */
    private final int[] f14090f;

    /* JADX INFO: renamed from: g */
    private final int[] f14091g;

    C3410h0(Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.f14088d = layoutParams;
        this.f14089e = new Rect();
        this.f14090f = new int[2];
        this.f14091g = new int[2];
        this.f14085a = context;
        View viewInflate = LayoutInflater.from(context).inflate(AbstractC6157f.f27485k, (ViewGroup) null);
        this.f14086b = viewInflate;
        this.f14087c = (TextView) viewInflate.findViewById(AbstractC6156e.f27468l);
        layoutParams.setTitle(getClass().getSimpleName());
        layoutParams.packageName = context.getPackageName();
        layoutParams.type = 1002;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.windowAnimations = AbstractC6159h.f27499a;
        layoutParams.flags = 24;
    }

    /* JADX INFO: renamed from: a */
    private void m15423a(View view, int i8, int i9, boolean z8, WindowManager.LayoutParams layoutParams) {
        int height;
        int i10;
        layoutParams.token = view.getApplicationWindowToken();
        int dimensionPixelOffset = this.f14085a.getResources().getDimensionPixelOffset(AbstractC6154c.f27409g);
        if (view.getWidth() < dimensionPixelOffset) {
            i8 = view.getWidth() / 2;
        }
        if (view.getHeight() >= dimensionPixelOffset) {
            int dimensionPixelOffset2 = this.f14085a.getResources().getDimensionPixelOffset(AbstractC6154c.f27408f);
            height = i9 + dimensionPixelOffset2;
            i10 = i9 - dimensionPixelOffset2;
        } else {
            height = view.getHeight();
            i10 = 0;
        }
        layoutParams.gravity = 49;
        int dimensionPixelOffset3 = this.f14085a.getResources().getDimensionPixelOffset(z8 ? AbstractC6154c.f27411i : AbstractC6154c.f27410h);
        View viewM15424b = m15424b(view);
        if (viewM15424b == null) {
            Log.e("TooltipPopup", "Cannot find app view");
            return;
        }
        viewM15424b.getWindowVisibleDisplayFrame(this.f14089e);
        Rect rect = this.f14089e;
        if (rect.left < 0 && rect.top < 0) {
            Resources resources = this.f14085a.getResources();
            int identifier = resources.getIdentifier("status_bar_height", "dimen", "android");
            int dimensionPixelSize = identifier != 0 ? resources.getDimensionPixelSize(identifier) : 0;
            DisplayMetrics displayMetrics = resources.getDisplayMetrics();
            this.f14089e.set(0, dimensionPixelSize, displayMetrics.widthPixels, displayMetrics.heightPixels);
        }
        viewM15424b.getLocationOnScreen(this.f14091g);
        view.getLocationOnScreen(this.f14090f);
        int[] iArr = this.f14090f;
        int i11 = iArr[0];
        int[] iArr2 = this.f14091g;
        int i12 = i11 - iArr2[0];
        iArr[0] = i12;
        iArr[1] = iArr[1] - iArr2[1];
        layoutParams.x = (i12 + i8) - (viewM15424b.getWidth() / 2);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        this.f14086b.measure(iMakeMeasureSpec, iMakeMeasureSpec);
        int measuredHeight = this.f14086b.getMeasuredHeight();
        int i13 = this.f14090f[1];
        int i14 = ((i10 + i13) - dimensionPixelOffset3) - measuredHeight;
        int i15 = i13 + height + dimensionPixelOffset3;
        if (z8) {
            if (i14 >= 0) {
                layoutParams.y = i14;
                return;
            } else {
                layoutParams.y = i15;
                return;
            }
        }
        if (measuredHeight + i15 <= this.f14089e.height()) {
            layoutParams.y = i15;
        } else {
            layoutParams.y = i14;
        }
    }

    /* JADX INFO: renamed from: b */
    private static View m15424b(View view) {
        View rootView = view.getRootView();
        ViewGroup.LayoutParams layoutParams = rootView.getLayoutParams();
        if (!(layoutParams instanceof WindowManager.LayoutParams) || ((WindowManager.LayoutParams) layoutParams).type != 2) {
            for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
                if (context instanceof Activity) {
                    return ((Activity) context).getWindow().getDecorView();
                }
            }
        }
        return rootView;
    }

    /* JADX INFO: renamed from: c */
    void m15425c() {
        if (m15426d()) {
            ((WindowManager) this.f14085a.getSystemService("window")).removeView(this.f14086b);
        }
    }

    /* JADX INFO: renamed from: d */
    boolean m15426d() {
        return this.f14086b.getParent() != null;
    }

    /* JADX INFO: renamed from: e */
    void m15427e(View view, int i8, int i9, boolean z8, CharSequence charSequence) {
        if (m15426d()) {
            m15425c();
        }
        this.f14087c.setText(charSequence);
        m15423a(view, i8, i9, z8, this.f14088d);
        ((WindowManager) this.f14085a.getSystemService("window")).addView(this.f14086b, this.f14088d);
    }
}
