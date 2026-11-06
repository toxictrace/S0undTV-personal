package p108M;

import android.content.ContentProviderClient;
import android.content.ContentUris;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.RemoteException;
import android.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import p045F.AbstractC0440e;
import p045F.AbstractC0443h;
import p054G.AbstractC0595u;
import p290f2.AbstractC6061a;
import p408s.C7171k;

/* JADX INFO: renamed from: M.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC1587e {

    /* JADX INFO: renamed from: a */
    private static final C7171k f6831a = new C7171k(2);

    /* JADX INFO: renamed from: b */
    private static final Comparator f6832b = new Comparator() { // from class: M.c
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return AbstractC1587e.m7419a((byte[]) obj, (byte[]) obj2);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M.e$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    interface a {
        /* JADX INFO: renamed from: a */
        Cursor mo7426a(Uri uri, String[] strArr, String str, String[] strArr2, String str2, CancellationSignal cancellationSignal);

        void close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M.e$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class b implements a {

        /* JADX INFO: renamed from: a */
        private final ContentProviderClient f6833a;

        b(Context context, Uri uri) {
            this.f6833a = context.getContentResolver().acquireUnstableContentProviderClient(uri);
        }

        @Override // p108M.AbstractC1587e.a
        /* JADX INFO: renamed from: a */
        public Cursor mo7426a(Uri uri, String[] strArr, String str, String[] strArr2, String str2, CancellationSignal cancellationSignal) {
            ContentProviderClient contentProviderClient = this.f6833a;
            if (contentProviderClient == null) {
                return null;
            }
            try {
                return contentProviderClient.query(uri, strArr, str, strArr2, str2, cancellationSignal);
            } catch (RemoteException e9) {
                Log.w("FontsProvider", "Unable to query the content provider", e9);
                return null;
            }
        }

        @Override // p108M.AbstractC1587e.a
        public void close() {
            ContentProviderClient contentProviderClient = this.f6833a;
            if (contentProviderClient != null) {
                contentProviderClient.release();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M.e$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class c implements a {

        /* JADX INFO: renamed from: a */
        private final ContentProviderClient f6834a;

        c(Context context, Uri uri) {
            this.f6834a = context.getContentResolver().acquireUnstableContentProviderClient(uri);
        }

        @Override // p108M.AbstractC1587e.a
        /* JADX INFO: renamed from: a */
        public Cursor mo7426a(Uri uri, String[] strArr, String str, String[] strArr2, String str2, CancellationSignal cancellationSignal) {
            ContentProviderClient contentProviderClient = this.f6834a;
            if (contentProviderClient == null) {
                return null;
            }
            try {
                return contentProviderClient.query(uri, strArr, str, strArr2, str2, cancellationSignal);
            } catch (RemoteException e9) {
                Log.w("FontsProvider", "Unable to query the content provider", e9);
                return null;
            }
        }

        @Override // p108M.AbstractC1587e.a
        public void close() throws Exception {
            ContentProviderClient contentProviderClient = this.f6834a;
            if (contentProviderClient != null) {
                AbstractC0440e.m2031a(contentProviderClient);
            }
        }
    }

    /* JADX INFO: renamed from: M.e$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class d {

        /* JADX INFO: renamed from: a */
        String f6835a;

        /* JADX INFO: renamed from: b */
        String f6836b;

        /* JADX INFO: renamed from: c */
        List f6837c;

        d(String str, String str2, List list) {
            this.f6835a = str;
            this.f6836b = str2;
            this.f6837c = list;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return Objects.equals(this.f6835a, dVar.f6835a) && Objects.equals(this.f6836b, dVar.f6836b) && Objects.equals(this.f6837c, dVar.f6837c);
        }

        public int hashCode() {
            return Objects.hash(this.f6835a, this.f6836b, this.f6837c);
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ int m7419a(byte[] bArr, byte[] bArr2) {
        if (bArr.length != bArr2.length) {
            return bArr.length - bArr2.length;
        }
        for (int i8 = 0; i8 < bArr.length; i8++) {
            byte b9 = bArr[i8];
            byte b10 = bArr2[i8];
            if (b9 != b10) {
                return b9 - b10;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: b */
    private static List m7420b(Signature[] signatureArr) {
        ArrayList arrayList = new ArrayList();
        for (Signature signature : signatureArr) {
            arrayList.add(signature.toByteArray());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    private static boolean m7421c(List list, List list2) {
        if (list.size() != list2.size()) {
            return false;
        }
        for (int i8 = 0; i8 < list.size(); i8++) {
            if (!Arrays.equals((byte[]) list.get(i8), (byte[]) list2.get(i8))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    private static List m7422d(C1588f c1588f, Resources resources) {
        return c1588f.m7428b() != null ? c1588f.m7428b() : AbstractC0443h.m2036c(resources, c1588f.m7429c());
    }

    /* JADX INFO: renamed from: e */
    static AbstractC1592j.a m7423e(Context context, List list, CancellationSignal cancellationSignal) {
        String strM7434h;
        Typeface typefaceM2769h;
        AbstractC6061a.m30567c("FontProvider.getFontFamilyResult");
        try {
            ArrayList arrayList = new ArrayList();
            for (int i8 = 0; i8 < list.size(); i8++) {
                C1588f c1588f = (C1588f) list.get(i8);
                if (Build.VERSION.SDK_INT < 31 || (typefaceM2769h = AbstractC0595u.m2769h((strM7434h = c1588f.m7434h()))) == null || AbstractC0595u.m2771j(typefaceM2769h) == null) {
                    ProviderInfo providerInfoM7424f = m7424f(context.getPackageManager(), c1588f, context.getResources());
                    if (providerInfoM7424f == null) {
                        return AbstractC1592j.a.m7452b(1, null);
                    }
                    arrayList.add(m7425g(context, c1588f, providerInfoM7424f.authority, cancellationSignal));
                } else {
                    arrayList.add(new AbstractC1592j.b[]{new AbstractC1592j.b(strM7434h, c1588f.m7435i())});
                }
            }
            return AbstractC1592j.a.m7451a(0, arrayList);
        } finally {
            AbstractC6061a.m30570f();
        }
    }

    /* JADX INFO: renamed from: f */
    static ProviderInfo m7424f(PackageManager packageManager, C1588f c1588f, Resources resources) {
        AbstractC6061a.m30567c("FontProvider.getProvider");
        try {
            List listM7422d = m7422d(c1588f, resources);
            d dVar = new d(c1588f.m7431e(), c1588f.m7432f(), listM7422d);
            ProviderInfo providerInfo = (ProviderInfo) f6831a.m33843d(dVar);
            if (providerInfo != null) {
                AbstractC6061a.m30570f();
                return providerInfo;
            }
            String strM7431e = c1588f.m7431e();
            ProviderInfo providerInfoResolveContentProvider = packageManager.resolveContentProvider(strM7431e, 0);
            if (providerInfoResolveContentProvider == null) {
                throw new PackageManager.NameNotFoundException("No package found for authority: " + strM7431e);
            }
            if (!providerInfoResolveContentProvider.packageName.equals(c1588f.m7432f())) {
                throw new PackageManager.NameNotFoundException("Found content provider " + strM7431e + ", but package was not " + c1588f.m7432f());
            }
            List listM7420b = m7420b(packageManager.getPackageInfo(providerInfoResolveContentProvider.packageName, 64).signatures);
            Collections.sort(listM7420b, f6832b);
            for (int i8 = 0; i8 < listM7422d.size(); i8++) {
                ArrayList arrayList = new ArrayList((Collection) listM7422d.get(i8));
                Collections.sort(arrayList, f6832b);
                if (m7421c(listM7420b, arrayList)) {
                    f6831a.m33845f(dVar, providerInfoResolveContentProvider);
                    AbstractC6061a.m30570f();
                    return providerInfoResolveContentProvider;
                }
            }
            AbstractC6061a.m30570f();
            return null;
        } catch (Throwable th) {
            AbstractC6061a.m30570f();
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v2, types: [M.e$a] */
    /* JADX WARN: Type inference failed for: r19v7 */
    /* JADX INFO: renamed from: g */
    static AbstractC1592j.b[] m7425g(Context context, C1588f c1588f, String str, CancellationSignal cancellationSignal) {
        a r19;
        a aVar;
        AbstractC6061a.m30567c("FontProvider.query");
        try {
            ArrayList arrayList = new ArrayList();
            Uri uriBuild = new Uri.Builder().scheme("content").authority(str).build();
            Uri uriBuild2 = new Uri.Builder().scheme("content").authority(str).appendPath("file").build();
            a aVarM7418a = AbstractC1586d.m7418a(context, uriBuild);
            Cursor cursorMo7426a = null;
            try {
                String[] strArr = {"_id", "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"};
                AbstractC6061a.m30567c("ContentQueryWrapper.query");
                try {
                    try {
                        cursorMo7426a = aVarM7418a.mo7426a(uriBuild, strArr, "query = ?", new String[]{c1588f.m7433g()}, null, cancellationSignal);
                        AbstractC6061a.m30570f();
                        if (cursorMo7426a == null || cursorMo7426a.getCount() <= 0) {
                            aVar = aVarM7418a;
                        } else {
                            int columnIndex = cursorMo7426a.getColumnIndex("result_code");
                            ArrayList arrayList2 = new ArrayList();
                            int columnIndex2 = cursorMo7426a.getColumnIndex("_id");
                            int columnIndex3 = cursorMo7426a.getColumnIndex("file_id");
                            int columnIndex4 = cursorMo7426a.getColumnIndex("font_ttc_index");
                            int columnIndex5 = cursorMo7426a.getColumnIndex("font_weight");
                            int columnIndex6 = cursorMo7426a.getColumnIndex("font_italic");
                            while (cursorMo7426a.moveToNext()) {
                                int i8 = columnIndex != -1 ? cursorMo7426a.getInt(columnIndex) : 0;
                                arrayList2.add(new AbstractC1592j.b(columnIndex3 == -1 ? ContentUris.withAppendedId(uriBuild, cursorMo7426a.getLong(columnIndex2)) : ContentUris.withAppendedId(uriBuild2, cursorMo7426a.getLong(columnIndex3)), columnIndex4 != -1 ? cursorMo7426a.getInt(columnIndex4) : 0, columnIndex5 != -1 ? cursorMo7426a.getInt(columnIndex5) : 400, columnIndex6 != -1 && cursorMo7426a.getInt(columnIndex6) == 1, c1588f.m7435i(), i8));
                                aVarM7418a = aVarM7418a;
                            }
                            aVar = aVarM7418a;
                            arrayList = arrayList2;
                        }
                        if (cursorMo7426a != null) {
                            cursorMo7426a.close();
                        }
                        aVar.close();
                        return (AbstractC1592j.b[]) arrayList.toArray(new AbstractC1592j.b[0]);
                    } finally {
                        AbstractC6061a.m30570f();
                    }
                } catch (Throwable th) {
                    th = th;
                    r19 = aVarM7418a;
                    if (cursorMo7426a != null) {
                        cursorMo7426a.close();
                    }
                    r19.close();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                r19 = aVarM7418a;
            }
        } catch (Throwable th3) {
            AbstractC6061a.m30570f();
            throw th3;
        }
    }
}
