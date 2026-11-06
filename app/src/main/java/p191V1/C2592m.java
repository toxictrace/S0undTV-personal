package p191V1;

import android.content.Context;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.channels.ReadableByteChannel;
import java.util.concurrent.Callable;
import p155R1.C2226e;
import p155R1.InterfaceC2227f;
import p160R6.C2267A;
import p200W1.AbstractC2666b;
import p200W1.AbstractC2669e;
import p237a2.InterfaceC3145d;
import p237a2.InterfaceC3146e;
import p270d2.C5864a;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: V1.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2592m implements InterfaceC3146e, InterfaceC2227f {

    /* JADX INFO: renamed from: n */
    private final Context f10999n;

    /* JADX INFO: renamed from: o */
    private final String f11000o;

    /* JADX INFO: renamed from: p */
    private final File f11001p;

    /* JADX INFO: renamed from: q */
    private final Callable f11002q;

    /* JADX INFO: renamed from: r */
    private final int f11003r;

    /* JADX INFO: renamed from: s */
    private final InterfaceC3146e f11004s;

    /* JADX INFO: renamed from: t */
    private C2226e f11005t;

    /* JADX INFO: renamed from: u */
    private boolean f11006u;

    public C2592m(Context context, String str, File file, Callable callable, int i8, InterfaceC3146e interfaceC3146e) {
        AbstractC6232n.m31003e(context, "context");
        AbstractC6232n.m31003e(interfaceC3146e, "delegate");
        this.f10999n = context;
        this.f11000o = str;
        this.f11001p = file;
        this.f11002q = callable;
        this.f11003r = i8;
        this.f11004s = interfaceC3146e;
    }

    /* JADX INFO: renamed from: b */
    private final void m12261b(File file, boolean z8) throws Throwable {
        ReadableByteChannel readableByteChannelNewChannel;
        if (this.f11000o != null) {
            readableByteChannelNewChannel = Channels.newChannel(this.f10999n.getAssets().open(this.f11000o));
            AbstractC6232n.m31002d(readableByteChannelNewChannel, "newChannel(...)");
        } else if (this.f11001p != null) {
            readableByteChannelNewChannel = new FileInputStream(this.f11001p).getChannel();
            AbstractC6232n.m31002d(readableByteChannelNewChannel, "getChannel(...)");
        } else {
            Callable callable = this.f11002q;
            if (callable == null) {
                throw new IllegalStateException("copyFromAssetPath, copyFromFile and copyFromInputStream are all null!");
            }
            try {
                readableByteChannelNewChannel = Channels.newChannel((InputStream) callable.call());
                AbstractC6232n.m31002d(readableByteChannelNewChannel, "newChannel(...)");
            } catch (Exception e9) {
                throw new IOException("inputStreamCallable exception on call", e9);
            }
        }
        File fileCreateTempFile = File.createTempFile("room-copy-helper", ".tmp", this.f10999n.getCacheDir());
        fileCreateTempFile.deleteOnExit();
        FileChannel channel = new FileOutputStream(fileCreateTempFile).getChannel();
        AbstractC6232n.m31000b(channel);
        AbstractC2669e.m12601a(readableByteChannelNewChannel, channel);
        File parentFile = file.getParentFile();
        if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
            throw new IOException("Failed to create directories for " + file.getAbsolutePath());
        }
        AbstractC6232n.m31000b(fileCreateTempFile);
        m12262c(fileCreateTempFile, z8);
        if (fileCreateTempFile.renameTo(file)) {
            return;
        }
        throw new IOException("Failed to move intermediate file (" + fileCreateTempFile.getAbsolutePath() + ") to destination (" + file.getAbsolutePath() + ").");
    }

    /* JADX INFO: renamed from: c */
    private final void m12262c(File file, boolean z8) {
        C2226e c2226e = this.f11005t;
        if (c2226e == null) {
            AbstractC6232n.m31013o("databaseConfiguration");
            c2226e = null;
        }
        c2226e.getClass();
    }

    /* JADX INFO: renamed from: m */
    private final void m12263m(boolean z8) {
        String databaseName = getDatabaseName();
        if (databaseName == null) {
            throw new IllegalStateException("Required value was null.");
        }
        File databasePath = this.f10999n.getDatabasePath(databaseName);
        C2226e c2226e = this.f11005t;
        C2226e c2226e2 = null;
        if (c2226e == null) {
            AbstractC6232n.m31013o("databaseConfiguration");
            c2226e = null;
        }
        C5864a c5864a = new C5864a(databaseName, this.f10999n.getFilesDir(), c2226e.f9464v);
        try {
            C5864a.m29421c(c5864a, false, 1, null);
            if (!databasePath.exists()) {
                try {
                    AbstractC6232n.m31000b(databasePath);
                    m12261b(databasePath, z8);
                    c5864a.m29423d();
                    return;
                } catch (IOException e9) {
                    throw new RuntimeException("Unable to copy database file.", e9);
                }
            }
            try {
                AbstractC6232n.m31000b(databasePath);
                int iM12589g = AbstractC2666b.m12589g(databasePath);
                if (iM12589g == this.f11003r) {
                    c5864a.m29423d();
                    return;
                }
                C2226e c2226e3 = this.f11005t;
                if (c2226e3 == null) {
                    AbstractC6232n.m31013o("databaseConfiguration");
                    c2226e3 = null;
                }
                if (c2226e3.f9446d.m10615d(iM12589g, this.f11003r) != null) {
                    c5864a.m29423d();
                    return;
                }
                C2226e c2226e4 = this.f11005t;
                if (c2226e4 == null) {
                    AbstractC6232n.m31013o("databaseConfiguration");
                } else {
                    c2226e2 = c2226e4;
                }
                if (c2226e2.m10505f(iM12589g, this.f11003r)) {
                    c5864a.m29423d();
                    return;
                }
                if (this.f10999n.deleteDatabase(databaseName)) {
                    try {
                        m12261b(databasePath, z8);
                        C2267A c2267a = C2267A.f9604a;
                    } catch (IOException e10) {
                        Log.w("ROOM", "Unable to copy database file.", e10);
                    }
                } else {
                    Log.w("ROOM", "Failed to delete database file (" + databaseName + ") for a copy destructive migration.");
                }
                c5864a.m29423d();
                return;
            } catch (IOException e11) {
                Log.w("ROOM", "Unable to read database version.", e11);
                c5864a.m29423d();
                return;
            }
        } catch (Throwable th) {
            c5864a.m29423d();
            throw th;
        }
        c5864a.m29423d();
        throw th;
    }

    @Override // p155R1.InterfaceC2227f
    /* JADX INFO: renamed from: a */
    public InterfaceC3146e mo10507a() {
        return this.f11004s;
    }

    @Override // p237a2.InterfaceC3146e, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        mo10507a().close();
        this.f11006u = false;
    }

    @Override // p237a2.InterfaceC3146e
    public String getDatabaseName() {
        return mo10507a().getDatabaseName();
    }

    /* JADX INFO: renamed from: k */
    public final void m12264k(C2226e c2226e) {
        AbstractC6232n.m31003e(c2226e, "databaseConfiguration");
        this.f11005t = c2226e;
    }

    @Override // p237a2.InterfaceC3146e
    /* JADX INFO: renamed from: o0 */
    public InterfaceC3145d mo12215o0() {
        if (!this.f11006u) {
            m12263m(true);
            this.f11006u = true;
        }
        return mo10507a().mo12215o0();
    }

    @Override // p237a2.InterfaceC3146e
    public void setWriteAheadLoggingEnabled(boolean z8) {
        mo10507a().setWriteAheadLoggingEnabled(z8);
    }
}
