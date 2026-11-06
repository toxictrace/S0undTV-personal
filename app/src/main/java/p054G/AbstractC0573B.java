package p054G;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import java.io.File;
import java.io.InputStream;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import p045F.AbstractC0443h;
import p108M.AbstractC1592j;

/* JADX INFO: renamed from: G.B */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC0573B {

    /* JADX INFO: renamed from: a */
    private ConcurrentHashMap f2411a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: G.B$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements b {
        a() {
        }

        @Override // p054G.AbstractC0573B.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public int mo2687a(AbstractC1592j.b bVar) {
            return bVar.m7462f();
        }

        @Override // p054G.AbstractC0573B.b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean mo2688b(AbstractC1592j.b bVar) {
            return bVar.m7463g();
        }
    }

    /* JADX INFO: renamed from: G.B$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private interface b {
        /* JADX INFO: renamed from: a */
        int mo2687a(Object obj);

        /* JADX INFO: renamed from: b */
        boolean mo2688b(Object obj);
    }

    AbstractC0573B() {
    }

    /* JADX INFO: renamed from: f */
    private static Object m2679f(Object[] objArr, int i8, b bVar) {
        return m2680g(objArr, (i8 & 1) == 0 ? 400 : 700, (i8 & 2) != 0, bVar);
    }

    /* JADX INFO: renamed from: g */
    private static Object m2680g(Object[] objArr, int i8, boolean z8, b bVar) {
        Object obj = null;
        int i9 = Integer.MAX_VALUE;
        for (Object obj2 : objArr) {
            int iAbs = (Math.abs(bVar.mo2687a(obj2) - i8) * 2) + (bVar.mo2688b(obj2) == z8 ? 0 : 1);
            if (obj == null || i9 > iAbs) {
                obj = obj2;
                i9 = iAbs;
            }
        }
        return obj;
    }

    /* JADX INFO: renamed from: a */
    public abstract Typeface mo2681a(Context context, AbstractC0443h.b bVar, Resources resources, int i8);

    /* JADX INFO: renamed from: b */
    public abstract Typeface mo2682b(Context context, CancellationSignal cancellationSignal, AbstractC1592j.b[] bVarArr, int i8);

    /* JADX INFO: renamed from: c */
    public Typeface mo2683c(Context context, CancellationSignal cancellationSignal, List list, int i8) {
        throw new IllegalStateException("createFromFontInfoWithFallback must only be called on API 29+");
    }

    /* JADX INFO: renamed from: d */
    protected Typeface m2684d(Context context, InputStream inputStream) {
        File fileM2695e = AbstractC0574C.m2695e(context);
        if (fileM2695e == null) {
            return null;
        }
        try {
            if (AbstractC0574C.m2694d(fileM2695e, inputStream)) {
                return Typeface.createFromFile(fileM2695e.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileM2695e.delete();
        }
    }

    /* JADX INFO: renamed from: e */
    public Typeface mo2685e(Context context, Resources resources, int i8, String str, int i9) {
        File fileM2695e = AbstractC0574C.m2695e(context);
        if (fileM2695e == null) {
            return null;
        }
        try {
            if (AbstractC0574C.m2693c(fileM2695e, resources, i8)) {
                return Typeface.createFromFile(fileM2695e.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileM2695e.delete();
        }
    }

    /* JADX INFO: renamed from: h */
    protected AbstractC1592j.b m2686h(AbstractC1592j.b[] bVarArr, int i8) {
        return (AbstractC1592j.b) m2679f(bVarArr, i8, new a());
    }
}
