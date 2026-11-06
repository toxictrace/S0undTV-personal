package p027D;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.content.res.XmlResourceParser;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.xmlpull.v1.XmlPullParserException;
import p126O.AbstractC1765c;

/* JADX INFO: renamed from: D.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0275c extends ContentProvider {

    /* JADX INFO: renamed from: r */
    private static final String[] f1047r = {"_display_name", "_size"};

    /* JADX INFO: renamed from: s */
    private static final File f1048s = new File("/");

    /* JADX INFO: renamed from: t */
    private static final HashMap f1049t = new HashMap();

    /* JADX INFO: renamed from: n */
    private final Object f1050n;

    /* JADX INFO: renamed from: o */
    private final int f1051o;

    /* JADX INFO: renamed from: p */
    private String f1052p;

    /* JADX INFO: renamed from: q */
    private a f1053q;

    /* JADX INFO: renamed from: D.c$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    interface a {
        /* JADX INFO: renamed from: a */
        File mo1206a(Uri uri);

        /* JADX INFO: renamed from: b */
        Uri mo1207b(File file);
    }

    /* JADX INFO: renamed from: D.c$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class b implements a {

        /* JADX INFO: renamed from: a */
        private final String f1054a;

        /* JADX INFO: renamed from: b */
        private final HashMap f1055b = new HashMap();

        b(String str) {
            this.f1054a = str;
        }

        /* JADX INFO: renamed from: d */
        private boolean m1208d(String str, String str2) {
            return AbstractC0275c.m1205k(str).startsWith(AbstractC0275c.m1205k(str2) + '/');
        }

        @Override // p027D.AbstractC0275c.a
        /* JADX INFO: renamed from: a */
        public File mo1206a(Uri uri) {
            String encodedPath = uri.getEncodedPath();
            int iIndexOf = encodedPath.indexOf(47, 1);
            if (iIndexOf == -1) {
                throw new IllegalArgumentException("Unable to find path from root: " + uri);
            }
            String strDecode = Uri.decode(encodedPath.substring(1, iIndexOf));
            String strDecode2 = Uri.decode(encodedPath.substring(iIndexOf + 1));
            File file = (File) this.f1055b.get(strDecode);
            if (file == null) {
                throw new IllegalArgumentException("Unable to find configured root for " + uri);
            }
            File file2 = new File(file, strDecode2);
            try {
                File canonicalFile = file2.getCanonicalFile();
                if (m1208d(canonicalFile.getPath(), file.getPath())) {
                    return canonicalFile;
                }
                throw new SecurityException("Resolved path jumped beyond configured root");
            } catch (IOException unused) {
                throw new IllegalArgumentException("Failed to resolve canonical path for " + file2);
            }
        }

        @Override // p027D.AbstractC0275c.a
        /* JADX INFO: renamed from: b */
        public Uri mo1207b(File file) {
            try {
                String canonicalPath = file.getCanonicalPath();
                Map.Entry entry = null;
                for (Map.Entry entry2 : this.f1055b.entrySet()) {
                    String path = ((File) entry2.getValue()).getPath();
                    if (m1208d(canonicalPath, path) && (entry == null || path.length() > ((File) entry.getValue()).getPath().length())) {
                        entry = entry2;
                    }
                }
                if (entry == null) {
                    throw new IllegalArgumentException("Failed to find configured root that contains " + canonicalPath);
                }
                String path2 = ((File) entry.getValue()).getPath();
                return new Uri.Builder().scheme("content").authority(this.f1054a).encodedPath(Uri.encode((String) entry.getKey()) + '/' + Uri.encode(path2.endsWith("/") ? canonicalPath.substring(path2.length()) : canonicalPath.substring(path2.length() + 1), "/")).build();
            } catch (IOException unused) {
                throw new IllegalArgumentException("Failed to resolve canonical path for " + file);
            }
        }

        /* JADX INFO: renamed from: c */
        void m1209c(String str, File file) {
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException("Name must not be empty");
            }
            try {
                this.f1055b.put(str, file.getCanonicalFile());
            } catch (IOException e9) {
                throw new IllegalArgumentException("Failed to resolve canonical path for " + file, e9);
            }
        }
    }

    public AbstractC0275c() {
        this(0);
    }

    /* JADX INFO: renamed from: b */
    private static File m1196b(File file, String... strArr) {
        for (String str : strArr) {
            if (str != null) {
                file = new File(file, str);
            }
        }
        return file;
    }

    /* JADX INFO: renamed from: c */
    private static Object[] m1197c(Object[] objArr, int i8) {
        Object[] objArr2 = new Object[i8];
        System.arraycopy(objArr, 0, objArr2, 0, i8);
        return objArr2;
    }

    /* JADX INFO: renamed from: d */
    private static String[] m1198d(String[] strArr, int i8) {
        String[] strArr2 = new String[i8];
        System.arraycopy(strArr, 0, strArr2, 0, i8);
        return strArr2;
    }

    /* JADX INFO: renamed from: e */
    static XmlResourceParser m1199e(Context context, String str, ProviderInfo providerInfo, int i8) {
        if (providerInfo == null) {
            throw new IllegalArgumentException("Couldn't find meta-data for provider with authority " + str);
        }
        if (providerInfo.metaData == null && i8 != 0) {
            Bundle bundle = new Bundle(1);
            providerInfo.metaData = bundle;
            bundle.putInt("android.support.FILE_PROVIDER_PATHS", i8);
        }
        XmlResourceParser xmlResourceParserLoadXmlMetaData = providerInfo.loadXmlMetaData(context.getPackageManager(), "android.support.FILE_PROVIDER_PATHS");
        if (xmlResourceParserLoadXmlMetaData != null) {
            return xmlResourceParserLoadXmlMetaData;
        }
        throw new IllegalArgumentException("Missing android.support.FILE_PROVIDER_PATHS meta-data");
    }

    /* JADX INFO: renamed from: f */
    private a m1200f() {
        a aVar;
        synchronized (this.f1050n) {
            try {
                AbstractC1765c.m8433d(this.f1052p, "mAuthority is null. Did you override attachInfo and did not call super.attachInfo()?");
                if (this.f1053q == null) {
                    this.f1053q = m1201g(getContext(), this.f1052p, this.f1051o);
                }
                aVar = this.f1053q;
            } catch (Throwable th) {
                throw th;
            }
        }
        return aVar;
    }

    /* JADX INFO: renamed from: g */
    private static a m1201g(Context context, String str, int i8) {
        a aVarM1204j;
        HashMap map = f1049t;
        synchronized (map) {
            try {
                aVarM1204j = (a) map.get(str);
                if (aVarM1204j == null) {
                    try {
                        try {
                            aVarM1204j = m1204j(context, str, i8);
                            map.put(str, aVarM1204j);
                        } catch (IOException e9) {
                            throw new IllegalArgumentException("Failed to parse android.support.FILE_PROVIDER_PATHS meta-data", e9);
                        }
                    } catch (XmlPullParserException e10) {
                        throw new IllegalArgumentException("Failed to parse android.support.FILE_PROVIDER_PATHS meta-data", e10);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return aVarM1204j;
    }

    /* JADX INFO: renamed from: h */
    public static Uri m1202h(Context context, String str, File file) {
        return m1201g(context, str, 0).mo1207b(file);
    }

    /* JADX INFO: renamed from: i */
    private static int m1203i(String str) {
        if ("r".equals(str)) {
            return 268435456;
        }
        if ("w".equals(str) || "wt".equals(str)) {
            return 738197504;
        }
        if ("wa".equals(str)) {
            return 704643072;
        }
        if ("rw".equals(str)) {
            return 939524096;
        }
        if ("rwt".equals(str)) {
            return 1006632960;
        }
        throw new IllegalArgumentException("Invalid mode: " + str);
    }

    /* JADX INFO: renamed from: j */
    private static a m1204j(Context context, String str, int i8) throws XmlPullParserException, IOException {
        b bVar = new b(str);
        XmlResourceParser xmlResourceParserM1199e = m1199e(context, str, context.getPackageManager().resolveContentProvider(str, 128), i8);
        while (true) {
            int next = xmlResourceParserM1199e.next();
            if (next == 1) {
                return bVar;
            }
            if (next == 2) {
                String name = xmlResourceParserM1199e.getName();
                File externalStorageDirectory = null;
                String attributeValue = xmlResourceParserM1199e.getAttributeValue(null, "name");
                String attributeValue2 = xmlResourceParserM1199e.getAttributeValue(null, "path");
                if ("root-path".equals(name)) {
                    externalStorageDirectory = f1048s;
                } else if ("files-path".equals(name)) {
                    externalStorageDirectory = context.getFilesDir();
                } else if ("cache-path".equals(name)) {
                    externalStorageDirectory = context.getCacheDir();
                } else if ("external-path".equals(name)) {
                    externalStorageDirectory = Environment.getExternalStorageDirectory();
                } else if ("external-files-path".equals(name)) {
                    File[] fileArrM1184g = AbstractC0274b.m1184g(context, null);
                    if (fileArrM1184g.length > 0) {
                        externalStorageDirectory = fileArrM1184g[0];
                    }
                } else if ("external-cache-path".equals(name)) {
                    File[] fileArrM1183f = AbstractC0274b.m1183f(context);
                    if (fileArrM1183f.length > 0) {
                        externalStorageDirectory = fileArrM1183f[0];
                    }
                } else if ("external-media-path".equals(name)) {
                    File[] externalMediaDirs = context.getExternalMediaDirs();
                    if (externalMediaDirs.length > 0) {
                        externalStorageDirectory = externalMediaDirs[0];
                    }
                }
                if (externalStorageDirectory != null) {
                    bVar.m1209c(attributeValue, m1196b(externalStorageDirectory, attributeValue2));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static String m1205k(String str) {
        return (str.length() <= 0 || str.charAt(str.length() + (-1)) != '/') ? str : str.substring(0, str.length() - 1);
    }

    @Override // android.content.ContentProvider
    public void attachInfo(Context context, ProviderInfo providerInfo) {
        super.attachInfo(context, providerInfo);
        if (providerInfo.exported) {
            throw new SecurityException("Provider must not be exported");
        }
        if (!providerInfo.grantUriPermissions) {
            throw new SecurityException("Provider must grant uri permissions");
        }
        String str = providerInfo.authority;
        if (str == null || str.trim().isEmpty()) {
            throw new SecurityException("Provider must have a non-empty authority");
        }
        String str2 = providerInfo.authority.split(";")[0];
        synchronized (this.f1050n) {
            this.f1052p = str2;
        }
        HashMap map = f1049t;
        synchronized (map) {
            map.remove(str2);
        }
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return m1200f().mo1206a(uri).delete() ? 1 : 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        File fileMo1206a = m1200f().mo1206a(uri);
        int iLastIndexOf = fileMo1206a.getName().lastIndexOf(46);
        if (iLastIndexOf < 0) {
            return "application/octet-stream";
        }
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(fileMo1206a.getName().substring(iLastIndexOf + 1));
        return mimeTypeFromExtension != null ? mimeTypeFromExtension : "application/octet-stream";
    }

    @Override // android.content.ContentProvider
    public String getTypeAnonymous(Uri uri) {
        return "application/octet-stream";
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        throw new UnsupportedOperationException("No external inserts");
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public ParcelFileDescriptor openFile(Uri uri, String str) {
        return ParcelFileDescriptor.open(m1200f().mo1206a(uri), m1203i(str));
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        int i8;
        File fileMo1206a = m1200f().mo1206a(uri);
        String queryParameter = uri.getQueryParameter("displayName");
        if (strArr == null) {
            strArr = f1047r;
        }
        String[] strArr3 = new String[strArr.length];
        Object[] objArr = new Object[strArr.length];
        int i9 = 0;
        for (String str3 : strArr) {
            if ("_display_name".equals(str3)) {
                strArr3[i9] = "_display_name";
                i8 = i9 + 1;
                objArr[i9] = queryParameter == null ? fileMo1206a.getName() : queryParameter;
            } else {
                if ("_size".equals(str3)) {
                    strArr3[i9] = "_size";
                    i8 = i9 + 1;
                    objArr[i9] = Long.valueOf(fileMo1206a.length());
                }
            }
            i9 = i8;
        }
        String[] strArrM1198d = m1198d(strArr3, i9);
        Object[] objArrM1197c = m1197c(objArr, i9);
        MatrixCursor matrixCursor = new MatrixCursor(strArrM1198d, 1);
        matrixCursor.addRow(objArrM1197c);
        return matrixCursor;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        throw new UnsupportedOperationException("No external updates");
    }

    protected AbstractC0275c(int i8) {
        this.f1050n = new Object();
        this.f1051o = i8;
    }
}
