package androidx.leanback.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import p354m0.AbstractC6601l;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class SearchEditText extends AbstractC3656B0 {

    /* JADX INFO: renamed from: u */
    InterfaceC3709b f16763u;

    /* JADX INFO: renamed from: androidx.leanback.widget.SearchEditText$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class RunnableC3708a implements Runnable {
        RunnableC3708a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            InterfaceC3709b interfaceC3709b = SearchEditText.this.f16763u;
            if (interfaceC3709b != null) {
                interfaceC3709b.mo18459a();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.SearchEditText$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface InterfaceC3709b {
        /* JADX INFO: renamed from: a */
        void mo18459a();
    }

    public SearchEditText(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC6601l.f29215a);
    }

    @Override // androidx.leanback.widget.AbstractC3656B0
    /* JADX INFO: renamed from: e */
    public /* bridge */ /* synthetic */ void mo17961e() {
        super.mo17961e();
    }

    @Override // androidx.leanback.widget.AbstractC3656B0
    /* JADX INFO: renamed from: g */
    public /* bridge */ /* synthetic */ void mo17962g(String str, String str2) {
        super.mo17962g(str, str2);
    }

    @Override // androidx.leanback.widget.AbstractC3656B0, android.view.View
    public /* bridge */ /* synthetic */ void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onKeyPreIme(int i8, KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4 && this.f16763u != null) {
            post(new RunnableC3708a());
        }
        return super.onKeyPreIme(i8, keyEvent);
    }

    @Override // androidx.leanback.widget.AbstractC3656B0, android.widget.TextView
    public /* bridge */ /* synthetic */ void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(callback);
    }

    @Override // androidx.leanback.widget.AbstractC3656B0
    public /* bridge */ /* synthetic */ void setFinalRecognizedText(CharSequence charSequence) {
        super.setFinalRecognizedText(charSequence);
    }

    public void setOnKeyboardDismissListener(InterfaceC3709b interfaceC3709b) {
        this.f16763u = interfaceC3709b;
    }

    public SearchEditText(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
    }
}
