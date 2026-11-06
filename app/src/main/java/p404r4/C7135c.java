package p404r4;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import p408s.C7176p;

/* JADX INFO: renamed from: r4.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7135c {

    /* JADX INFO: renamed from: a */
    private final C7176p f31096a = new C7176p();

    /* JADX INFO: renamed from: b */
    private final C7176p f31097b = new C7176p();

    /* JADX INFO: renamed from: a */
    private static void m33633a(C7135c c7135c, Animator animator) {
        if (animator instanceof ObjectAnimator) {
            ObjectAnimator objectAnimator = (ObjectAnimator) animator;
            c7135c.m33637e(objectAnimator.getPropertyName(), objectAnimator.getValues());
            c7135c.m33638f(objectAnimator.getPropertyName(), C7136d.m33639a(objectAnimator));
        } else {
            throw new IllegalArgumentException("Animator must be an ObjectAnimator: " + animator);
        }
    }

    /* JADX INFO: renamed from: b */
    public static C7135c m33634b(Context context, TypedArray typedArray, int i8) {
        int resourceId;
        if (!typedArray.hasValue(i8) || (resourceId = typedArray.getResourceId(i8, 0)) == 0) {
            return null;
        }
        return m33635c(context, resourceId);
    }

    /* JADX INFO: renamed from: c */
    public static C7135c m33635c(Context context, int i8) {
        try {
            Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(context, i8);
            if (animatorLoadAnimator instanceof AnimatorSet) {
                return m33636d(((AnimatorSet) animatorLoadAnimator).getChildAnimations());
            }
            if (animatorLoadAnimator == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(animatorLoadAnimator);
            return m33636d(arrayList);
        } catch (Exception e9) {
            Log.w("MotionSpec", "Can't load animation resource ID #0x" + Integer.toHexString(i8), e9);
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    private static C7135c m33636d(List list) {
        C7135c c7135c = new C7135c();
        int size = list.size();
        for (int i8 = 0; i8 < size; i8++) {
            m33633a(c7135c, (Animator) list.get(i8));
        }
        return c7135c;
    }

    /* JADX INFO: renamed from: e */
    public void m33637e(String str, PropertyValuesHolder[] propertyValuesHolderArr) {
        this.f31097b.put(str, propertyValuesHolderArr);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C7135c) {
            return this.f31096a.equals(((C7135c) obj).f31096a);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public void m33638f(String str, C7136d c7136d) {
        this.f31096a.put(str, c7136d);
    }

    public int hashCode() {
        return this.f31096a.hashCode();
    }

    public String toString() {
        return '\n' + getClass().getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " timings: " + this.f31096a + "}\n";
    }
}
