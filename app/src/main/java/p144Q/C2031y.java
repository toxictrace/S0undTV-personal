package p144Q;

import android.R;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.media.session.AbstractC3307b;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import p009B.AbstractC0108b;
import p099L.C1495c;

/* JADX INFO: renamed from: Q.y */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C2031y {

    /* JADX INFO: renamed from: d */
    private static int f8530d;

    /* JADX INFO: renamed from: a */
    private final AccessibilityNodeInfo f8531a;

    /* JADX INFO: renamed from: b */
    public int f8532b = -1;

    /* JADX INFO: renamed from: c */
    private int f8533c = -1;

    /* JADX INFO: renamed from: Q.y$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class a {

        /* JADX INFO: renamed from: G */
        public static final a f8540G;

        /* JADX INFO: renamed from: H */
        public static final a f8541H;

        /* JADX INFO: renamed from: I */
        public static final a f8542I;

        /* JADX INFO: renamed from: J */
        public static final a f8543J;

        /* JADX INFO: renamed from: K */
        public static final a f8544K;

        /* JADX INFO: renamed from: L */
        public static final a f8545L;

        /* JADX INFO: renamed from: M */
        public static final a f8546M;

        /* JADX INFO: renamed from: N */
        public static final a f8547N;

        /* JADX INFO: renamed from: O */
        public static final a f8548O;

        /* JADX INFO: renamed from: P */
        public static final a f8549P;

        /* JADX INFO: renamed from: Q */
        public static final a f8550Q;

        /* JADX INFO: renamed from: R */
        public static final a f8551R;

        /* JADX INFO: renamed from: S */
        public static final a f8552S;

        /* JADX INFO: renamed from: T */
        public static final a f8553T;

        /* JADX INFO: renamed from: U */
        public static final a f8554U;

        /* JADX INFO: renamed from: V */
        public static final a f8555V;

        /* JADX INFO: renamed from: W */
        public static final a f8556W;

        /* JADX INFO: renamed from: a */
        final Object f8579a;

        /* JADX INFO: renamed from: b */
        private final int f8580b;

        /* JADX INFO: renamed from: c */
        private final Class f8581c;

        /* JADX INFO: renamed from: d */
        protected final InterfaceC2006B f8582d;

        /* JADX INFO: renamed from: e */
        public static final a f8557e = new a(1, null);

        /* JADX INFO: renamed from: f */
        public static final a f8558f = new a(2, null);

        /* JADX INFO: renamed from: g */
        public static final a f8559g = new a(4, null);

        /* JADX INFO: renamed from: h */
        public static final a f8560h = new a(8, null);

        /* JADX INFO: renamed from: i */
        public static final a f8561i = new a(16, null);

        /* JADX INFO: renamed from: j */
        public static final a f8562j = new a(32, null);

        /* JADX INFO: renamed from: k */
        public static final a f8563k = new a(64, null);

        /* JADX INFO: renamed from: l */
        public static final a f8564l = new a(128, null);

        /* JADX INFO: renamed from: m */
        public static final a f8565m = new a(256, (CharSequence) null, InterfaceC2006B.b.class);

        /* JADX INFO: renamed from: n */
        public static final a f8566n = new a(512, (CharSequence) null, InterfaceC2006B.b.class);

        /* JADX INFO: renamed from: o */
        public static final a f8567o = new a(1024, (CharSequence) null, InterfaceC2006B.c.class);

        /* JADX INFO: renamed from: p */
        public static final a f8568p = new a(2048, (CharSequence) null, InterfaceC2006B.c.class);

        /* JADX INFO: renamed from: q */
        public static final a f8569q = new a(4096, null);

        /* JADX INFO: renamed from: r */
        public static final a f8570r = new a(8192, null);

        /* JADX INFO: renamed from: s */
        public static final a f8571s = new a(16384, null);

        /* JADX INFO: renamed from: t */
        public static final a f8572t = new a(32768, null);

        /* JADX INFO: renamed from: u */
        public static final a f8573u = new a(65536, null);

        /* JADX INFO: renamed from: v */
        public static final a f8574v = new a(131072, (CharSequence) null, InterfaceC2006B.g.class);

        /* JADX INFO: renamed from: w */
        public static final a f8575w = new a(262144, null);

        /* JADX INFO: renamed from: x */
        public static final a f8576x = new a(524288, null);

        /* JADX INFO: renamed from: y */
        public static final a f8577y = new a(1048576, null);

        /* JADX INFO: renamed from: z */
        public static final a f8578z = new a(2097152, (CharSequence) null, InterfaceC2006B.h.class);

        /* JADX INFO: renamed from: A */
        public static final a f8534A = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN, R.id.accessibilityActionShowOnScreen, null, null, null);

        /* JADX INFO: renamed from: B */
        public static final a f8535B = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION, R.id.accessibilityActionScrollToPosition, null, null, InterfaceC2006B.e.class);

        /* JADX INFO: renamed from: C */
        public static final a f8536C = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP, R.id.accessibilityActionScrollUp, null, null, null);

        /* JADX INFO: renamed from: D */
        public static final a f8537D = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT, R.id.accessibilityActionScrollLeft, null, null, null);

        /* JADX INFO: renamed from: E */
        public static final a f8538E = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN, R.id.accessibilityActionScrollDown, null, null, null);

        /* JADX INFO: renamed from: F */
        public static final a f8539F = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT, R.id.accessibilityActionScrollRight, null, null, null);

        static {
            int i8 = Build.VERSION.SDK_INT;
            f8540G = new a(i8 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP : null, R.id.accessibilityActionPageUp, null, null, null);
            f8541H = new a(i8 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN : null, R.id.accessibilityActionPageDown, null, null, null);
            f8542I = new a(i8 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT : null, R.id.accessibilityActionPageLeft, null, null, null);
            f8543J = new a(i8 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT : null, R.id.accessibilityActionPageRight, null, null, null);
            f8544K = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK, R.id.accessibilityActionContextClick, null, null, null);
            f8545L = new a(i8 >= 24 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS : null, R.id.accessibilityActionSetProgress, null, null, InterfaceC2006B.f.class);
            f8546M = new a(i8 >= 26 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW : null, R.id.accessibilityActionMoveWindow, null, null, InterfaceC2006B.d.class);
            f8547N = new a(i8 >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP : null, R.id.accessibilityActionShowTooltip, null, null, null);
            f8548O = new a(i8 >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP : null, R.id.accessibilityActionHideTooltip, null, null, null);
            f8549P = new a(i8 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD : null, R.id.accessibilityActionPressAndHold, null, null, null);
            f8550Q = new a(i8 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER : null, R.id.accessibilityActionImeEnter, null, null, null);
            f8551R = new a(i8 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_START : null, R.id.accessibilityActionDragStart, null, null, null);
            f8552S = new a(i8 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_DROP : null, R.id.accessibilityActionDragDrop, null, null, null);
            f8553T = new a(i8 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_CANCEL : null, R.id.accessibilityActionDragCancel, null, null, null);
            f8554U = new a(i8 >= 33 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TEXT_SUGGESTIONS : null, R.id.accessibilityActionShowTextSuggestions, null, null, null);
            f8555V = new a(i8 >= 34 ? d.m9600a() : null, R.id.accessibilityActionScrollInDirection, null, null, null);
            f8556W = new a(C1495c.m6974a() ? f.m9609a() : null, R.id.ALT, null, null, null);
        }

        public a(int i8, CharSequence charSequence) {
            this(null, i8, charSequence, null, null);
        }

        /* JADX INFO: renamed from: a */
        public a m9592a(CharSequence charSequence, InterfaceC2006B interfaceC2006B) {
            return new a(null, this.f8580b, charSequence, interfaceC2006B, this.f8581c);
        }

        /* JADX INFO: renamed from: b */
        public int m9593b() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.f8579a).getId();
        }

        /* JADX INFO: renamed from: c */
        public CharSequence m9594c() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.f8579a).getLabel();
        }

        /* JADX INFO: renamed from: d */
        public boolean m9595d(View view, Bundle bundle) {
            if (this.f8582d == null) {
                return false;
            }
            Class cls = this.f8581c;
            if (cls != null) {
                try {
                    AbstractC3307b.m14783a(cls.getDeclaredConstructor(null).newInstance(null));
                    throw null;
                } catch (Exception e9) {
                    Class cls2 = this.f8581c;
                    Log.e("A11yActionCompat", "Failed to execute command with argument class ViewCommandArgument: " + (cls2 == null ? "null" : cls2.getName()), e9);
                }
            }
            return this.f8582d.mo4166a(view, null);
        }

        public boolean equals(Object obj) {
            if (obj == null || !(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            Object obj2 = this.f8579a;
            if (obj2 == null) {
                return aVar.f8579a == null;
            }
            return obj2.equals(aVar.f8579a);
        }

        public int hashCode() {
            Object obj = this.f8579a;
            if (obj != null) {
                return obj.hashCode();
            }
            return 0;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("AccessibilityActionCompat: ");
            String strM9506i = C2031y.m9506i(this.f8580b);
            if (strM9506i.equals("ACTION_UNKNOWN") && m9594c() != null) {
                strM9506i = m9594c().toString();
            }
            sb.append(strM9506i);
            return sb.toString();
        }

        public a(int i8, CharSequence charSequence, InterfaceC2006B interfaceC2006B) {
            this(null, i8, charSequence, interfaceC2006B, null);
        }

        a(Object obj) {
            this(obj, 0, null, null, null);
        }

        private a(int i8, CharSequence charSequence, Class cls) {
            this(null, i8, charSequence, null, cls);
        }

        a(Object obj, int i8, CharSequence charSequence, InterfaceC2006B interfaceC2006B, Class cls) {
            this.f8580b = i8;
            this.f8582d = interfaceC2006B;
            if (obj == null) {
                this.f8579a = new AccessibilityNodeInfo.AccessibilityAction(i8, charSequence);
            } else {
                this.f8579a = obj;
            }
            this.f8581c = cls;
        }
    }

    /* JADX INFO: renamed from: Q.y$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class b {
        /* JADX INFO: renamed from: a */
        public static CharSequence m9596a(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getStateDescription();
        }

        /* JADX INFO: renamed from: b */
        public static void m9597b(AccessibilityNodeInfo accessibilityNodeInfo, CharSequence charSequence) {
            accessibilityNodeInfo.setStateDescription(charSequence);
        }
    }

    /* JADX INFO: renamed from: Q.y$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class c {
        /* JADX INFO: renamed from: a */
        public static String m9598a(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getUniqueId();
        }

        /* JADX INFO: renamed from: b */
        public static boolean m9599b(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.isTextSelectable();
        }
    }

    /* JADX INFO: renamed from: Q.y$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class d {
        /* JADX INFO: renamed from: a */
        public static AccessibilityNodeInfo.AccessibilityAction m9600a() {
            return AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_IN_DIRECTION;
        }

        /* JADX INFO: renamed from: b */
        public static void m9601b(AccessibilityNodeInfo accessibilityNodeInfo, Rect rect) {
            accessibilityNodeInfo.getBoundsInWindow(rect);
        }

        /* JADX INFO: renamed from: c */
        public static CharSequence m9602c(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getContainerTitle();
        }

        /* JADX INFO: renamed from: d */
        public static boolean m9603d(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.isAccessibilityDataSensitive();
        }
    }

    /* JADX INFO: renamed from: Q.y$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class e {
        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public static int m9605b(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getChecked();
        }

        /* JADX INFO: renamed from: c */
        public static int m9606c(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getExpandedState();
        }

        /* JADX INFO: renamed from: d */
        public static CharSequence m9607d(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getSupplementalDescription();
        }

        /* JADX INFO: renamed from: e */
        public static boolean m9608e(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.isFieldRequired();
        }
    }

    /* JADX INFO: renamed from: Q.y$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class f {
        /* JADX INFO: renamed from: a */
        public static AccessibilityNodeInfo.AccessibilityAction m9609a() {
            return AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_EXTENDED_SELECTION;
        }
    }

    /* JADX INFO: renamed from: Q.y$g */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class g {

        /* JADX INFO: renamed from: a */
        final Object f8583a;

        g(Object obj) {
            this.f8583a = obj;
        }

        /* JADX INFO: renamed from: a */
        public static g m9610a(int i8, int i9, boolean z8, int i10) {
            return new g(AccessibilityNodeInfo.CollectionInfo.obtain(i8, i9, z8, i10));
        }
    }

    /* JADX INFO: renamed from: Q.y$h */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class h {

        /* JADX INFO: renamed from: a */
        final Object f8584a;

        h(Object obj) {
            this.f8584a = obj;
        }

        /* JADX INFO: renamed from: f */
        public static h m9611f(int i8, int i9, int i10, int i11, boolean z8, boolean z9) {
            return new h(AccessibilityNodeInfo.CollectionItemInfo.obtain(i8, i9, i10, i11, z8, z9));
        }

        /* JADX INFO: renamed from: a */
        public int m9612a() {
            return ((AccessibilityNodeInfo.CollectionItemInfo) this.f8584a).getColumnIndex();
        }

        /* JADX INFO: renamed from: b */
        public int m9613b() {
            return ((AccessibilityNodeInfo.CollectionItemInfo) this.f8584a).getColumnSpan();
        }

        /* JADX INFO: renamed from: c */
        public int m9614c() {
            return ((AccessibilityNodeInfo.CollectionItemInfo) this.f8584a).getRowIndex();
        }

        /* JADX INFO: renamed from: d */
        public int m9615d() {
            return ((AccessibilityNodeInfo.CollectionItemInfo) this.f8584a).getRowSpan();
        }

        /* JADX INFO: renamed from: e */
        public boolean m9616e() {
            return ((AccessibilityNodeInfo.CollectionItemInfo) this.f8584a).isSelected();
        }
    }

    private C2031y(AccessibilityNodeInfo accessibilityNodeInfo) {
        this.f8531a = accessibilityNodeInfo;
    }

    /* JADX INFO: renamed from: B */
    private SparseArray m9495B(View view) {
        SparseArray sparseArrayM9496D = m9496D(view);
        if (sparseArrayM9496D != null) {
            return sparseArrayM9496D;
        }
        SparseArray sparseArray = new SparseArray();
        view.setTag(AbstractC0108b.f292I, sparseArray);
        return sparseArray;
    }

    /* JADX INFO: renamed from: D */
    private SparseArray m9496D(View view) {
        return (SparseArray) view.getTag(AbstractC0108b.f292I);
    }

    /* JADX INFO: renamed from: K */
    private boolean m9497K() {
        return !m9504g("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").isEmpty();
    }

    /* JADX INFO: renamed from: L */
    private int m9498L(ClickableSpan clickableSpan, SparseArray sparseArray) {
        if (sparseArray != null) {
            for (int i8 = 0; i8 < sparseArray.size(); i8++) {
                if (clickableSpan.equals((ClickableSpan) ((WeakReference) sparseArray.valueAt(i8)).get())) {
                    return sparseArray.keyAt(i8);
                }
            }
        }
        int i9 = f8530d;
        f8530d = i9 + 1;
        return i9;
    }

    /* JADX INFO: renamed from: S0 */
    public static C2031y m9499S0(AccessibilityNodeInfo accessibilityNodeInfo) {
        return new C2031y(accessibilityNodeInfo);
    }

    /* JADX INFO: renamed from: d */
    private void m9500d(ClickableSpan clickableSpan, Spanned spanned, int i8) {
        m9504g("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").add(Integer.valueOf(spanned.getSpanStart(clickableSpan)));
        m9504g("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY").add(Integer.valueOf(spanned.getSpanEnd(clickableSpan)));
        m9504g("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY").add(Integer.valueOf(spanned.getSpanFlags(clickableSpan)));
        m9504g("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY").add(Integer.valueOf(i8));
    }

    /* JADX INFO: renamed from: e0 */
    public static C2031y m9501e0() {
        return m9499S0(AccessibilityNodeInfo.obtain());
    }

    /* JADX INFO: renamed from: f */
    private void m9502f() {
        this.f8531a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
        this.f8531a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
        this.f8531a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
        this.f8531a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
    }

    /* JADX INFO: renamed from: f0 */
    public static C2031y m9503f0(C2031y c2031y) {
        return m9499S0(AccessibilityNodeInfo.obtain(c2031y.f8531a));
    }

    /* JADX INFO: renamed from: g */
    private List m9504g(String str) {
        ArrayList<Integer> integerArrayList = this.f8531a.getExtras().getIntegerArrayList(str);
        if (integerArrayList != null) {
            return integerArrayList;
        }
        ArrayList<Integer> arrayList = new ArrayList<>();
        this.f8531a.getExtras().putIntegerArrayList(str, arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: g0 */
    public static C2031y m9505g0(View view) {
        return m9499S0(AccessibilityNodeInfo.obtain(view));
    }

    /* JADX INFO: renamed from: i */
    static String m9506i(int i8) {
        if (i8 == 1) {
            return "ACTION_FOCUS";
        }
        if (i8 == 2) {
            return "ACTION_CLEAR_FOCUS";
        }
        switch (i8) {
            case 4:
                return "ACTION_SELECT";
            case 8:
                return "ACTION_CLEAR_SELECTION";
            case 16:
                return "ACTION_CLICK";
            case 32:
                return "ACTION_LONG_CLICK";
            case 64:
                return "ACTION_ACCESSIBILITY_FOCUS";
            case 128:
                return "ACTION_CLEAR_ACCESSIBILITY_FOCUS";
            case 256:
                return "ACTION_NEXT_AT_MOVEMENT_GRANULARITY";
            case 512:
                return "ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY";
            case 1024:
                return "ACTION_NEXT_HTML_ELEMENT";
            case 2048:
                return "ACTION_PREVIOUS_HTML_ELEMENT";
            case 4096:
                return "ACTION_SCROLL_FORWARD";
            case 8192:
                return "ACTION_SCROLL_BACKWARD";
            case 16384:
                return "ACTION_COPY";
            case 32768:
                return "ACTION_PASTE";
            case 65536:
                return "ACTION_CUT";
            case 131072:
                return "ACTION_SET_SELECTION";
            case 262144:
                return "ACTION_EXPAND";
            case 524288:
                return "ACTION_COLLAPSE";
            case 2097152:
                return "ACTION_SET_TEXT";
            case R.id.accessibilityActionMoveWindow:
                return "ACTION_MOVE_WINDOW";
            default:
                switch (i8) {
                    case R.id.accessibilityActionShowOnScreen:
                        return "ACTION_SHOW_ON_SCREEN";
                    case R.id.accessibilityActionScrollToPosition:
                        return "ACTION_SCROLL_TO_POSITION";
                    case R.id.accessibilityActionScrollUp:
                        return "ACTION_SCROLL_UP";
                    case R.id.accessibilityActionScrollLeft:
                        return "ACTION_SCROLL_LEFT";
                    case R.id.accessibilityActionScrollDown:
                        return "ACTION_SCROLL_DOWN";
                    case R.id.accessibilityActionScrollRight:
                        return "ACTION_SCROLL_RIGHT";
                    case R.id.accessibilityActionContextClick:
                        return "ACTION_CONTEXT_CLICK";
                    case R.id.accessibilityActionSetProgress:
                        return "ACTION_SET_PROGRESS";
                    default:
                        switch (i8) {
                            case R.id.accessibilityActionShowTooltip:
                                return "ACTION_SHOW_TOOLTIP";
                            case R.id.accessibilityActionHideTooltip:
                                return "ACTION_HIDE_TOOLTIP";
                            case R.id.accessibilityActionPageUp:
                                return "ACTION_PAGE_UP";
                            case R.id.accessibilityActionPageDown:
                                return "ACTION_PAGE_DOWN";
                            case R.id.accessibilityActionPageLeft:
                                return "ACTION_PAGE_LEFT";
                            case R.id.accessibilityActionPageRight:
                                return "ACTION_PAGE_RIGHT";
                            case R.id.accessibilityActionPressAndHold:
                                return "ACTION_PRESS_AND_HOLD";
                            default:
                                switch (i8) {
                                    case R.id.accessibilityActionImeEnter:
                                        return "ACTION_IME_ENTER";
                                    case R.id.accessibilityActionDragStart:
                                        return "ACTION_DRAG_START";
                                    case R.id.accessibilityActionDragDrop:
                                        return "ACTION_DRAG_DROP";
                                    case R.id.accessibilityActionDragCancel:
                                        return "ACTION_DRAG_CANCEL";
                                    default:
                                        switch (i8) {
                                            case R.id.accessibilityActionScrollInDirection:
                                                return "ACTION_SCROLL_IN_DIRECTION";
                                            case R.id.ALT:
                                                return "ACTION_SET_EXTENDED_SELECTION";
                                            default:
                                                return "ACTION_UNKNOWN";
                                        }
                                }
                        }
                }
        }
    }

    /* JADX INFO: renamed from: j0 */
    private void m9507j0(View view) {
        SparseArray sparseArrayM9496D = m9496D(view);
        if (sparseArrayM9496D != null) {
            ArrayList arrayList = new ArrayList();
            for (int i8 = 0; i8 < sparseArrayM9496D.size(); i8++) {
                if (((WeakReference) sparseArrayM9496D.valueAt(i8)).get() == null) {
                    arrayList.add(Integer.valueOf(i8));
                }
            }
            for (int i9 = 0; i9 < arrayList.size(); i9++) {
                sparseArrayM9496D.remove(((Integer) arrayList.get(i9)).intValue());
            }
        }
    }

    /* JADX INFO: renamed from: k */
    private boolean m9508k(int i8) {
        Bundle bundleM9590z = m9590z();
        return bundleM9590z != null && (bundleM9590z.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & i8) == i8;
    }

    /* JADX INFO: renamed from: l0 */
    private void m9509l0(int i8, boolean z8) {
        Bundle bundleM9590z = m9590z();
        if (bundleM9590z != null) {
            int i9 = bundleM9590z.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (~i8);
            if (!z8) {
                i8 = 0;
            }
            bundleM9590z.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", i8 | i9);
        }
    }

    /* JADX INFO: renamed from: p */
    private String m9510p() {
        int iM9571o = m9571o();
        if (iM9571o == 1) {
            return "TRUE";
        }
        return iM9571o == 2 ? "PARTIAL" : "FALSE";
    }

    /* JADX INFO: renamed from: s */
    public static ClickableSpan[] m9511s(CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            return (ClickableSpan[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), ClickableSpan.class);
        }
        return null;
    }

    /* JADX INFO: renamed from: y */
    static String m9512y(int i8) {
        if (i8 == 0) {
            return "UNDEFINED";
        }
        if (i8 == 1) {
            return "COLLAPSED";
        }
        if (i8 != 2) {
            return i8 != 3 ? "UNKNOWN" : "FULL";
        }
        return "PARTIAL";
    }

    /* JADX INFO: renamed from: A */
    public int m9513A() {
        return this.f8531a.getMaxTextLength();
    }

    /* JADX INFO: renamed from: A0 */
    public void m9514A0(boolean z8) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f8531a.setHeading(z8);
        } else {
            m9509l0(2, z8);
        }
    }

    /* JADX INFO: renamed from: B0 */
    public void m9515B0(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f8531a.setHintText(charSequence);
        } else {
            this.f8531a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.HINT_TEXT_KEY", charSequence);
        }
    }

    /* JADX INFO: renamed from: C */
    public CharSequence m9516C() {
        return this.f8531a.getPackageName();
    }

    /* JADX INFO: renamed from: C0 */
    public void m9517C0(View view) {
        this.f8531a.setLabelFor(view);
    }

    /* JADX INFO: renamed from: D0 */
    public void m9518D0(int i8) {
        this.f8531a.setMaxTextLength(i8);
    }

    /* JADX INFO: renamed from: E */
    public CharSequence m9519E() {
        return Build.VERSION.SDK_INT >= 30 ? b.m9596a(this.f8531a) : this.f8531a.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY");
    }

    /* JADX INFO: renamed from: E0 */
    public void m9520E0(CharSequence charSequence) {
        this.f8531a.setPackageName(charSequence);
    }

    /* JADX INFO: renamed from: F */
    public CharSequence m9521F() {
        return Build.VERSION.SDK_INT >= 36 ? e.m9607d(this.f8531a) : this.f8531a.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.SUPPLEMENTAL_DESCRIPTION_KEY");
    }

    /* JADX INFO: renamed from: F0 */
    public void m9522F0(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f8531a.setPaneTitle(charSequence);
        } else {
            this.f8531a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY", charSequence);
        }
    }

    /* JADX INFO: renamed from: G */
    public CharSequence m9523G() {
        if (!m9497K()) {
            return this.f8531a.getText();
        }
        List listM9504g = m9504g("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
        List listM9504g2 = m9504g("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
        List listM9504g3 = m9504g("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
        List listM9504g4 = m9504g("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
        SpannableString spannableString = new SpannableString(TextUtils.substring(this.f8531a.getText(), 0, this.f8531a.getText().length()));
        for (int i8 = 0; i8 < listM9504g.size(); i8++) {
            spannableString.setSpan(new C2007a(((Integer) listM9504g4.get(i8)).intValue(), this, m9590z().getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY")), ((Integer) listM9504g.get(i8)).intValue(), ((Integer) listM9504g2.get(i8)).intValue(), ((Integer) listM9504g3.get(i8)).intValue());
        }
        return spannableString;
    }

    /* JADX INFO: renamed from: G0 */
    public void m9524G0(View view) {
        this.f8532b = -1;
        this.f8531a.setParent(view);
    }

    /* JADX INFO: renamed from: H */
    public CharSequence m9525H() {
        return Build.VERSION.SDK_INT >= 28 ? this.f8531a.getTooltipText() : this.f8531a.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.TOOLTIP_TEXT_KEY");
    }

    /* JADX INFO: renamed from: H0 */
    public void m9526H0(View view, int i8) {
        this.f8532b = i8;
        this.f8531a.setParent(view, i8);
    }

    /* JADX INFO: renamed from: I */
    public String m9527I() {
        return Build.VERSION.SDK_INT >= 33 ? c.m9598a(this.f8531a) : this.f8531a.getExtras().getString("androidx.view.accessibility.AccessibilityNodeInfoCompat.UNIQUE_ID_KEY");
    }

    /* JADX INFO: renamed from: I0 */
    public void m9528I0(CharSequence charSequence) {
        this.f8531a.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", charSequence);
    }

    /* JADX INFO: renamed from: J */
    public String m9529J() {
        return this.f8531a.getViewIdResourceName();
    }

    /* JADX INFO: renamed from: J0 */
    public void m9530J0(boolean z8) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f8531a.setScreenReaderFocusable(z8);
        } else {
            m9509l0(1, z8);
        }
    }

    /* JADX INFO: renamed from: K0 */
    public void m9531K0(boolean z8) {
        this.f8531a.setScrollable(z8);
    }

    /* JADX INFO: renamed from: L0 */
    public void m9532L0(boolean z8) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f8531a.setShowingHintText(z8);
        } else {
            m9509l0(4, z8);
        }
    }

    /* JADX INFO: renamed from: M */
    public boolean m9533M() {
        return Build.VERSION.SDK_INT >= 34 ? d.m9603d(this.f8531a) : m9508k(64);
    }

    /* JADX INFO: renamed from: M0 */
    public void m9534M0(View view, int i8) {
        this.f8533c = i8;
        this.f8531a.setSource(view, i8);
    }

    /* JADX INFO: renamed from: N */
    public boolean m9535N() {
        return this.f8531a.isCheckable();
    }

    /* JADX INFO: renamed from: N0 */
    public void m9536N0(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 30) {
            b.m9597b(this.f8531a, charSequence);
        } else {
            this.f8531a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", charSequence);
        }
    }

    /* JADX INFO: renamed from: O */
    public boolean m9537O() {
        return this.f8531a.isChecked();
    }

    /* JADX INFO: renamed from: O0 */
    public void m9538O0(CharSequence charSequence) {
        this.f8531a.setText(charSequence);
    }

    /* JADX INFO: renamed from: P */
    public boolean m9539P() {
        return this.f8531a.isClickable();
    }

    /* JADX INFO: renamed from: P0 */
    public void m9540P0(View view) {
        this.f8531a.setTraversalAfter(view);
    }

    /* JADX INFO: renamed from: Q */
    public boolean m9541Q() {
        return this.f8531a.isContextClickable();
    }

    /* JADX INFO: renamed from: Q0 */
    public void m9542Q0(boolean z8) {
        this.f8531a.setVisibleToUser(z8);
    }

    /* JADX INFO: renamed from: R */
    public boolean m9543R() {
        return this.f8531a.isEnabled();
    }

    /* JADX INFO: renamed from: R0 */
    public AccessibilityNodeInfo m9544R0() {
        return this.f8531a;
    }

    /* JADX INFO: renamed from: S */
    public boolean m9545S() {
        return Build.VERSION.SDK_INT >= 36 ? e.m9608e(this.f8531a) : this.f8531a.getExtras().getBoolean("androidx.view.accessibility.AccessibilityNodeInfoCompat.IS_REQUIRED_KEY");
    }

    /* JADX INFO: renamed from: T */
    public boolean m9546T() {
        return this.f8531a.isFocusable();
    }

    /* JADX INFO: renamed from: U */
    public boolean m9547U() {
        return this.f8531a.isFocused();
    }

    /* JADX INFO: renamed from: V */
    public boolean m9548V() {
        return m9508k(67108864);
    }

    /* JADX INFO: renamed from: W */
    public boolean m9549W() {
        if (Build.VERSION.SDK_INT >= 24) {
            return this.f8531a.isImportantForAccessibility();
        }
        return true;
    }

    /* JADX INFO: renamed from: X */
    public boolean m9550X() {
        return this.f8531a.isLongClickable();
    }

    /* JADX INFO: renamed from: Y */
    public boolean m9551Y() {
        return this.f8531a.isPassword();
    }

    /* JADX INFO: renamed from: Z */
    public boolean m9552Z() {
        return this.f8531a.isScrollable();
    }

    /* JADX INFO: renamed from: a */
    public void m9553a(int i8) {
        this.f8531a.addAction(i8);
    }

    /* JADX INFO: renamed from: a0 */
    public boolean m9554a0() {
        return this.f8531a.isSelected();
    }

    /* JADX INFO: renamed from: b */
    public void m9555b(a aVar) {
        this.f8531a.addAction((AccessibilityNodeInfo.AccessibilityAction) aVar.f8579a);
    }

    /* JADX INFO: renamed from: b0 */
    public boolean m9556b0() {
        return Build.VERSION.SDK_INT >= 26 ? this.f8531a.isShowingHintText() : m9508k(4);
    }

    /* JADX INFO: renamed from: c */
    public void m9557c(View view, int i8) {
        this.f8531a.addChild(view, i8);
    }

    /* JADX INFO: renamed from: c0 */
    public boolean m9558c0() {
        return Build.VERSION.SDK_INT >= 33 ? c.m9599b(this.f8531a) : m9508k(8388608);
    }

    /* JADX INFO: renamed from: d0 */
    public boolean m9559d0() {
        return this.f8531a.isVisibleToUser();
    }

    /* JADX INFO: renamed from: e */
    public void m9560e(CharSequence charSequence, View view) {
        if (Build.VERSION.SDK_INT < 26) {
            m9502f();
            m9507j0(view);
            ClickableSpan[] clickableSpanArrM9511s = m9511s(charSequence);
            if (clickableSpanArrM9511s == null || clickableSpanArrM9511s.length <= 0) {
                return;
            }
            m9590z().putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY", AbstractC0108b.f305a);
            SparseArray sparseArrayM9495B = m9495B(view);
            for (int i8 = 0; i8 < clickableSpanArrM9511s.length; i8++) {
                int iM9498L = m9498L(clickableSpanArrM9511s[i8], sparseArrayM9495B);
                sparseArrayM9495B.put(iM9498L, new WeakReference(clickableSpanArrM9511s[i8]));
                m9500d(clickableSpanArrM9511s[i8], (Spanned) charSequence, iM9498L);
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C2031y)) {
            return false;
        }
        C2031y c2031y = (C2031y) obj;
        AccessibilityNodeInfo accessibilityNodeInfo = this.f8531a;
        if (accessibilityNodeInfo == null) {
            if (c2031y.f8531a != null) {
                return false;
            }
        } else if (!accessibilityNodeInfo.equals(c2031y.f8531a)) {
            return false;
        }
        return this.f8533c == c2031y.f8533c && this.f8532b == c2031y.f8532b;
    }

    /* JADX INFO: renamed from: h */
    public List m9561h() {
        List<AccessibilityNodeInfo.AccessibilityAction> actionList = this.f8531a.getActionList();
        ArrayList arrayList = new ArrayList();
        int size = actionList.size();
        for (int i8 = 0; i8 < size; i8++) {
            arrayList.add(new a(actionList.get(i8)));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: h0 */
    public boolean m9562h0(int i8, Bundle bundle) {
        return this.f8531a.performAction(i8, bundle);
    }

    public int hashCode() {
        AccessibilityNodeInfo accessibilityNodeInfo = this.f8531a;
        if (accessibilityNodeInfo == null) {
            return 0;
        }
        return accessibilityNodeInfo.hashCode();
    }

    /* JADX INFO: renamed from: j */
    public int m9564j() {
        return this.f8531a.getActions();
    }

    /* JADX INFO: renamed from: k0 */
    public void m9565k0(boolean z8) {
        this.f8531a.setAccessibilityFocused(z8);
    }

    /* JADX INFO: renamed from: l */
    public void m9566l(Rect rect) {
        this.f8531a.getBoundsInParent(rect);
    }

    /* JADX INFO: renamed from: m */
    public void m9567m(Rect rect) {
        this.f8531a.getBoundsInScreen(rect);
    }

    /* JADX INFO: renamed from: m0 */
    public void m9568m0(Rect rect) {
        this.f8531a.setBoundsInParent(rect);
    }

    /* JADX INFO: renamed from: n */
    public void m9569n(Rect rect) {
        if (Build.VERSION.SDK_INT >= 34) {
            d.m9601b(this.f8531a, rect);
            return;
        }
        Rect rect2 = (Rect) this.f8531a.getExtras().getParcelable("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOUNDS_IN_WINDOW_KEY");
        if (rect2 != null) {
            rect.set(rect2.left, rect2.top, rect2.right, rect2.bottom);
        }
    }

    /* JADX INFO: renamed from: n0 */
    public void m9570n0(Rect rect) {
        this.f8531a.setBoundsInScreen(rect);
    }

    /* JADX INFO: renamed from: o */
    public int m9571o() {
        return Build.VERSION.SDK_INT >= 36 ? e.m9605b(this.f8531a) : this.f8531a.getExtras().getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.CHECKED_KEY", this.f8531a.isChecked() ? 1 : 0);
    }

    /* JADX INFO: renamed from: o0 */
    public void m9572o0(boolean z8) {
        this.f8531a.setCheckable(z8);
    }

    /* JADX INFO: renamed from: p0 */
    public void m9573p0(boolean z8) {
        this.f8531a.setChecked(z8);
    }

    /* JADX INFO: renamed from: q */
    public int m9574q() {
        return this.f8531a.getChildCount();
    }

    /* JADX INFO: renamed from: q0 */
    public void m9575q0(CharSequence charSequence) {
        this.f8531a.setClassName(charSequence);
    }

    /* JADX INFO: renamed from: r */
    public CharSequence m9576r() {
        return this.f8531a.getClassName();
    }

    /* JADX INFO: renamed from: r0 */
    public void m9577r0(boolean z8) {
        this.f8531a.setClickable(z8);
    }

    /* JADX INFO: renamed from: s0 */
    public void m9578s0(Object obj) {
        this.f8531a.setCollectionInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionInfo) ((g) obj).f8583a);
    }

    /* JADX INFO: renamed from: t */
    public h m9579t() {
        AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = this.f8531a.getCollectionItemInfo();
        if (collectionItemInfo != null) {
            return new h(collectionItemInfo);
        }
        return null;
    }

    /* JADX INFO: renamed from: t0 */
    public void m9580t0(Object obj) {
        this.f8531a.setCollectionItemInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionItemInfo) ((h) obj).f8584a);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        Rect rect = new Rect();
        m9566l(rect);
        sb.append("; boundsInParent: " + rect);
        m9567m(rect);
        sb.append("; boundsInScreen: " + rect);
        m9569n(rect);
        sb.append("; boundsInWindow: " + rect);
        sb.append("; packageName: ");
        sb.append(m9516C());
        sb.append("; className: ");
        sb.append(m9576r());
        sb.append("; text: ");
        sb.append(m9523G());
        sb.append("; error: ");
        sb.append(m9585w());
        sb.append("; maxTextLength: ");
        sb.append(m9513A());
        sb.append("; stateDescription: ");
        sb.append(m9519E());
        sb.append("; contentDescription: ");
        sb.append(m9583v());
        sb.append("; supplementalDescription: ");
        sb.append(m9521F());
        sb.append("; tooltipText: ");
        sb.append(m9525H());
        sb.append("; viewIdResName: ");
        sb.append(m9529J());
        sb.append("; uniqueId: ");
        sb.append(m9527I());
        sb.append("; checkable: ");
        sb.append(m9535N());
        sb.append("; checked: ");
        sb.append(m9510p());
        sb.append("; fieldRequired: ");
        sb.append(m9545S());
        sb.append("; focusable: ");
        sb.append(m9546T());
        sb.append("; focused: ");
        sb.append(m9547U());
        sb.append("; selected: ");
        sb.append(m9554a0());
        sb.append("; clickable: ");
        sb.append(m9539P());
        sb.append("; longClickable: ");
        sb.append(m9550X());
        sb.append("; contextClickable: ");
        sb.append(m9541Q());
        sb.append("; expandedState: ");
        sb.append(m9512y(m9587x()));
        sb.append("; enabled: ");
        sb.append(m9543R());
        sb.append("; password: ");
        sb.append(m9551Y());
        sb.append("; scrollable: " + m9552Z());
        sb.append("; containerTitle: ");
        sb.append(m9581u());
        sb.append("; granularScrollingSupported: ");
        sb.append(m9548V());
        sb.append("; importantForAccessibility: ");
        sb.append(m9549W());
        sb.append("; visible: ");
        sb.append(m9559d0());
        sb.append("; isTextSelectable: ");
        sb.append(m9558c0());
        sb.append("; accessibilityDataSensitive: ");
        sb.append(m9533M());
        sb.append("; [");
        List listM9561h = m9561h();
        for (int i8 = 0; i8 < listM9561h.size(); i8++) {
            a aVar = (a) listM9561h.get(i8);
            String strM9506i = m9506i(aVar.m9593b());
            if (strM9506i.equals("ACTION_UNKNOWN") && aVar.m9594c() != null) {
                strM9506i = aVar.m9594c().toString();
            }
            sb.append(strM9506i);
            if (i8 != listM9561h.size() - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    /* JADX INFO: renamed from: u */
    public CharSequence m9581u() {
        return Build.VERSION.SDK_INT >= 34 ? d.m9602c(this.f8531a) : this.f8531a.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.CONTAINER_TITLE_KEY");
    }

    /* JADX INFO: renamed from: u0 */
    public void m9582u0(CharSequence charSequence) {
        this.f8531a.setContentDescription(charSequence);
    }

    /* JADX INFO: renamed from: v */
    public CharSequence m9583v() {
        return this.f8531a.getContentDescription();
    }

    /* JADX INFO: renamed from: v0 */
    public void m9584v0(boolean z8) {
        this.f8531a.setEnabled(z8);
    }

    /* JADX INFO: renamed from: w */
    public CharSequence m9585w() {
        return this.f8531a.getError();
    }

    /* JADX INFO: renamed from: w0 */
    public void m9586w0(CharSequence charSequence) {
        this.f8531a.setError(charSequence);
    }

    /* JADX INFO: renamed from: x */
    public int m9587x() {
        return Build.VERSION.SDK_INT >= 36 ? e.m9606c(this.f8531a) : this.f8531a.getExtras().getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.EXPANDED_STATE_KEY", 0);
    }

    /* JADX INFO: renamed from: x0 */
    public void m9588x0(boolean z8) {
        this.f8531a.setFocusable(z8);
    }

    /* JADX INFO: renamed from: y0 */
    public void m9589y0(boolean z8) {
        this.f8531a.setFocused(z8);
    }

    /* JADX INFO: renamed from: z */
    public Bundle m9590z() {
        return this.f8531a.getExtras();
    }

    /* JADX INFO: renamed from: z0 */
    public void m9591z0(boolean z8) {
        m9509l0(67108864, z8);
    }

    /* JADX INFO: renamed from: i0 */
    public void m9563i0() {
    }
}
