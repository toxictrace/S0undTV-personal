package androidx.core.widget;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.icu.text.DecimalFormatSymbols;
import android.os.Build;
import android.text.Editable;
import android.text.PrecomputedText;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.PasswordTransformationMethod;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import p117N.AbstractC1684m;
import p126O.AbstractC1770h;

/* JADX INFO: renamed from: androidx.core.widget.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3486g {

    /* JADX INFO: renamed from: androidx.core.widget.g$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class a {
        /* JADX INFO: renamed from: a */
        static DecimalFormatSymbols m15995a(Locale locale) {
            return DecimalFormatSymbols.getInstance(locale);
        }
    }

    /* JADX INFO: renamed from: androidx.core.widget.g$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class b {
        /* JADX INFO: renamed from: a */
        static String[] m15996a(DecimalFormatSymbols decimalFormatSymbols) {
            return decimalFormatSymbols.getDigitStrings();
        }

        /* JADX INFO: renamed from: b */
        static PrecomputedText.Params m15997b(TextView textView) {
            return textView.getTextMetricsParams();
        }

        /* JADX INFO: renamed from: c */
        static void m15998c(TextView textView, int i8) {
            textView.setFirstBaselineToTopHeight(i8);
        }
    }

    /* JADX INFO: renamed from: androidx.core.widget.g$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class c {
        /* JADX INFO: renamed from: a */
        public static void m15999a(TextView textView, int i8, float f9) {
            textView.setLineHeight(i8, f9);
        }
    }

    /* JADX INFO: renamed from: androidx.core.widget.g$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class d implements ActionMode.Callback {

        /* JADX INFO: renamed from: a */
        private final ActionMode.Callback f15108a;

        /* JADX INFO: renamed from: b */
        private final TextView f15109b;

        /* JADX INFO: renamed from: c */
        private Class f15110c;

        /* JADX INFO: renamed from: d */
        private Method f15111d;

        /* JADX INFO: renamed from: e */
        private boolean f15112e;

        /* JADX INFO: renamed from: f */
        private boolean f15113f = false;

        d(ActionMode.Callback callback, TextView textView) {
            this.f15108a = callback;
            this.f15109b = textView;
        }

        /* JADX INFO: renamed from: a */
        private Intent m16000a() {
            return new Intent().setAction("android.intent.action.PROCESS_TEXT").setType("text/plain");
        }

        /* JADX INFO: renamed from: b */
        private Intent m16001b(ResolveInfo resolveInfo, TextView textView) {
            Intent intentPutExtra = m16000a().putExtra("android.intent.extra.PROCESS_TEXT_READONLY", !m16003e(textView));
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            return intentPutExtra.setClassName(activityInfo.packageName, activityInfo.name);
        }

        /* JADX INFO: renamed from: c */
        private List m16002c(Context context, PackageManager packageManager) {
            ArrayList arrayList = new ArrayList();
            if (context instanceof Activity) {
                for (ResolveInfo resolveInfo : packageManager.queryIntentActivities(m16000a(), 0)) {
                    if (m16004f(resolveInfo, context)) {
                        arrayList.add(resolveInfo);
                    }
                }
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: e */
        private boolean m16003e(TextView textView) {
            return (textView instanceof Editable) && textView.onCheckIsTextEditor() && textView.isEnabled();
        }

        /* JADX INFO: renamed from: f */
        private boolean m16004f(ResolveInfo resolveInfo, Context context) {
            if (context.getPackageName().equals(resolveInfo.activityInfo.packageName)) {
                return true;
            }
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            if (!activityInfo.exported) {
                return false;
            }
            String str = activityInfo.permission;
            return str == null || context.checkSelfPermission(str) == 0;
        }

        /* JADX INFO: renamed from: g */
        private void m16005g(Menu menu) {
            Context context = this.f15109b.getContext();
            PackageManager packageManager = context.getPackageManager();
            boolean z8 = this.f15113f;
            Class<?> cls = Integer.TYPE;
            if (!z8) {
                this.f15113f = true;
                try {
                    Class<?> cls2 = Class.forName("com.android.internal.view.menu.MenuBuilder");
                    this.f15110c = cls2;
                    this.f15111d = cls2.getDeclaredMethod("removeItemAt", cls);
                    this.f15112e = true;
                } catch (ClassNotFoundException | NoSuchMethodException unused) {
                    this.f15110c = null;
                    this.f15111d = null;
                    this.f15112e = false;
                }
            }
            try {
                Method declaredMethod = (this.f15112e && this.f15110c.isInstance(menu)) ? this.f15111d : menu.getClass().getDeclaredMethod("removeItemAt", cls);
                for (int size = menu.size() - 1; size >= 0; size--) {
                    MenuItem item = menu.getItem(size);
                    if (item.getIntent() != null && "android.intent.action.PROCESS_TEXT".equals(item.getIntent().getAction())) {
                        declaredMethod.invoke(menu, Integer.valueOf(size));
                    }
                }
                List listM16002c = m16002c(context, packageManager);
                for (int i8 = 0; i8 < listM16002c.size(); i8++) {
                    ResolveInfo resolveInfo = (ResolveInfo) listM16002c.get(i8);
                    menu.add(0, 0, i8 + 100, resolveInfo.loadLabel(packageManager)).setIntent(m16001b(resolveInfo, this.f15109b)).setShowAsAction(1);
                }
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused2) {
            }
        }

        /* JADX INFO: renamed from: d */
        ActionMode.Callback m16006d() {
            return this.f15108a;
        }

        @Override // android.view.ActionMode.Callback
        public boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
            return this.f15108a.onActionItemClicked(actionMode, menuItem);
        }

        @Override // android.view.ActionMode.Callback
        public boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
            return this.f15108a.onCreateActionMode(actionMode, menu);
        }

        @Override // android.view.ActionMode.Callback
        public void onDestroyActionMode(ActionMode actionMode) {
            this.f15108a.onDestroyActionMode(actionMode);
        }

        @Override // android.view.ActionMode.Callback
        public boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
            m16005g(menu);
            return this.f15108a.onPrepareActionMode(actionMode, menu);
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m15979a(TextView textView) {
        return textView.getPaddingTop() - textView.getPaint().getFontMetricsInt().top;
    }

    /* JADX INFO: renamed from: b */
    public static int m15980b(TextView textView) {
        return textView.getPaddingBottom() + textView.getPaint().getFontMetricsInt().bottom;
    }

    /* JADX INFO: renamed from: c */
    private static int m15981c(TextDirectionHeuristic textDirectionHeuristic) {
        TextDirectionHeuristic textDirectionHeuristic2;
        TextDirectionHeuristic textDirectionHeuristic3 = TextDirectionHeuristics.FIRSTSTRONG_RTL;
        if (textDirectionHeuristic == textDirectionHeuristic3 || textDirectionHeuristic == (textDirectionHeuristic2 = TextDirectionHeuristics.FIRSTSTRONG_LTR)) {
            return 1;
        }
        if (textDirectionHeuristic == TextDirectionHeuristics.ANYRTL_LTR) {
            return 2;
        }
        if (textDirectionHeuristic == TextDirectionHeuristics.LTR) {
            return 3;
        }
        if (textDirectionHeuristic == TextDirectionHeuristics.RTL) {
            return 4;
        }
        if (textDirectionHeuristic == TextDirectionHeuristics.LOCALE) {
            return 5;
        }
        if (textDirectionHeuristic == textDirectionHeuristic2) {
            return 6;
        }
        return textDirectionHeuristic == textDirectionHeuristic3 ? 7 : 1;
    }

    /* JADX INFO: renamed from: d */
    private static TextDirectionHeuristic m15982d(TextView textView) {
        if (textView.getTransformationMethod() instanceof PasswordTransformationMethod) {
            return TextDirectionHeuristics.LTR;
        }
        if (Build.VERSION.SDK_INT >= 28 && (textView.getInputType() & 15) == 3) {
            byte directionality = Character.getDirectionality(b.m15996a(a.m15995a(textView.getTextLocale()))[0].codePointAt(0));
            return (directionality == 1 || directionality == 2) ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
        }
        boolean z8 = textView.getLayoutDirection() == 1;
        switch (textView.getTextDirection()) {
            case 2:
                return TextDirectionHeuristics.ANYRTL_LTR;
            case 3:
                return TextDirectionHeuristics.LTR;
            case 4:
                return TextDirectionHeuristics.RTL;
            case 5:
                return TextDirectionHeuristics.LOCALE;
            case 6:
                return TextDirectionHeuristics.FIRSTSTRONG_LTR;
            case 7:
                return TextDirectionHeuristics.FIRSTSTRONG_RTL;
            default:
                return z8 ? TextDirectionHeuristics.FIRSTSTRONG_RTL : TextDirectionHeuristics.FIRSTSTRONG_LTR;
        }
    }

    /* JADX INFO: renamed from: e */
    public static AbstractC1684m.a m15983e(TextView textView) {
        if (Build.VERSION.SDK_INT >= 28) {
            return new AbstractC1684m.a(b.m15997b(textView));
        }
        AbstractC1684m.a.C8045a c8045a = new AbstractC1684m.a.C8045a(new TextPaint(textView.getPaint()));
        c8045a.m7984b(textView.getBreakStrategy());
        c8045a.m7985c(textView.getHyphenationFrequency());
        c8045a.m7986d(m15982d(textView));
        return c8045a.m7983a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f */
    public static void m15984f(TextView textView, ColorStateList colorStateList) {
        AbstractC1770h.m8443g(textView);
        if (Build.VERSION.SDK_INT >= 24) {
            textView.setCompoundDrawableTintList(colorStateList);
        } else if (textView instanceof InterfaceC3488i) {
            ((InterfaceC3488i) textView).setSupportCompoundDrawablesTintList(colorStateList);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: g */
    public static void m15985g(TextView textView, PorterDuff.Mode mode) {
        AbstractC1770h.m8443g(textView);
        if (Build.VERSION.SDK_INT >= 24) {
            textView.setCompoundDrawableTintMode(mode);
        } else if (textView instanceof InterfaceC3488i) {
            ((InterfaceC3488i) textView).setSupportCompoundDrawablesTintMode(mode);
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m15986h(TextView textView, int i8) {
        AbstractC1770h.m8440d(i8);
        if (Build.VERSION.SDK_INT >= 28) {
            b.m15998c(textView, i8);
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i9 = textView.getIncludeFontPadding() ? fontMetricsInt.top : fontMetricsInt.ascent;
        if (i8 > Math.abs(i9)) {
            textView.setPadding(textView.getPaddingLeft(), i8 + i9, textView.getPaddingRight(), textView.getPaddingBottom());
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m15987i(TextView textView, int i8) {
        AbstractC1770h.m8440d(i8);
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i9 = textView.getIncludeFontPadding() ? fontMetricsInt.bottom : fontMetricsInt.descent;
        if (i8 > Math.abs(i9)) {
            textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), i8 - i9);
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m15988j(TextView textView, int i8) {
        AbstractC1770h.m8440d(i8);
        int fontMetricsInt = textView.getPaint().getFontMetricsInt(null);
        if (i8 != fontMetricsInt) {
            textView.setLineSpacing(i8 - fontMetricsInt, 1.0f);
        }
    }

    /* JADX INFO: renamed from: k */
    public static void m15989k(TextView textView, int i8, float f9) {
        if (Build.VERSION.SDK_INT >= 34) {
            c.m15999a(textView, i8, f9);
        } else {
            m15988j(textView, Math.round(TypedValue.applyDimension(i8, f9, textView.getResources().getDisplayMetrics())));
        }
    }

    /* JADX INFO: renamed from: l */
    public static void m15990l(TextView textView, AbstractC1684m abstractC1684m) {
        if (Build.VERSION.SDK_INT >= 29) {
            throw null;
        }
        m15983e(textView);
        throw null;
    }

    /* JADX INFO: renamed from: m */
    public static void m15991m(TextView textView, int i8) {
        textView.setTextAppearance(i8);
    }

    /* JADX INFO: renamed from: n */
    public static void m15992n(TextView textView, AbstractC1684m.a aVar) {
        textView.setTextDirection(m15981c(aVar.m7981d()));
        textView.getPaint().set(aVar.m7982e());
        textView.setBreakStrategy(aVar.m7979b());
        textView.setHyphenationFrequency(aVar.m7980c());
    }

    /* JADX INFO: renamed from: o */
    public static ActionMode.Callback m15993o(ActionMode.Callback callback) {
        return (!(callback instanceof d) || Build.VERSION.SDK_INT < 26) ? callback : ((d) callback).m16006d();
    }

    /* JADX INFO: renamed from: p */
    public static ActionMode.Callback m15994p(TextView textView, ActionMode.Callback callback) {
        int i8 = Build.VERSION.SDK_INT;
        return (i8 < 26 || i8 > 27 || (callback instanceof d) || callback == null) ? callback : new d(callback, textView);
    }
}
