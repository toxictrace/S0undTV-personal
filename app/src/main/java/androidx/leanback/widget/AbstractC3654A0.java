package androidx.leanback.widget;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import p354m0.AbstractC6596g;
import p354m0.AbstractC6598i;

/* JADX INFO: renamed from: androidx.leanback.widget.A0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3654A0 {

    /* JADX INFO: renamed from: androidx.leanback.widget.A0$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class a {

        /* JADX INFO: renamed from: a */
        View f16385a;

        /* JADX INFO: renamed from: b */
        View f16386b;

        a() {
        }
    }

    /* JADX INFO: renamed from: a */
    static Object m17950a(ViewGroup viewGroup) {
        viewGroup.setLayoutMode(1);
        LayoutInflater.from(viewGroup.getContext()).inflate(AbstractC6598i.f29176L, viewGroup, true);
        a aVar = new a();
        aVar.f16385a = viewGroup.findViewById(AbstractC6596g.f29128l0);
        aVar.f16386b = viewGroup.findViewById(AbstractC6596g.f29124j0);
        return aVar;
    }

    /* JADX INFO: renamed from: b */
    static void m17951b(ViewGroup viewGroup) {
        viewGroup.setLayoutMode(1);
    }

    /* JADX INFO: renamed from: c */
    static void m17952c(Object obj, float f9) {
        a aVar = (a) obj;
        aVar.f16385a.setAlpha(1.0f - f9);
        aVar.f16386b.setAlpha(f9);
    }

    /* JADX INFO: renamed from: d */
    static boolean m17953d() {
        return true;
    }
}
