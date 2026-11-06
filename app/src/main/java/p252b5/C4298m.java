package p252b5;

import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import p221Y4.C2969g;
import p313h5.C6276g;

/* JADX INFO: renamed from: b5.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C4298m {

    /* JADX INFO: renamed from: d */
    private static final FilenameFilter f20063d = new FilenameFilter() { // from class: b5.k
        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            return str.startsWith("aqs.");
        }
    };

    /* JADX INFO: renamed from: e */
    private static final Comparator f20064e = new Comparator() { // from class: b5.l
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return Long.compare(((File) obj2).lastModified(), ((File) obj).lastModified());
        }
    };

    /* JADX INFO: renamed from: a */
    private final C6276g f20065a;

    /* JADX INFO: renamed from: b */
    private String f20066b = null;

    /* JADX INFO: renamed from: c */
    private String f20067c = null;

    C4298m(C6276g c6276g) {
        this.f20065a = c6276g;
    }

    /* JADX INFO: renamed from: d */
    private static void m22540d(C6276g c6276g, String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        try {
            c6276g.m31178q(str, "aqs." + str2).createNewFile();
        } catch (IOException e9) {
            C2969g.m13753f().m13763l("Failed to persist App Quality Sessions session id.", e9);
        }
    }

    /* JADX INFO: renamed from: e */
    static String m22541e(C6276g c6276g, String str) {
        List listM31179r = c6276g.m31179r(str, f20063d);
        if (!listM31179r.isEmpty()) {
            return ((File) Collections.min(listM31179r, f20064e)).getName().substring(4);
        }
        C2969g.m13753f().m13762k("Unable to read App Quality Sessions session id.");
        return null;
    }

    /* JADX INFO: renamed from: c */
    public synchronized String m22542c(String str) {
        if (Objects.equals(this.f20066b, str)) {
            return this.f20067c;
        }
        return m22541e(this.f20065a, str);
    }

    /* JADX INFO: renamed from: f */
    public synchronized void m22543f(String str) {
        if (!Objects.equals(this.f20067c, str)) {
            m22540d(this.f20065a, this.f20066b, str);
            this.f20067c = str;
        }
    }

    /* JADX INFO: renamed from: g */
    public synchronized void m22544g(String str) {
        if (!Objects.equals(this.f20066b, str)) {
            m22540d(this.f20065a, str, this.f20067c);
            this.f20066b = str;
        }
    }
}
