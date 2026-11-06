package p313h5;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicInteger;
import p221Y4.C2969g;
import p252b5.AbstractC4258D;
import p252b5.C4299n;
import p273d5.C5884p;
import p283e5.AbstractC5992F;
import p293f5.C6083j;
import p332j5.InterfaceC6492j;

/* JADX INFO: renamed from: h5.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C6274e {

    /* JADX INFO: renamed from: e */
    private static final Charset f28009e = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: f */
    private static final int f28010f = 15;

    /* JADX INFO: renamed from: g */
    private static final C6083j f28011g = new C6083j();

    /* JADX INFO: renamed from: h */
    private static final Comparator f28012h = new Comparator() { // from class: h5.a
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ((File) obj2).getName().compareTo(((File) obj).getName());
        }
    };

    /* JADX INFO: renamed from: i */
    private static final FilenameFilter f28013i = new FilenameFilter() { // from class: h5.b
        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            return str.startsWith("event");
        }
    };

    /* JADX INFO: renamed from: a */
    private final AtomicInteger f28014a = new AtomicInteger(0);

    /* JADX INFO: renamed from: b */
    private final C6276g f28015b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC6492j f28016c;

    /* JADX INFO: renamed from: d */
    private final C4299n f28017d;

    public C6274e(C6276g c6276g, InterfaceC6492j interfaceC6492j, C4299n c4299n) {
        this.f28015b = c6276g;
        this.f28016c = interfaceC6492j;
        this.f28017d = c4299n;
    }

    /* JADX INFO: renamed from: A */
    private void m31125A(String str, long j8) {
        boolean z8;
        List listM31179r = this.f28015b.m31179r(str, f28013i);
        if (listM31179r.isEmpty()) {
            C2969g.m13753f().m13760i("Session " + str + " has no events.");
            return;
        }
        Collections.sort(listM31179r);
        ArrayList arrayList = new ArrayList();
        Iterator it = listM31179r.iterator();
        loop0: while (true) {
            z8 = false;
            while (true) {
                if (!it.hasNext()) {
                    break loop0;
                }
                File file = (File) it.next();
                try {
                    arrayList.add(f28011g.m30628j(m31145y(file)));
                    if (z8 || m31142s(file.getName())) {
                        z8 = true;
                    }
                } catch (IOException e9) {
                    C2969g.m13753f().m13763l("Could not add event to report for " + file, e9);
                }
            }
        }
        if (!arrayList.isEmpty()) {
            m31126B(this.f28015b.m31178q(str, "report"), arrayList, j8, z8, C5884p.m29527l(str, this.f28015b), this.f28017d.m22545d(str));
        } else {
            C2969g.m13753f().m13762k("Could not parse event files for session " + str);
        }
    }

    /* JADX INFO: renamed from: B */
    private void m31126B(File file, List list, long j8, boolean z8, String str, String str2) {
        try {
            C6083j c6083j = f28011g;
            AbstractC5992F abstractC5992FM30081r = c6083j.m30626L(m31145y(file)).m30085v(j8, z8, str).m30079p(str2).m30081r(list);
            AbstractC5992F.e eVarMo30077n = abstractC5992FM30081r.mo30077n();
            if (eVarMo30077n == null) {
                return;
            }
            C2969g.m13753f().m13754b("appQualitySessionId: " + str2);
            m31128D(z8 ? this.f28015b.m31174l(eVarMo30077n.mo30153i()) : this.f28015b.m31176n(eVarMo30077n.mo30153i()), c6083j.m30627M(abstractC5992FM30081r));
        } catch (IOException e9) {
            C2969g.m13753f().m13763l("Could not synthesize final report file for " + file, e9);
        }
    }

    /* JADX INFO: renamed from: C */
    private int m31127C(String str, int i8) {
        List listM31179r = this.f28015b.m31179r(str, new FilenameFilter() { // from class: h5.c
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str2) {
                return C6274e.m31143t(file, str2);
            }
        });
        Collections.sort(listM31179r, new Comparator() { // from class: h5.d
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C6274e.m31144v((File) obj, (File) obj2);
            }
        });
        return m31135f(listM31179r, i8);
    }

    /* JADX INFO: renamed from: D */
    private static void m31128D(File file, String str) throws IOException {
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), f28009e);
        try {
            outputStreamWriter.write(str);
            outputStreamWriter.close();
        } catch (Throwable th) {
            try {
                outputStreamWriter.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: E */
    private static void m31129E(File file, String str, long j8) throws IOException {
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), f28009e);
        try {
            outputStreamWriter.write(str);
            file.setLastModified(m31137h(j8));
            outputStreamWriter.close();
        } catch (Throwable th) {
            try {
                outputStreamWriter.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: e */
    private SortedSet m31134e(String str) {
        this.f28015b.m31166d();
        SortedSet sortedSetM31150p = m31150p();
        if (str != null) {
            sortedSetM31150p.remove(str);
        }
        if (sortedSetM31150p.size() > 8) {
            while (sortedSetM31150p.size() > 8) {
                String str2 = (String) sortedSetM31150p.last();
                C2969g.m13753f().m13754b("Removing session over cap: " + str2);
                this.f28015b.m31167e(str2);
                sortedSetM31150p.remove(str2);
            }
        }
        return sortedSetM31150p;
    }

    /* JADX INFO: renamed from: f */
    private static int m31135f(List list, int i8) {
        int size = list.size();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            File file = (File) it.next();
            if (size <= i8) {
                break;
            }
            C6276g.m31162u(file);
            size--;
        }
        return size;
    }

    /* JADX INFO: renamed from: g */
    private void m31136g() {
        int i8 = this.f28016c.mo31805b().f28626a.f28638b;
        List listM31140n = m31140n();
        int size = listM31140n.size();
        if (size <= i8) {
            return;
        }
        Iterator it = listM31140n.subList(i8, size).iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
    }

    /* JADX INFO: renamed from: h */
    private static long m31137h(long j8) {
        return j8 * 1000;
    }

    /* JADX INFO: renamed from: j */
    private void m31138j(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
    }

    /* JADX INFO: renamed from: m */
    private static String m31139m(int i8, boolean z8) {
        return "event" + String.format(Locale.US, "%010d", Integer.valueOf(i8)) + (z8 ? "_" : "");
    }

    /* JADX INFO: renamed from: n */
    private List m31140n() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f28015b.m31175m());
        arrayList.addAll(this.f28015b.m31172j());
        Comparator comparator = f28012h;
        Collections.sort(arrayList, comparator);
        List listM31177o = this.f28015b.m31177o();
        Collections.sort(listM31177o, comparator);
        arrayList.addAll(listM31177o);
        return arrayList;
    }

    /* JADX INFO: renamed from: o */
    private static String m31141o(String str) {
        return str.substring(0, f28010f);
    }

    /* JADX INFO: renamed from: s */
    private static boolean m31142s(String str) {
        return str.startsWith("event") && str.endsWith("_");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static boolean m31143t(File file, String str) {
        return str.startsWith("event") && !str.endsWith("_");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public static int m31144v(File file, File file2) {
        return m31141o(file.getName()).compareTo(m31141o(file2.getName()));
    }

    /* JADX INFO: renamed from: y */
    private static String m31145y(File file) throws IOException {
        byte[] bArr = new byte[8192];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        FileInputStream fileInputStream = new FileInputStream(file);
        while (true) {
            try {
                int i8 = fileInputStream.read(bArr);
                if (i8 <= 0) {
                    String str = new String(byteArrayOutputStream.toByteArray(), f28009e);
                    fileInputStream.close();
                    return str;
                }
                byteArrayOutputStream.write(bArr, 0, i8);
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: z */
    private void m31146z(File file, AbstractC5992F.d dVar, String str, AbstractC5992F.a aVar) {
        String strM22545d = this.f28017d.m22545d(str);
        try {
            C6083j c6083j = f28011g;
            m31128D(this.f28015b.m31171i(str), c6083j.m30627M(c6083j.m30626L(m31145y(file)).m30084u(dVar).m30080q(aVar).m30079p(strM22545d)));
        } catch (IOException e9) {
            C2969g.m13753f().m13763l("Could not synthesize final native report file for " + file, e9);
        }
    }

    /* JADX INFO: renamed from: i */
    public void m31147i() {
        m31138j(this.f28015b.m31177o());
        m31138j(this.f28015b.m31175m());
        m31138j(this.f28015b.m31172j());
    }

    /* JADX INFO: renamed from: k */
    public void m31148k(String str, long j8) {
        for (String str2 : m31134e(str)) {
            C2969g.m13753f().m13760i("Finalizing report for session " + str2);
            m31125A(str2, j8);
            this.f28015b.m31167e(str2);
        }
        m31136g();
    }

    /* JADX INFO: renamed from: l */
    public void m31149l(String str, AbstractC5992F.d dVar, AbstractC5992F.a aVar) {
        File fileM31178q = this.f28015b.m31178q(str, "report");
        C2969g.m13753f().m13754b("Writing native session report for " + str + " to file: " + fileM31178q);
        m31146z(fileM31178q, dVar, str, aVar);
    }

    /* JADX INFO: renamed from: p */
    public SortedSet m31150p() {
        return new TreeSet(this.f28015b.m31168f()).descendingSet();
    }

    /* JADX INFO: renamed from: q */
    public long m31151q(String str) {
        return this.f28015b.m31178q(str, "start-time").lastModified();
    }

    /* JADX INFO: renamed from: r */
    public boolean m31152r() {
        return (this.f28015b.m31177o().isEmpty() && this.f28015b.m31175m().isEmpty() && this.f28015b.m31172j().isEmpty()) ? false : true;
    }

    /* JADX INFO: renamed from: u */
    public List m31153u() {
        List<File> listM31140n = m31140n();
        ArrayList arrayList = new ArrayList();
        for (File file : listM31140n) {
            try {
                arrayList.add(AbstractC4258D.m22395a(f28011g.m30626L(m31145y(file)), file.getName(), file));
            } catch (IOException e9) {
                C2969g.m13753f().m13763l("Could not load report file " + file + "; deleting", e9);
                file.delete();
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: w */
    public void m31154w(AbstractC5992F.e.d dVar, String str, boolean z8) {
        int i8 = this.f28016c.mo31805b().f28626a.f28637a;
        try {
            m31128D(this.f28015b.m31178q(str, m31139m(this.f28014a.getAndIncrement(), z8)), f28011g.m30629k(dVar));
        } catch (IOException e9) {
            C2969g.m13753f().m13763l("Could not persist event for session " + str, e9);
        }
        m31127C(str, i8);
    }

    /* JADX INFO: renamed from: x */
    public void m31155x(AbstractC5992F abstractC5992F) {
        AbstractC5992F.e eVarMo30077n = abstractC5992F.mo30077n();
        if (eVarMo30077n == null) {
            C2969g.m13753f().m13754b("Could not get session for report");
            return;
        }
        String strMo30153i = eVarMo30077n.mo30153i();
        try {
            m31128D(this.f28015b.m31178q(strMo30153i, "report"), f28011g.m30627M(abstractC5992F));
            m31129E(this.f28015b.m31178q(strMo30153i, "start-time"), "", eVarMo30077n.mo30156l());
        } catch (IOException e9) {
            C2969g.m13753f().m13755c("Could not persist report for session " + strMo30153i, e9);
        }
    }
}
