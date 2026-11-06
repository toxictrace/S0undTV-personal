package p379o7;

import java.io.Serializable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: o7.l */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6815l implements Serializable {

    /* JADX INFO: renamed from: o */
    public static final a f29707o = new a(null);

    /* JADX INFO: renamed from: n */
    private final Pattern f29708n;

    /* JADX INFO: renamed from: o7.l$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        private a() {
        }
    }

    public C6815l(Pattern pattern) {
        AbstractC6232n.m31003e(pattern, "nativePattern");
        this.f29708n = pattern;
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC6812i m32591a(CharSequence charSequence, int i8) {
        AbstractC6232n.m31003e(charSequence, "input");
        Matcher matcherRegion = this.f29708n.matcher(charSequence).useAnchoringBounds(false).useTransparentBounds(true).region(i8, charSequence.length());
        if (!matcherRegion.lookingAt()) {
            return null;
        }
        AbstractC6232n.m31000b(matcherRegion);
        return new C6813j(matcherRegion, charSequence);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m32592b(CharSequence charSequence) {
        AbstractC6232n.m31003e(charSequence, "input");
        return this.f29708n.matcher(charSequence).matches();
    }

    /* JADX INFO: renamed from: c */
    public final String m32593c(CharSequence charSequence, String str) {
        AbstractC6232n.m31003e(charSequence, "input");
        AbstractC6232n.m31003e(str, "replacement");
        String strReplaceAll = this.f29708n.matcher(charSequence).replaceAll(str);
        AbstractC6232n.m31002d(strReplaceAll, "replaceAll(...)");
        return strReplaceAll;
    }

    public String toString() {
        String string = this.f29708n.toString();
        AbstractC6232n.m31002d(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C6815l(String str) {
        AbstractC6232n.m31003e(str, "pattern");
        Pattern patternCompile = Pattern.compile(str);
        AbstractC6232n.m31002d(patternCompile, "compile(...)");
        this(patternCompile);
    }
}
