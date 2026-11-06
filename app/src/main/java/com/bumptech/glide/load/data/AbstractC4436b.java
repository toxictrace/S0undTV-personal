package com.bumptech.glide.load.data;

import android.content.res.AssetManager;
import android.util.Log;
import com.bumptech.glide.EnumC4429j;
import java.io.IOException;
import p156R2.EnumC2248a;

/* JADX INFO: renamed from: com.bumptech.glide.load.data.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4436b implements InterfaceC4438d {

    /* JADX INFO: renamed from: n */
    private final String f20673n;

    /* JADX INFO: renamed from: o */
    private final AssetManager f20674o;

    /* JADX INFO: renamed from: p */
    private Object f20675p;

    public AbstractC4436b(AssetManager assetManager, String str) {
        this.f20674o = assetManager;
        this.f20673n = str;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC4438d
    /* JADX INFO: renamed from: b */
    public void mo10856b() {
        Object obj = this.f20675p;
        if (obj == null) {
            return;
        }
        try {
            mo23278c(obj);
        } catch (IOException unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    protected abstract void mo23278c(Object obj);

    @Override // com.bumptech.glide.load.data.InterfaceC4438d
    /* JADX INFO: renamed from: d */
    public EnumC2248a mo10857d() {
        return EnumC2248a.LOCAL;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC4438d
    /* JADX INFO: renamed from: e */
    public void mo10858e(EnumC4429j enumC4429j, InterfaceC4438d.a aVar) {
        try {
            Object objMo23279f = mo23279f(this.f20674o, this.f20673n);
            this.f20675p = objMo23279f;
            aVar.mo11393f(objMo23279f);
        } catch (IOException e9) {
            if (Log.isLoggable("AssetPathFetcher", 3)) {
                Log.d("AssetPathFetcher", "Failed to load data from asset manager", e9);
            }
            aVar.mo11392c(e9);
        }
    }

    /* JADX INFO: renamed from: f */
    protected abstract Object mo23279f(AssetManager assetManager, String str);

    @Override // com.bumptech.glide.load.data.InterfaceC4438d
    public void cancel() {
    }
}
