package com.bumptech.glide;

import android.content.Context;
import android.util.Log;
import com.bumptech.glide.integration.webp.C4427b;
import com.s0und.s0undtv.utils.MyAppGlideModule;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class GeneratedAppGlideModuleImpl extends GeneratedAppGlideModule {

    /* JADX INFO: renamed from: a */
    private final MyAppGlideModule f20538a = new MyAppGlideModule();

    public GeneratedAppGlideModuleImpl(Context context) {
        if (Log.isLoggable("Glide", 3)) {
            Log.d("Glide", "Discovered AppGlideModule from annotation: com.s0und.s0undtv.utils.MyAppGlideModule");
            Log.d("Glide", "Discovered LibraryGlideModule from annotation: com.bumptech.glide.integration.webp.WebpGlideLibraryModule");
        }
    }

    @Override // p311h3.AbstractC6259c
    /* JADX INFO: renamed from: a */
    public void mo23157a(Context context, ComponentCallbacks2C4420d componentCallbacks2C4420d, C4431l c4431l) {
        new C4427b().mo23157a(context, componentCallbacks2C4420d, c4431l);
        this.f20538a.mo23157a(context, componentCallbacks2C4420d, c4431l);
    }

    @Override // p311h3.AbstractC6257a
    /* JADX INFO: renamed from: b */
    public void mo23158b(Context context, C4421e c4421e) {
        this.f20538a.mo23158b(context, c4421e);
    }

    @Override // p311h3.AbstractC6257a
    /* JADX INFO: renamed from: c */
    public boolean mo23159c() {
        return this.f20538a.mo23159c();
    }

    @Override // com.bumptech.glide.GeneratedAppGlideModule
    /* JADX INFO: renamed from: d */
    public Set mo23155d() {
        return Collections.EMPTY_SET;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.bumptech.glide.GeneratedAppGlideModule
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public C4417a mo23156e() {
        return new C4417a();
    }
}
