package androidx.transition;

import android.animation.ObjectAnimator;
import android.animation.TypeConverter;
import android.graphics.Path;
import android.util.Property;

/* JADX INFO: renamed from: androidx.transition.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC4155f {

    /* JADX INFO: renamed from: androidx.transition.f$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class a {
        /* JADX INFO: renamed from: a */
        static <T, V> ObjectAnimator m21790a(T t8, Property<T, V> property, Path path) {
            return ObjectAnimator.ofObject(t8, property, (TypeConverter) null, path);
        }
    }

    /* JADX INFO: renamed from: a */
    static ObjectAnimator m21789a(Object obj, Property property, Path path) {
        return a.m21790a(obj, property, path);
    }
}
