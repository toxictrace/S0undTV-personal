package p186U5;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import java.util.EnumMap;
import java.util.Map;
import java.util.regex.Pattern;
import p141P5.EnumC1978e;

/* JADX INFO: renamed from: U5.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2556g {

    /* JADX INFO: renamed from: a */
    private static final String f10864a = "g";

    /* JADX INFO: renamed from: b */
    private static final Pattern f10865b = Pattern.compile(",");

    /* JADX INFO: renamed from: a */
    public static Map m12144a(Intent intent) {
        Bundle extras = intent.getExtras();
        if (extras == null || extras.isEmpty()) {
            return null;
        }
        EnumMap enumMap = new EnumMap(EnumC1978e.class);
        for (EnumC1978e enumC1978e : EnumC1978e.values()) {
            if (enumC1978e != EnumC1978e.CHARACTER_SET && enumC1978e != EnumC1978e.NEED_RESULT_POINT_CALLBACK && enumC1978e != EnumC1978e.POSSIBLE_FORMATS) {
                String strName = enumC1978e.name();
                if (extras.containsKey(strName)) {
                    if (enumC1978e.m9419f().equals(Void.class)) {
                        enumMap.put(enumC1978e, Boolean.TRUE);
                    } else {
                        Object obj = extras.get(strName);
                        if (enumC1978e.m9419f().isInstance(obj)) {
                            enumMap.put(enumC1978e, obj);
                        } else {
                            Log.w(f10864a, "Ignoring hint " + enumC1978e + " because it is not assignable from " + obj);
                        }
                    }
                }
            }
        }
        Log.i(f10864a, "Hints from the Intent: " + enumMap);
        return enumMap;
    }
}
