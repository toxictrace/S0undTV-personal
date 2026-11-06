package p313h5;

import android.content.Context;
import java.io.File;
import java.io.FilenameFilter;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p221Y4.C2969g;
import p221Y4.C2972j;
import p252b5.AbstractC4295j;

/* JADX INFO: renamed from: h5.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C6276g {

    /* JADX INFO: renamed from: a */
    final String f28019a;

    /* JADX INFO: renamed from: b */
    private final File f28020b;

    /* JADX INFO: renamed from: c */
    private final File f28021c;

    /* JADX INFO: renamed from: d */
    private final File f28022d;

    /* JADX INFO: renamed from: e */
    private final File f28023e;

    /* JADX INFO: renamed from: f */
    private final File f28024f;

    /* JADX INFO: renamed from: g */
    private final File f28025g;

    public C6276g(Context context) {
        String str;
        String strMo30304d = C2972j.f12445a.m13770e(context).mo30304d();
        this.f28019a = strMo30304d;
        File filesDir = context.getFilesDir();
        this.f28020b = filesDir;
        if (m31165x()) {
            str = ".crashlytics.v3" + File.separator + m31164w(strMo30304d);
        } else {
            str = ".com.google.firebase.crashlytics.files.v1";
        }
        File fileM31160s = m31160s(new File(filesDir, str));
        this.f28021c = fileM31160s;
        this.f28022d = m31160s(new File(fileM31160s, "open-sessions"));
        this.f28023e = m31160s(new File(fileM31160s, "reports"));
        this.f28024f = m31160s(new File(fileM31160s, "priority-reports"));
        this.f28025g = m31160s(new File(fileM31160s, "native-reports"));
    }

    /* JADX INFO: renamed from: b */
    private void m31157b(String str) {
        File file = new File(this.f28020b, str);
        if (file.exists() && m31162u(file)) {
            C2969g.m13753f().m13754b("Deleted previous Crashlytics file system: " + file.getPath());
        }
    }

    /* JADX INFO: renamed from: c */
    private void m31158c(final String str) {
        String[] list;
        if (!this.f28020b.exists() || (list = this.f28020b.list(new FilenameFilter() { // from class: h5.f
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str2) {
                return str2.startsWith(str);
            }
        })) == null) {
            return;
        }
        for (String str2 : list) {
            m31157b(str2);
        }
    }

    /* JADX INFO: renamed from: p */
    private File m31159p(String str) {
        return m31161t(new File(this.f28022d, str));
    }

    /* JADX INFO: renamed from: s */
    private static synchronized File m31160s(File file) {
        try {
            if (file.exists()) {
                if (file.isDirectory()) {
                    return file;
                }
                C2969g.m13753f().m13754b("Unexpected non-directory file: " + file + "; deleting file and creating new directory.");
                file.delete();
            }
            if (!file.mkdirs()) {
                C2969g.m13753f().m13756d("Could not create Crashlytics-specific directory: " + file);
            }
            return file;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: t */
    private static File m31161t(File file) {
        file.mkdirs();
        return file;
    }

    /* JADX INFO: renamed from: u */
    static boolean m31162u(File file) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                m31162u(file2);
            }
        }
        return file.delete();
    }

    /* JADX INFO: renamed from: v */
    private static List m31163v(Object[] objArr) {
        return objArr == null ? Collections.EMPTY_LIST : Arrays.asList(objArr);
    }

    /* JADX INFO: renamed from: w */
    static String m31164w(String str) {
        return str.length() > 40 ? AbstractC4295j.m22508A(str) : str.replaceAll("[^a-zA-Z0-9.]", "_");
    }

    /* JADX INFO: renamed from: x */
    private boolean m31165x() {
        return !this.f28019a.isEmpty();
    }

    /* JADX INFO: renamed from: d */
    public void m31166d() {
        m31157b(".com.google.firebase.crashlytics");
        m31157b(".com.google.firebase.crashlytics-ndk");
        if (m31165x()) {
            m31157b(".com.google.firebase.crashlytics.files.v1");
            m31158c(".com.google.firebase.crashlytics.files.v2" + File.pathSeparator);
        }
    }

    /* JADX INFO: renamed from: e */
    public boolean m31167e(String str) {
        return m31162u(new File(this.f28022d, str));
    }

    /* JADX INFO: renamed from: f */
    public List m31168f() {
        return m31163v(this.f28022d.list());
    }

    /* JADX INFO: renamed from: g */
    public File m31169g(String str) {
        return new File(this.f28021c, str);
    }

    /* JADX INFO: renamed from: h */
    public List m31170h(FilenameFilter filenameFilter) {
        return m31163v(this.f28021c.listFiles(filenameFilter));
    }

    /* JADX INFO: renamed from: i */
    public File m31171i(String str) {
        return new File(this.f28025g, str);
    }

    /* JADX INFO: renamed from: j */
    public List m31172j() {
        return m31163v(this.f28025g.listFiles());
    }

    /* JADX INFO: renamed from: k */
    public File m31173k(String str) {
        return m31161t(new File(m31159p(str), "native"));
    }

    /* JADX INFO: renamed from: l */
    public File m31174l(String str) {
        return new File(this.f28024f, str);
    }

    /* JADX INFO: renamed from: m */
    public List m31175m() {
        return m31163v(this.f28024f.listFiles());
    }

    /* JADX INFO: renamed from: n */
    public File m31176n(String str) {
        return new File(this.f28023e, str);
    }

    /* JADX INFO: renamed from: o */
    public List m31177o() {
        return m31163v(this.f28023e.listFiles());
    }

    /* JADX INFO: renamed from: q */
    public File m31178q(String str, String str2) {
        return new File(m31159p(str), str2);
    }

    /* JADX INFO: renamed from: r */
    public List m31179r(String str, FilenameFilter filenameFilter) {
        return m31163v(m31159p(str).listFiles(filenameFilter));
    }
}
