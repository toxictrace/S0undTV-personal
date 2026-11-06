package p193V3;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import p239a4.AbstractC3261n;

/* JADX INFO: renamed from: V3.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C2604a {

    /* JADX INFO: renamed from: c */
    private static final Lock f11046c = new ReentrantLock();

    /* JADX INFO: renamed from: d */
    private static C2604a f11047d;

    /* JADX INFO: renamed from: a */
    private final Lock f11048a = new ReentrantLock();

    /* JADX INFO: renamed from: b */
    private final SharedPreferences f11049b;

    C2604a(Context context) {
        this.f11049b = context.getSharedPreferences("com.google.android.gms.signin", 0);
    }

    /* JADX INFO: renamed from: a */
    public static C2604a m12296a(Context context) {
        AbstractC3261n.m14643j(context);
        f11046c.lock();
        try {
            if (f11047d == null) {
                f11047d = new C2604a(context.getApplicationContext());
            }
            return f11047d;
        } finally {
            f11046c.unlock();
        }
    }

    /* JADX INFO: renamed from: d */
    private static final String m12297d(String str, String str2) {
        return str + ":" + str2;
    }

    /* JADX INFO: renamed from: b */
    public GoogleSignInAccount m12298b() {
        String strM12299c;
        String strM12299c2 = m12299c("defaultGoogleSignInAccount");
        if (!TextUtils.isEmpty(strM12299c2) && (strM12299c = m12299c(m12297d("googleSignInAccount", strM12299c2))) != null) {
            try {
                return GoogleSignInAccount.m23419x(strM12299c);
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    protected final String m12299c(String str) {
        this.f11048a.lock();
        try {
            return this.f11049b.getString(str, null);
        } finally {
            this.f11048a.unlock();
        }
    }
}
