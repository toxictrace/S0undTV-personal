package p162S;

import android.content.ClipData;
import android.content.ClipDescription;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.ResultReceiver;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;
import p126O.AbstractC1765c;
import p126O.AbstractC1770h;
import p135P.AbstractC1883a0;
import p135P.C1891d;

/* JADX INFO: renamed from: S.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2310e {

    /* JADX INFO: renamed from: S.e$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends InputConnectionWrapper {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ c f9679a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InputConnection inputConnection, boolean z8, c cVar) {
            super(inputConnection, z8);
            this.f9679a = cVar;
        }

        @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
        public boolean commitContent(InputContentInfo inputContentInfo, int i8, Bundle bundle) {
            if (this.f9679a.mo10778a(C2311f.m10784f(inputContentInfo), i8, bundle)) {
                return true;
            }
            return super.commitContent(inputContentInfo, i8, bundle);
        }
    }

    /* JADX INFO: renamed from: S.e$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b extends InputConnectionWrapper {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ c f9680a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(InputConnection inputConnection, boolean z8, c cVar) {
            super(inputConnection, z8);
            this.f9680a = cVar;
        }

        @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
        public boolean performPrivateCommand(String str, Bundle bundle) {
            if (AbstractC2310e.m10783e(str, bundle, this.f9680a)) {
                return true;
            }
            return super.performPrivateCommand(str, bundle);
        }
    }

    /* JADX INFO: renamed from: S.e$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface c {
        /* JADX INFO: renamed from: a */
        boolean mo10778a(C2311f c2311f, int i8, Bundle bundle);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m10779a(View view, C2311f c2311f, int i8, Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 25 && (i8 & 1) != 0) {
            try {
                c2311f.m10788d();
                Parcelable parcelable = (Parcelable) c2311f.m10789e();
                bundle = bundle == null ? new Bundle() : new Bundle(bundle);
                bundle.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", parcelable);
            } catch (Exception e9) {
                Log.w("InputConnectionCompat", "Can't insert content from IME; requestPermission() failed", e9);
                return false;
            }
        }
        return AbstractC1883a0.m8977T(view, new C1891d.a(new ClipData(c2311f.m10786b(), new ClipData.Item(c2311f.m10785a())), 2).m9111d(c2311f.m10787c()).m9109b(bundle).m9108a()) == null;
    }

    /* JADX INFO: renamed from: b */
    private static c m10780b(final View view) {
        AbstractC1770h.m8443g(view);
        return new c() { // from class: S.d
            @Override // p162S.AbstractC2310e.c
            /* JADX INFO: renamed from: a */
            public final boolean mo10778a(C2311f c2311f, int i8, Bundle bundle) {
                return AbstractC2310e.m10779a(view, c2311f, i8, bundle);
            }
        };
    }

    /* JADX INFO: renamed from: c */
    public static InputConnection m10781c(View view, InputConnection inputConnection, EditorInfo editorInfo) {
        return m10782d(inputConnection, editorInfo, m10780b(view));
    }

    /* JADX INFO: renamed from: d */
    public static InputConnection m10782d(InputConnection inputConnection, EditorInfo editorInfo, c cVar) {
        AbstractC1765c.m8433d(inputConnection, "inputConnection must be non-null");
        AbstractC1765c.m8433d(editorInfo, "editorInfo must be non-null");
        AbstractC1765c.m8433d(cVar, "onCommitContentListener must be non-null");
        if (Build.VERSION.SDK_INT >= 25) {
            return new a(inputConnection, false, cVar);
        }
        return AbstractC2308c.m10769a(editorInfo).length == 0 ? inputConnection : new b(inputConnection, false, cVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX INFO: renamed from: e */
    static boolean m10783e(String str, Bundle bundle, c cVar) throws Throwable {
        boolean z8;
        ResultReceiver resultReceiver;
        boolean zMo10778a;
        ?? r8 = 0;
        r8 = 0;
        if (bundle == null) {
            return false;
        }
        if (TextUtils.equals("androidx.core.view.inputmethod.InputConnectionCompat.COMMIT_CONTENT", str)) {
            z8 = false;
        } else {
            if (!TextUtils.equals("android.support.v13.view.inputmethod.InputConnectionCompat.COMMIT_CONTENT", str)) {
                return false;
            }
            z8 = true;
        }
        try {
            ResultReceiver resultReceiver2 = (ResultReceiver) bundle.getParcelable(z8 ? "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_RESULT_RECEIVER" : "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_RESULT_RECEIVER");
            try {
                Uri uri = (Uri) bundle.getParcelable(z8 ? "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_URI" : "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_URI");
                ClipDescription clipDescription = (ClipDescription) bundle.getParcelable(z8 ? "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_DESCRIPTION" : "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_DESCRIPTION");
                Uri uri2 = (Uri) bundle.getParcelable(z8 ? "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_LINK_URI" : "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_LINK_URI");
                int i8 = bundle.getInt(z8 ? "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_FLAGS" : "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_FLAGS");
                Bundle bundle2 = (Bundle) bundle.getParcelable(z8 ? "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_OPTS" : "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_OPTS");
                if (uri != null && clipDescription != null) {
                    zMo10778a = cVar.mo10778a(new C2311f(uri, clipDescription, uri2), i8, bundle2);
                }
                if (resultReceiver2 != 0) {
                    r8 = zMo10778a;
                    resultReceiver2.send(r8, null);
                }
                r8 = zMo10778a;
                return r8;
            } catch (Throwable th) {
                th = th;
                resultReceiver = resultReceiver2;
                if (resultReceiver != null) {
                    resultReceiver.send(0, null);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            resultReceiver = null;
        }
    }
}
