package com.bumptech.glide.load.data;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.util.Log;
import com.bumptech.glide.EnumC4429j;
import java.io.FileNotFoundException;
import java.io.IOException;
import p156R2.EnumC2248a;
import p165S2.AbstractC2327c;

/* JADX INFO: renamed from: com.bumptech.glide.load.data.l */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4446l implements InterfaceC4438d {

    /* JADX INFO: renamed from: n */
    protected final boolean f20697n;

    /* JADX INFO: renamed from: o */
    private final Uri f20698o;

    /* JADX INFO: renamed from: p */
    private final ContentResolver f20699p;

    /* JADX INFO: renamed from: q */
    private Object f20700q;

    AbstractC4446l(ContentResolver contentResolver, Uri uri, boolean z8) {
        this.f20699p = contentResolver;
        this.f20698o = uri;
        this.f20697n = z8;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC4438d
    /* JADX INFO: renamed from: b */
    public void mo10856b() {
        Object obj = this.f20700q;
        if (obj != null) {
            try {
                mo23274c(obj);
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: c */
    protected abstract void mo23274c(Object obj);

    @Override // com.bumptech.glide.load.data.InterfaceC4438d
    /* JADX INFO: renamed from: d */
    public EnumC2248a mo10857d() {
        return EnumC2248a.LOCAL;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC4438d
    /* JADX INFO: renamed from: e */
    public final void mo10858e(EnumC4429j enumC4429j, InterfaceC4438d.a aVar) {
        try {
            Object objMo23275f = mo23275f(this.f20698o, this.f20699p);
            this.f20700q = objMo23275f;
            aVar.mo11393f(objMo23275f);
        } catch (FileNotFoundException e9) {
            if (Log.isLoggable("LocalUriFetcher", 3)) {
                Log.d("LocalUriFetcher", "Failed to open Uri", e9);
            }
            aVar.mo11392c(e9);
        }
    }

    /* JADX INFO: renamed from: f */
    protected abstract Object mo23275f(Uri uri, ContentResolver contentResolver);

    /* JADX INFO: renamed from: g */
    protected AssetFileDescriptor m23299g(Uri uri) {
        return (this.f20697n && AbstractC2327c.m10846d(uri) && AbstractC2327c.m10845c()) ? AbstractC2327c.m10850h(uri, this.f20699p) : this.f20699p.openAssetFileDescriptor(uri, "r");
    }

    @Override // com.bumptech.glide.load.data.InterfaceC4438d
    public void cancel() {
    }
}
