package androidx.profileinstaller;

import android.content.res.AssetManager;
import android.os.Build;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.concurrent.Executor;
import org.joda.time.DateTimeConstants;

/* JADX INFO: renamed from: androidx.profileinstaller.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C4053b {

    /* JADX INFO: renamed from: a */
    private final AssetManager f18687a;

    /* JADX INFO: renamed from: b */
    private final Executor f18688b;

    /* JADX INFO: renamed from: c */
    private final AbstractC4057f.c f18689c;

    /* JADX INFO: renamed from: e */
    private final File f18691e;

    /* JADX INFO: renamed from: f */
    private final String f18692f;

    /* JADX INFO: renamed from: g */
    private final String f18693g;

    /* JADX INFO: renamed from: h */
    private final String f18694h;

    /* JADX INFO: renamed from: j */
    private C4054c[] f18696j;

    /* JADX INFO: renamed from: k */
    private byte[] f18697k;

    /* JADX INFO: renamed from: i */
    private boolean f18695i = false;

    /* JADX INFO: renamed from: d */
    private final byte[] f18690d = m20612d();

    public C4053b(AssetManager assetManager, Executor executor, AbstractC4057f.c cVar, String str, String str2, String str3, File file) {
        this.f18687a = assetManager;
        this.f18688b = executor;
        this.f18689c = cVar;
        this.f18692f = str;
        this.f18693g = str2;
        this.f18694h = str3;
        this.f18691e = file;
    }

    /* JADX INFO: renamed from: b */
    private C4053b m20610b(C4054c[] c4054cArr, byte[] bArr) {
        try {
            InputStream inputStreamM20614g = m20614g(this.f18687a, this.f18694h);
            if (inputStreamM20614g == null) {
                if (inputStreamM20614g != null) {
                    inputStreamM20614g.close();
                }
                return null;
            }
            try {
                this.f18696j = AbstractC4058g.m20687r(inputStreamM20614g, AbstractC4058g.m20685p(inputStreamM20614g, AbstractC4058g.f18717b), bArr, c4054cArr);
                inputStreamM20614g.close();
                return this;
            } catch (Throwable th) {
                try {
                    inputStreamM20614g.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (FileNotFoundException e9) {
            this.f18689c.mo20597b(9, e9);
        } catch (IOException e10) {
            this.f18689c.mo20597b(7, e10);
        } catch (IllegalStateException e11) {
            this.f18696j = null;
            this.f18689c.mo20597b(8, e11);
        }
    }

    /* JADX INFO: renamed from: c */
    private void m20611c() {
        if (!this.f18695i) {
            throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
        }
    }

    /* JADX INFO: renamed from: d */
    private static byte[] m20612d() {
        int i8 = Build.VERSION.SDK_INT;
        if (i8 < 24) {
            return null;
        }
        if (i8 >= 31) {
            return AbstractC4060i.f18729a;
        }
        switch (i8) {
            case DateTimeConstants.HOURS_PER_DAY /* 24 */:
            case 25:
                return AbstractC4060i.f18733e;
            case 26:
                return AbstractC4060i.f18732d;
            case 27:
                return AbstractC4060i.f18731c;
            case 28:
            case 29:
            case 30:
                return AbstractC4060i.f18730b;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: f */
    private InputStream m20613f(AssetManager assetManager) {
        try {
            return m20614g(assetManager, this.f18693g);
        } catch (FileNotFoundException e9) {
            this.f18689c.mo20597b(6, e9);
            return null;
        } catch (IOException e10) {
            this.f18689c.mo20597b(7, e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: g */
    private InputStream m20614g(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e9) {
            String message = e9.getMessage();
            if (message != null && message.contains("compressed")) {
                this.f18689c.mo20596a(5, null);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: i */
    private C4054c[] m20615i(InputStream inputStream) {
        try {
            try {
                try {
                    C4054c[] c4054cArrM20693x = AbstractC4058g.m20693x(inputStream, AbstractC4058g.m20685p(inputStream, AbstractC4058g.f18716a), this.f18692f);
                    try {
                        inputStream.close();
                        return c4054cArrM20693x;
                    } catch (IOException e9) {
                        this.f18689c.mo20597b(7, e9);
                        return c4054cArrM20693x;
                    }
                } catch (IllegalStateException e10) {
                    this.f18689c.mo20597b(8, e10);
                    try {
                        inputStream.close();
                    } catch (IOException e11) {
                        this.f18689c.mo20597b(7, e11);
                    }
                    return null;
                }
            } catch (IOException e12) {
                this.f18689c.mo20597b(7, e12);
                inputStream.close();
                return null;
            }
        } catch (Throwable th) {
            try {
                inputStream.close();
            } catch (IOException e13) {
                this.f18689c.mo20597b(7, e13);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: j */
    private static boolean m20616j() {
        int i8 = Build.VERSION.SDK_INT;
        if (i8 < 24) {
            return false;
        }
        return i8 >= 31 || i8 == 24 || i8 == 25;
    }

    /* JADX INFO: renamed from: k */
    private void m20617k(final int i8, final Object obj) {
        this.f18688b.execute(new Runnable() { // from class: P1.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f8322n.f18689c.mo20597b(i8, obj);
            }
        });
    }

    /* JADX INFO: renamed from: e */
    public boolean m20618e() {
        if (this.f18690d == null) {
            m20617k(3, Integer.valueOf(Build.VERSION.SDK_INT));
            return false;
        }
        if (!this.f18691e.exists()) {
            try {
                if (!this.f18691e.createNewFile()) {
                    m20617k(4, null);
                    return false;
                }
            } catch (IOException unused) {
                m20617k(4, null);
                return false;
            }
        } else if (!this.f18691e.canWrite()) {
            m20617k(4, null);
            return false;
        }
        this.f18695i = true;
        return true;
    }

    /* JADX INFO: renamed from: h */
    public C4053b m20619h() {
        C4053b c4053bM20610b;
        m20611c();
        if (this.f18690d != null) {
            InputStream inputStreamM20613f = m20613f(this.f18687a);
            if (inputStreamM20613f != null) {
                this.f18696j = m20615i(inputStreamM20613f);
            }
            C4054c[] c4054cArr = this.f18696j;
            if (c4054cArr != null && m20616j() && (c4053bM20610b = m20610b(c4054cArr, this.f18690d)) != null) {
                return c4053bM20610b;
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: l */
    public C4053b m20620l() {
        C4054c[] c4054cArr = this.f18696j;
        byte[] bArr = this.f18690d;
        if (c4054cArr != null && bArr != null) {
            m20611c();
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    AbstractC4058g.m20658F(byteArrayOutputStream, bArr);
                    if (!AbstractC4058g.m20655C(byteArrayOutputStream, bArr, c4054cArr)) {
                        this.f18689c.mo20597b(5, null);
                        this.f18696j = null;
                        byteArrayOutputStream.close();
                        return this;
                    }
                    this.f18697k = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                    this.f18696j = null;
                } catch (Throwable th) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IOException e9) {
                this.f18689c.mo20597b(7, e9);
            } catch (IllegalStateException e10) {
                this.f18689c.mo20597b(8, e10);
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: m */
    public boolean m20621m() {
        byte[] bArr = this.f18697k;
        if (bArr == null) {
            return false;
        }
        m20611c();
        try {
            try {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(this.f18691e);
                    try {
                        FileChannel channel = fileOutputStream.getChannel();
                        try {
                            FileLock fileLockTryLock = channel.tryLock();
                            try {
                                AbstractC4055d.m20633l(byteArrayInputStream, fileOutputStream, fileLockTryLock);
                                m20617k(1, null);
                                if (fileLockTryLock != null) {
                                    fileLockTryLock.close();
                                }
                                channel.close();
                                fileOutputStream.close();
                                byteArrayInputStream.close();
                                this.f18697k = null;
                                this.f18696j = null;
                                return true;
                            } catch (Throwable th) {
                                if (fileLockTryLock != null) {
                                    try {
                                        fileLockTryLock.close();
                                    } catch (Throwable th2) {
                                        th.addSuppressed(th2);
                                    }
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            if (channel != null) {
                                try {
                                    channel.close();
                                } catch (Throwable th4) {
                                    th3.addSuppressed(th4);
                                }
                            }
                            throw th3;
                        }
                    } catch (Throwable th5) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th6) {
                            th5.addSuppressed(th6);
                        }
                        throw th5;
                    }
                } catch (Throwable th7) {
                    try {
                        byteArrayInputStream.close();
                    } catch (Throwable th8) {
                        th7.addSuppressed(th8);
                    }
                    throw th7;
                }
            } catch (FileNotFoundException e9) {
                m20617k(6, e9);
                this.f18697k = null;
                this.f18696j = null;
                return false;
            } catch (IOException e10) {
                m20617k(7, e10);
                this.f18697k = null;
                this.f18696j = null;
                return false;
            }
        } catch (Throwable th9) {
            this.f18697k = null;
            this.f18696j = null;
            throw th9;
        }
    }
}
