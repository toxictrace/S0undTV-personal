package p165S2;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.bumptech.glide.load.AbstractC4433a;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import p183U2.InterfaceC2529b;

/* JADX INFO: renamed from: S2.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C2330f {

    /* JADX INFO: renamed from: f */
    private static final C2325a f9729f = new C2325a();

    /* JADX INFO: renamed from: a */
    private final C2325a f9730a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC2329e f9731b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC2529b f9732c;

    /* JADX INFO: renamed from: d */
    private final ContentResolver f9733d;

    /* JADX INFO: renamed from: e */
    private final List f9734e;

    C2330f(List list, InterfaceC2329e interfaceC2329e, InterfaceC2529b interfaceC2529b, ContentResolver contentResolver) {
        this(list, f9729f, interfaceC2329e, interfaceC2529b, contentResolver);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x004c  */
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x001b: MOVE (r1 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]) (LINE:28), block:B:11:0x001b */
    /* JADX INFO: renamed from: b */
    private String m10860b(Uri uri) throws Throwable {
        Cursor cursorMo10859a;
        Cursor cursor;
        Cursor cursor2 = null;
        try {
            try {
                cursorMo10859a = this.f9731b.mo10859a(uri);
                if (cursorMo10859a != null) {
                    try {
                        if (cursorMo10859a.moveToFirst()) {
                            String string = cursorMo10859a.getString(0);
                            cursorMo10859a.close();
                            return string;
                        }
                    } catch (SecurityException e9) {
                        e = e9;
                        if (Log.isLoggable("ThumbStreamOpener", 3)) {
                            Log.d("ThumbStreamOpener", "Failed to query for thumbnail for Uri: " + uri, e);
                        }
                        if (cursorMo10859a != null) {
                            cursorMo10859a.close();
                        }
                        return null;
                    }
                }
                if (cursorMo10859a != null) {
                    cursorMo10859a.close();
                }
                return null;
            } catch (Throwable th) {
                th = th;
                cursor2 = cursor;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        } catch (SecurityException e10) {
            e = e10;
            cursorMo10859a = null;
        } catch (Throwable th2) {
            th = th2;
            if (cursor2 != null) {
                cursor2.close();
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    private boolean m10861c(File file) {
        return this.f9730a.m10839a(file) && 0 < this.f9730a.m10841c(file);
    }

    /* JADX INFO: renamed from: a */
    int m10862a(Uri uri) {
        InputStream inputStreamOpenInputStream = null;
        try {
            try {
                inputStreamOpenInputStream = this.f9733d.openInputStream(uri);
                return AbstractC4433a.m23257b(this.f9734e, inputStreamOpenInputStream, this.f9732c);
            } finally {
                if (0 != 0) {
                    try {
                        inputStreamOpenInputStream.close();
                    } catch (IOException unused) {
                    }
                }
            }
        } catch (IOException | NullPointerException e9) {
            if (Log.isLoggable("ThumbStreamOpener", 3)) {
                Log.d("ThumbStreamOpener", "Failed to open uri: " + uri, e9);
            }
            if (inputStreamOpenInputStream == null) {
                return -1;
            }
            try {
                inputStreamOpenInputStream.close();
                return -1;
            } catch (IOException unused2) {
                return -1;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public InputStream m10863d(Uri uri) throws Throwable {
        String strM10860b = m10860b(uri);
        if (TextUtils.isEmpty(strM10860b)) {
            return null;
        }
        File fileM10840b = this.f9730a.m10840b(strM10860b);
        if (!m10861c(fileM10840b)) {
            return null;
        }
        Uri uriFromFile = Uri.fromFile(fileM10840b);
        try {
            return this.f9733d.openInputStream(uriFromFile);
        } catch (NullPointerException e9) {
            throw ((FileNotFoundException) new FileNotFoundException("NPE opening uri: " + uri + " -> " + uriFromFile).initCause(e9));
        }
    }

    C2330f(List list, C2325a c2325a, InterfaceC2329e interfaceC2329e, InterfaceC2529b interfaceC2529b, ContentResolver contentResolver) {
        this.f9730a = c2325a;
        this.f9731b = interfaceC2329e;
        this.f9732c = interfaceC2529b;
        this.f9733d = contentResolver;
        this.f9734e = list;
    }
}
