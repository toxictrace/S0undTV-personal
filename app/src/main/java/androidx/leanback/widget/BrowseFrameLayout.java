package androidx.leanback.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class BrowseFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: n */
    private InterfaceC3658b f16397n;

    /* JADX INFO: renamed from: o */
    private InterfaceC3657a f16398o;

    /* JADX INFO: renamed from: p */
    private View.OnKeyListener f16399p;

    /* JADX INFO: renamed from: androidx.leanback.widget.BrowseFrameLayout$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface InterfaceC3657a {
        /* JADX INFO: renamed from: a */
        boolean mo17676a(int i8, Rect rect);

        /* JADX INFO: renamed from: b */
        void mo17677b(View view, View view2);
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.BrowseFrameLayout$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface InterfaceC3658b {
        /* JADX INFO: renamed from: a */
        View mo17675a(View view, int i8);
    }

    public BrowseFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean zDispatchKeyEvent = super.dispatchKeyEvent(keyEvent);
        View.OnKeyListener onKeyListener = this.f16399p;
        return (onKeyListener == null || zDispatchKeyEvent) ? zDispatchKeyEvent : onKeyListener.onKey(getRootView(), keyEvent.getKeyCode(), keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public View focusSearch(View view, int i8) {
        View viewMo17675a;
        InterfaceC3658b interfaceC3658b = this.f16397n;
        return (interfaceC3658b == null || (viewMo17675a = interfaceC3658b.mo17675a(view, i8)) == null) ? super.focusSearch(view, i8) : viewMo17675a;
    }

    public InterfaceC3657a getOnChildFocusListener() {
        return this.f16398o;
    }

    public InterfaceC3658b getOnFocusSearchListener() {
        return this.f16397n;
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i8, Rect rect) {
        InterfaceC3657a interfaceC3657a = this.f16398o;
        if (interfaceC3657a == null || !interfaceC3657a.mo17676a(i8, rect)) {
            return super.onRequestFocusInDescendants(i8, rect);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        InterfaceC3657a interfaceC3657a = this.f16398o;
        if (interfaceC3657a != null) {
            interfaceC3657a.mo17677b(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    public void setOnChildFocusListener(InterfaceC3657a interfaceC3657a) {
        this.f16398o = interfaceC3657a;
    }

    public void setOnDispatchKeyListener(View.OnKeyListener onKeyListener) {
        this.f16399p = onKeyListener;
    }

    public void setOnFocusSearchListener(InterfaceC3658b interfaceC3658b) {
        this.f16397n = interfaceC3658b;
    }

    public BrowseFrameLayout(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
    }
}
