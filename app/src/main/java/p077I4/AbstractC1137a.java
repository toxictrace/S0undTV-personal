package p077I4;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import p297g.AbstractC6152a;
import p353m.C6588b;
import p395q4.AbstractC6951a;

/* JADX INFO: renamed from: I4.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1137a {

    /* JADX INFO: renamed from: a */
    private static final int[] f4521a = {R.attr.theme, AbstractC6152a.f27394u};

    /* JADX INFO: renamed from: b */
    private static final int[] f4522b = {AbstractC6951a.f30089t};

    /* JADX INFO: renamed from: a */
    private static int m5080a(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f4521a);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId != 0 ? resourceId : resourceId2;
    }

    /* JADX INFO: renamed from: b */
    private static int[] m5081b(Context context, AttributeSet attributeSet, int[] iArr, int i8, int i9) {
        int[] iArr2 = new int[iArr.length];
        if (iArr.length > 0) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i8, i9);
            for (int i10 = 0; i10 < iArr.length; i10++) {
                iArr2[i10] = typedArrayObtainStyledAttributes.getResourceId(i10, 0);
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        return iArr2;
    }

    /* JADX INFO: renamed from: c */
    private static int m5082c(Context context, AttributeSet attributeSet, int i8, int i9) {
        return m5081b(context, attributeSet, f4522b, i8, i9)[0];
    }

    /* JADX INFO: renamed from: d */
    public static Context m5083d(Context context, AttributeSet attributeSet, int i8, int i9) {
        return m5084e(context, attributeSet, i8, i9, new int[0]);
    }

    /* JADX INFO: renamed from: e */
    public static Context m5084e(Context context, AttributeSet attributeSet, int i8, int i9, int[] iArr) {
        int iM5082c = m5082c(context, attributeSet, i8, i9);
        boolean z8 = (context instanceof C6588b) && ((C6588b) context).m32106c() == iM5082c;
        if (iM5082c == 0 || z8) {
            return context;
        }
        C6588b c6588b = new C6588b(context, iM5082c);
        for (int i10 : m5081b(context, attributeSet, iArr, i8, i9)) {
            if (i10 != 0) {
                c6588b.getTheme().applyStyle(i10, true);
            }
        }
        int iM5080a = m5080a(context, attributeSet);
        if (iM5080a != 0) {
            c6588b.getTheme().applyStyle(iM5080a, true);
        }
        return c6588b;
    }
}
