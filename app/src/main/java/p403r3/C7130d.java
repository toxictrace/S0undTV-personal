package p403r3;

import android.content.Context;
import android.util.Log;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import p412s3.C7239i;

/* JADX INFO: renamed from: r3.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7130d {

    /* JADX INFO: renamed from: a */
    protected final Set f31080a;

    /* JADX INFO: renamed from: b */
    protected final AbstractC7129c.b f31081b;

    /* JADX INFO: renamed from: c */
    protected final AbstractC7129c.a f31082c;

    /* JADX INFO: renamed from: d */
    protected boolean f31083d;

    /* JADX INFO: renamed from: e */
    protected boolean f31084e;

    /* JADX INFO: renamed from: r3.d$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements Runnable {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ Context f31085n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ String f31086o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ String f31087p;

        a(Context context, String str, String str2, AbstractC7129c.c cVar) {
            this.f31085n = context;
            this.f31086o = str;
            this.f31087p = str2;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:?, code lost:
        
            throw null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:?, code lost:
        
            throw null;
         */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void run() throws java.lang.Throwable {
            /*
                r5 = this;
                r0 = 0
                r3.d r1 = p403r3.C7130d.this     // Catch: p403r3.C7128b -> Ld java.lang.UnsatisfiedLinkError -> Le
                android.content.Context r2 = r5.f31085n     // Catch: p403r3.C7128b -> Ld java.lang.UnsatisfiedLinkError -> Le
                java.lang.String r3 = r5.f31086o     // Catch: p403r3.C7128b -> Ld java.lang.UnsatisfiedLinkError -> Le
                java.lang.String r4 = r5.f31087p     // Catch: p403r3.C7128b -> Ld java.lang.UnsatisfiedLinkError -> Le
                p403r3.C7130d.m33619a(r1, r2, r3, r4)     // Catch: p403r3.C7128b -> Ld java.lang.UnsatisfiedLinkError -> Le
                throw r0
            Ld:
                throw r0
            Le:
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: p403r3.C7130d.a.run():void");
        }
    }

    /* JADX INFO: renamed from: r3.d$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b implements FilenameFilter {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f31089a;

        b(String str) {
            this.f31089a = str;
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return str.startsWith(this.f31089a);
        }
    }

    protected C7130d() {
        this(new C7131e(), new C7127a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public void m33620g(Context context, String str, String str2) throws Throwable {
        C7130d c7130d;
        Context context2;
        C7239i c7239i;
        if (this.f31080a.contains(str) && !this.f31083d) {
            m33627i("%s already loaded previously!", str);
            return;
        }
        try {
            this.f31081b.mo33615b(str);
            this.f31080a.add(str);
            m33627i("%s (%s) was loaded normally!", str, str2);
        } catch (UnsatisfiedLinkError e9) {
            m33627i("Loading the library normally failed: %s", Log.getStackTraceString(e9));
            m33627i("%s (%s) was not loaded normally, re-linking...", str, str2);
            File fileM33623d = m33623d(context, str, str2);
            if (!fileM33623d.exists() || this.f31083d) {
                if (this.f31083d) {
                    m33627i("Forcing a re-link of %s (%s)...", str, str2);
                }
                m33621b(context, str, str2);
                c7130d = this;
                context2 = context;
                this.f31082c.mo33611a(context2, this.f31081b.mo33617d(), this.f31081b.mo33614a(str), fileM33623d, c7130d);
            } else {
                c7130d = this;
                context2 = context;
            }
            try {
                if (c7130d.f31084e) {
                    try {
                        c7239i = new C7239i(fileM33623d);
                        try {
                            List listM34034c = c7239i.m34034c();
                            c7239i.close();
                            Iterator it = listM34034c.iterator();
                            while (it.hasNext()) {
                                m33624e(context2, c7130d.f31081b.mo33616c((String) it.next()));
                            }
                        } catch (Throwable th) {
                            th = th;
                            Throwable th2 = th;
                            if (c7239i == null) {
                                throw th2;
                            }
                            c7239i.close();
                            throw th2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        c7239i = null;
                    }
                }
            } catch (IOException unused) {
            }
            c7130d.f31081b.mo33618e(fileM33623d.getAbsolutePath());
            c7130d.f31080a.add(str);
            m33627i("%s (%s) was re-linked!", str, str2);
        }
    }

    /* JADX INFO: renamed from: b */
    protected void m33621b(Context context, String str, String str2) {
        File fileM33622c = m33622c(context);
        File fileM33623d = m33623d(context, str, str2);
        File[] fileArrListFiles = fileM33622c.listFiles(new b(this.f31081b.mo33614a(str)));
        if (fileArrListFiles == null) {
            return;
        }
        for (File file : fileArrListFiles) {
            if (this.f31083d || !file.getAbsolutePath().equals(fileM33623d.getAbsolutePath())) {
                file.delete();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    protected File m33622c(Context context) {
        return context.getDir("lib", 0);
    }

    /* JADX INFO: renamed from: d */
    protected File m33623d(Context context, String str, String str2) {
        String strMo33614a = this.f31081b.mo33614a(str);
        if (AbstractC7132f.m33628a(str2)) {
            return new File(m33622c(context), strMo33614a);
        }
        return new File(m33622c(context), strMo33614a + "." + str2);
    }

    /* JADX INFO: renamed from: e */
    public void m33624e(Context context, String str) {
        m33625f(context, str, null, null);
    }

    /* JADX INFO: renamed from: f */
    public void m33625f(Context context, String str, String str2, AbstractC7129c.c cVar) {
        if (context == null) {
            throw new IllegalArgumentException("Given context is null");
        }
        if (AbstractC7132f.m33628a(str)) {
            throw new IllegalArgumentException("Given library is either null or empty");
        }
        m33627i("Beginning load of %s...", str);
        if (cVar == null) {
            m33620g(context, str, str2);
        } else {
            new Thread(new a(context, str, str2, cVar)).start();
        }
    }

    /* JADX INFO: renamed from: i */
    public void m33627i(String str, Object... objArr) {
        m33626h(String.format(Locale.US, str, objArr));
    }

    protected C7130d(AbstractC7129c.b bVar, AbstractC7129c.a aVar) {
        this.f31080a = new HashSet();
        if (bVar == null) {
            throw new IllegalArgumentException("Cannot pass null library loader");
        }
        if (aVar == null) {
            throw new IllegalArgumentException("Cannot pass null library installer");
        }
        this.f31081b = bVar;
        this.f31082c = aVar;
    }

    /* JADX INFO: renamed from: h */
    public void m33626h(String str) {
    }
}
