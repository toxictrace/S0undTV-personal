package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: renamed from: androidx.constraintlayout.widget.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3447b {

    /* JADX INFO: renamed from: a */
    private boolean f14352a;

    /* JADX INFO: renamed from: b */
    String f14353b;

    /* JADX INFO: renamed from: c */
    private a f14354c;

    /* JADX INFO: renamed from: d */
    private int f14355d;

    /* JADX INFO: renamed from: e */
    private float f14356e;

    /* JADX INFO: renamed from: f */
    private String f14357f;

    /* JADX INFO: renamed from: g */
    boolean f14358g;

    /* JADX INFO: renamed from: h */
    private int f14359h;

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.b$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public enum a {
        INT_TYPE,
        FLOAT_TYPE,
        COLOR_TYPE,
        COLOR_DRAWABLE_TYPE,
        STRING_TYPE,
        BOOLEAN_TYPE,
        DIMENSION_TYPE,
        REFERENCE_TYPE
    }

    public C3447b(String str, a aVar, Object obj, boolean z8) {
        this.f14353b = str;
        this.f14354c = aVar;
        this.f14352a = z8;
        m15662d(obj);
    }

    /* JADX INFO: renamed from: a */
    public static HashMap m15659a(HashMap map, View view) {
        HashMap map2 = new HashMap();
        Class<?> cls = view.getClass();
        for (String str : map.keySet()) {
            C3447b c3447b = (C3447b) map.get(str);
            try {
                if (str.equals("BackgroundColor")) {
                    map2.put(str, new C3447b(c3447b, Integer.valueOf(((ColorDrawable) view.getBackground()).getColor())));
                } else {
                    map2.put(str, new C3447b(c3447b, cls.getMethod("getMap" + str, null).invoke(view, null)));
                }
            } catch (IllegalAccessException e9) {
                Log.e("TransitionLayout", " Custom Attribute \"" + str + "\" not found on " + cls.getName(), e9);
            } catch (NoSuchMethodException e10) {
                Log.e("TransitionLayout", cls.getName() + " must have a method " + str, e10);
            } catch (InvocationTargetException e11) {
                Log.e("TransitionLayout", " Custom Attribute \"" + str + "\" not found on " + cls.getName(), e11);
            }
        }
        return map2;
    }

    /* JADX INFO: renamed from: b */
    public static void m15660b(Context context, XmlPullParser xmlPullParser, HashMap map) {
        a aVar;
        Object objValueOf;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), AbstractC3453h.f14894t4);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        String string = null;
        Object objValueOf2 = null;
        a aVar2 = null;
        boolean z8 = false;
        for (int i8 = 0; i8 < indexCount; i8++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i8);
            if (index == AbstractC3453h.f14902u4) {
                string = typedArrayObtainStyledAttributes.getString(index);
                if (string != null && string.length() > 0) {
                    string = Character.toUpperCase(string.charAt(0)) + string.substring(1);
                }
            } else if (index == AbstractC3453h.f14564E4) {
                string = typedArrayObtainStyledAttributes.getString(index);
                z8 = true;
            } else if (index == AbstractC3453h.f14910v4) {
                objValueOf2 = Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(index, false));
                aVar2 = a.BOOLEAN_TYPE;
            } else {
                if (index == AbstractC3453h.f14926x4) {
                    aVar = a.COLOR_TYPE;
                    objValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(index, 0));
                } else if (index == AbstractC3453h.f14918w4) {
                    aVar = a.COLOR_DRAWABLE_TYPE;
                    objValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(index, 0));
                } else if (index == AbstractC3453h.f14540B4) {
                    aVar = a.DIMENSION_TYPE;
                    objValueOf = Float.valueOf(TypedValue.applyDimension(1, typedArrayObtainStyledAttributes.getDimension(index, 0.0f), context.getResources().getDisplayMetrics()));
                } else if (index == AbstractC3453h.f14934y4) {
                    aVar = a.DIMENSION_TYPE;
                    objValueOf = Float.valueOf(typedArrayObtainStyledAttributes.getDimension(index, 0.0f));
                } else if (index == AbstractC3453h.f14942z4) {
                    aVar = a.FLOAT_TYPE;
                    objValueOf = Float.valueOf(typedArrayObtainStyledAttributes.getFloat(index, Float.NaN));
                } else if (index == AbstractC3453h.f14532A4) {
                    aVar = a.INT_TYPE;
                    objValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getInteger(index, -1));
                } else if (index == AbstractC3453h.f14556D4) {
                    aVar = a.STRING_TYPE;
                    objValueOf = typedArrayObtainStyledAttributes.getString(index);
                } else if (index == AbstractC3453h.f14548C4) {
                    aVar = a.REFERENCE_TYPE;
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                    if (resourceId == -1) {
                        resourceId = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    objValueOf = Integer.valueOf(resourceId);
                }
                Object obj = objValueOf;
                aVar2 = aVar;
                objValueOf2 = obj;
            }
        }
        if (string != null && objValueOf2 != null) {
            map.put(string, new C3447b(string, aVar2, objValueOf2, z8));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: c */
    public static void m15661c(View view, HashMap map) {
        Class<?> cls = view.getClass();
        for (String str : map.keySet()) {
            C3447b c3447b = (C3447b) map.get(str);
            String str2 = c3447b.f14352a ? str : "set" + str;
            try {
                int iOrdinal = c3447b.f14354c.ordinal();
                Class<?> cls2 = Float.TYPE;
                Class<?> cls3 = Integer.TYPE;
                switch (iOrdinal) {
                    case 0:
                        cls.getMethod(str2, cls3).invoke(view, Integer.valueOf(c3447b.f14355d));
                        break;
                    case 1:
                        cls.getMethod(str2, cls2).invoke(view, Float.valueOf(c3447b.f14356e));
                        break;
                    case 2:
                        cls.getMethod(str2, cls3).invoke(view, Integer.valueOf(c3447b.f14359h));
                        break;
                    case 3:
                        Method method = cls.getMethod(str2, Drawable.class);
                        ColorDrawable colorDrawable = new ColorDrawable();
                        colorDrawable.setColor(c3447b.f14359h);
                        method.invoke(view, colorDrawable);
                        break;
                    case 4:
                        cls.getMethod(str2, CharSequence.class).invoke(view, c3447b.f14357f);
                        break;
                    case 5:
                        cls.getMethod(str2, Boolean.TYPE).invoke(view, Boolean.valueOf(c3447b.f14358g));
                        break;
                    case 6:
                        cls.getMethod(str2, cls2).invoke(view, Float.valueOf(c3447b.f14356e));
                        break;
                    case 7:
                        cls.getMethod(str2, cls3).invoke(view, Integer.valueOf(c3447b.f14355d));
                        break;
                }
            } catch (IllegalAccessException e9) {
                Log.e("TransitionLayout", " Custom Attribute \"" + str + "\" not found on " + cls.getName(), e9);
            } catch (NoSuchMethodException e10) {
                Log.e("TransitionLayout", cls.getName() + " must have a method " + str2, e10);
            } catch (InvocationTargetException e11) {
                Log.e("TransitionLayout", " Custom Attribute \"" + str + "\" not found on " + cls.getName(), e11);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public void m15662d(Object obj) {
        switch (this.f14354c) {
            case INT_TYPE:
            case REFERENCE_TYPE:
                this.f14355d = ((Integer) obj).intValue();
                break;
            case FLOAT_TYPE:
                this.f14356e = ((Float) obj).floatValue();
                break;
            case COLOR_TYPE:
            case COLOR_DRAWABLE_TYPE:
                this.f14359h = ((Integer) obj).intValue();
                break;
            case STRING_TYPE:
                this.f14357f = (String) obj;
                break;
            case BOOLEAN_TYPE:
                this.f14358g = ((Boolean) obj).booleanValue();
                break;
            case DIMENSION_TYPE:
                this.f14356e = ((Float) obj).floatValue();
                break;
        }
    }

    public C3447b(C3447b c3447b, Object obj) {
        this.f14352a = false;
        this.f14353b = c3447b.f14353b;
        this.f14354c = c3447b.f14354c;
        m15662d(obj);
    }
}
