package androidx.leanback.widget;

import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.util.Property;
import android.view.animation.LinearInterpolator;

/* JADX INFO: renamed from: androidx.leanback.widget.b0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3723b0 {

    /* JADX INFO: renamed from: androidx.leanback.widget.b0$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a extends AbstractC3723b0 {

        /* JADX INFO: renamed from: a */
        Object f16847a;

        /* JADX INFO: renamed from: b */
        Property f16848b;

        public a(Object obj, Property property) {
            this.f16847a = obj;
            this.f16848b = property;
        }

        @Override // androidx.leanback.widget.AbstractC3723b0
        /* JADX INFO: renamed from: a */
        public void mo18541a(Number number) {
            this.f16848b.set(this.f16847a, number);
        }

        @Override // androidx.leanback.widget.AbstractC3723b0
        /* JADX INFO: renamed from: b */
        public boolean mo18542b() {
            return true;
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.b0$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b extends AbstractC3723b0 {

        /* JADX INFO: renamed from: a */
        private final ObjectAnimator f16849a;

        public b(Object obj, PropertyValuesHolder propertyValuesHolder) {
            ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(obj, propertyValuesHolder);
            this.f16849a = objectAnimatorOfPropertyValuesHolder;
            objectAnimatorOfPropertyValuesHolder.setInterpolator(new LinearInterpolator());
            objectAnimatorOfPropertyValuesHolder.setDuration(1000000L);
        }

        @Override // androidx.leanback.widget.AbstractC3723b0
        /* JADX INFO: renamed from: c */
        public void mo17724c(float f9) {
            this.f16849a.setCurrentPlayTime((long) (f9 * 1000000.0f));
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean mo18542b() {
        return false;
    }

    /* JADX INFO: renamed from: a */
    public void mo18541a(Number number) {
    }

    /* JADX INFO: renamed from: c */
    public void mo17724c(float f9) {
    }
}
