package p306g8;

import android.util.Log;
import java.util.logging.Level;
import p296f8.InterfaceC6141g;

/* JADX INFO: renamed from: g8.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C6247c implements InterfaceC6141g {

    /* JADX INFO: renamed from: a */
    private final String f27886a;

    public C6247c(String str) {
        this.f27886a = str;
    }

    /* JADX INFO: renamed from: c */
    private int m31022c(Level level) {
        int iIntValue = level.intValue();
        if (iIntValue < 800) {
            return iIntValue < 500 ? 2 : 3;
        }
        if (iIntValue < 900) {
            return 4;
        }
        return iIntValue < 1000 ? 5 : 6;
    }

    @Override // p296f8.InterfaceC6141g
    /* JADX INFO: renamed from: a */
    public void mo30738a(Level level, String str) {
        if (level != Level.OFF) {
            Log.println(m31022c(level), this.f27886a, str);
        }
    }

    @Override // p296f8.InterfaceC6141g
    /* JADX INFO: renamed from: b */
    public void mo30739b(Level level, String str, Throwable th) {
        if (level != Level.OFF) {
            Log.println(m31022c(level), this.f27886a, str + "\n" + Log.getStackTraceString(th));
        }
    }
}
