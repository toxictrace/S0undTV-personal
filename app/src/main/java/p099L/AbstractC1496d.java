package p099L;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import java.io.Serializable;
import p160R6.C2282n;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: L.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1496d {
    /* JADX INFO: renamed from: a */
    public static final Bundle m6976a(C2282n... c2282nArr) {
        Bundle bundle = new Bundle(c2282nArr.length);
        for (C2282n c2282n : c2282nArr) {
            String str = (String) c2282n.m10689a();
            Object objM10690b = c2282n.m10690b();
            if (objM10690b == null) {
                bundle.putString(str, null);
            } else if (objM10690b instanceof Boolean) {
                bundle.putBoolean(str, ((Boolean) objM10690b).booleanValue());
            } else if (objM10690b instanceof Byte) {
                bundle.putByte(str, ((Number) objM10690b).byteValue());
            } else if (objM10690b instanceof Character) {
                bundle.putChar(str, ((Character) objM10690b).charValue());
            } else if (objM10690b instanceof Double) {
                bundle.putDouble(str, ((Number) objM10690b).doubleValue());
            } else if (objM10690b instanceof Float) {
                bundle.putFloat(str, ((Number) objM10690b).floatValue());
            } else if (objM10690b instanceof Integer) {
                bundle.putInt(str, ((Number) objM10690b).intValue());
            } else if (objM10690b instanceof Long) {
                bundle.putLong(str, ((Number) objM10690b).longValue());
            } else if (objM10690b instanceof Short) {
                bundle.putShort(str, ((Number) objM10690b).shortValue());
            } else if (objM10690b instanceof Bundle) {
                bundle.putBundle(str, (Bundle) objM10690b);
            } else if (objM10690b instanceof CharSequence) {
                bundle.putCharSequence(str, (CharSequence) objM10690b);
            } else if (objM10690b instanceof Parcelable) {
                bundle.putParcelable(str, (Parcelable) objM10690b);
            } else if (objM10690b instanceof boolean[]) {
                bundle.putBooleanArray(str, (boolean[]) objM10690b);
            } else if (objM10690b instanceof byte[]) {
                bundle.putByteArray(str, (byte[]) objM10690b);
            } else if (objM10690b instanceof char[]) {
                bundle.putCharArray(str, (char[]) objM10690b);
            } else if (objM10690b instanceof double[]) {
                bundle.putDoubleArray(str, (double[]) objM10690b);
            } else if (objM10690b instanceof float[]) {
                bundle.putFloatArray(str, (float[]) objM10690b);
            } else if (objM10690b instanceof int[]) {
                bundle.putIntArray(str, (int[]) objM10690b);
            } else if (objM10690b instanceof long[]) {
                bundle.putLongArray(str, (long[]) objM10690b);
            } else if (objM10690b instanceof short[]) {
                bundle.putShortArray(str, (short[]) objM10690b);
            } else if (objM10690b instanceof Object[]) {
                Class<?> componentType = objM10690b.getClass().getComponentType();
                AbstractC6232n.m31000b(componentType);
                if (Parcelable.class.isAssignableFrom(componentType)) {
                    AbstractC6232n.m31001c(objM10690b, "null cannot be cast to non-null type kotlin.Array<android.os.Parcelable>");
                    bundle.putParcelableArray(str, (Parcelable[]) objM10690b);
                } else if (String.class.isAssignableFrom(componentType)) {
                    AbstractC6232n.m31001c(objM10690b, "null cannot be cast to non-null type kotlin.Array<kotlin.String>");
                    bundle.putStringArray(str, (String[]) objM10690b);
                } else if (CharSequence.class.isAssignableFrom(componentType)) {
                    AbstractC6232n.m31001c(objM10690b, "null cannot be cast to non-null type kotlin.Array<kotlin.CharSequence>");
                    bundle.putCharSequenceArray(str, (CharSequence[]) objM10690b);
                } else {
                    if (!Serializable.class.isAssignableFrom(componentType)) {
                        throw new IllegalArgumentException("Illegal value array type " + componentType.getCanonicalName() + " for key \"" + str + '\"');
                    }
                    bundle.putSerializable(str, (Serializable) objM10690b);
                }
            } else if (objM10690b instanceof Serializable) {
                bundle.putSerializable(str, (Serializable) objM10690b);
            } else if (objM10690b instanceof IBinder) {
                bundle.putBinder(str, (IBinder) objM10690b);
            } else if (objM10690b instanceof Size) {
                bundle.putSize(str, (Size) objM10690b);
            } else {
                if (!(objM10690b instanceof SizeF)) {
                    throw new IllegalArgumentException("Illegal value type " + objM10690b.getClass().getCanonicalName() + " for key \"" + str + '\"');
                }
                bundle.putSizeF(str, (SizeF) objM10690b);
            }
        }
        return bundle;
    }
}
