package androidx.leanback.widget;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.leanback.widget.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3720a {

    /* JADX INFO: renamed from: a */
    private long f16832a;

    /* JADX INFO: renamed from: b */
    private Drawable f16833b;

    /* JADX INFO: renamed from: c */
    private CharSequence f16834c;

    /* JADX INFO: renamed from: d */
    private CharSequence f16835d;

    /* JADX INFO: renamed from: e */
    private ArrayList f16836e;

    public C3720a(long j8) {
        this(j8, "");
    }

    /* JADX INFO: renamed from: a */
    public final Drawable m18526a() {
        return this.f16833b;
    }

    /* JADX INFO: renamed from: b */
    public final long m18527b() {
        return this.f16832a;
    }

    /* JADX INFO: renamed from: c */
    public final CharSequence m18528c() {
        return this.f16834c;
    }

    /* JADX INFO: renamed from: d */
    public final CharSequence m18529d() {
        return this.f16835d;
    }

    /* JADX INFO: renamed from: e */
    public final void m18530e(Drawable drawable) {
        this.f16833b = drawable;
    }

    /* JADX INFO: renamed from: f */
    public final void m18531f(long j8) {
        this.f16832a = j8;
    }

    /* JADX INFO: renamed from: g */
    public final void m18532g(CharSequence charSequence) {
        this.f16834c = charSequence;
    }

    /* JADX INFO: renamed from: h */
    public final void m18533h(CharSequence charSequence) {
        this.f16835d = charSequence;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(this.f16834c)) {
            sb.append(this.f16834c);
        }
        if (!TextUtils.isEmpty(this.f16835d)) {
            if (!TextUtils.isEmpty(this.f16834c)) {
                sb.append(" ");
            }
            sb.append(this.f16835d);
        }
        if (this.f16833b != null && sb.length() == 0) {
            sb.append("(action icon)");
        }
        return sb.toString();
    }

    public C3720a(long j8, CharSequence charSequence) {
        this(j8, charSequence, null);
    }

    public C3720a(long j8, CharSequence charSequence, CharSequence charSequence2) {
        this(j8, charSequence, charSequence2, null);
    }

    public C3720a(long j8, CharSequence charSequence, CharSequence charSequence2, Drawable drawable) {
        this.f16832a = -1L;
        this.f16836e = new ArrayList();
        m18531f(j8);
        m18532g(charSequence);
        m18533h(charSequence2);
        m18530e(drawable);
    }
}
