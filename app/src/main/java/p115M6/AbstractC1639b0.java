package p115M6;

import android.content.Context;
import android.util.DisplayMetrics;
import com.s0und.s0undtv.database.AppDatabase;
import java.util.ArrayList;
import java.util.List;
import p034D6.C0358h;
import p469y6.C7933j;

/* JADX INFO: renamed from: M6.b0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1639b0 {
    /* JADX INFO: renamed from: a */
    public static void m7720a(Context context, ArrayList arrayList) {
        List<C7933j> all = AppDatabase.m28918c0(context).mo28920b0().getAll();
        if (all == null) {
            return;
        }
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            C0358h c0358h = (C0358h) obj;
            for (C7933j c7933j : all) {
                if (c0358h.m1521e() == c7933j.m37229a()) {
                    c0358h.m1489J0(c7933j.m37234f());
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m7721b(float f9, Context context) {
        return Math.round(f9 * context.getResources().getDisplayMetrics().density);
    }

    /* JADX INFO: renamed from: c */
    public static int m7722c(float f9, DisplayMetrics displayMetrics) {
        return Math.round(f9 * displayMetrics.density);
    }

    /* JADX INFO: renamed from: d */
    public static int m7723d(int i8, Context context) {
        return Math.round(i8 * context.getResources().getDisplayMetrics().density);
    }

    /* JADX INFO: renamed from: e */
    public static int m7724e(int i8, DisplayMetrics displayMetrics) {
        return Math.round(i8 * displayMetrics.density);
    }
}
