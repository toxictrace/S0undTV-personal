package pl.droidsonroids.gif;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class GifIOException extends IOException {

    /* JADX INFO: renamed from: n */
    public final EnumC6928b f29969n;

    /* JADX INFO: renamed from: o */
    private final String f29970o;

    GifIOException(int i8, String str) {
        this.f29969n = EnumC6928b.m32944f(i8);
        this.f29970o = str;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        if (this.f29970o == null) {
            return this.f29969n.m32945i();
        }
        return this.f29969n.m32945i() + ": " + this.f29970o;
    }
}
