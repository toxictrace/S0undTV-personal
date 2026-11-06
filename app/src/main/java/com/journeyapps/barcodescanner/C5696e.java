package com.journeyapps.barcodescanner;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import com.journeyapps.barcodescanner.C5696e;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p018C.AbstractC0212a;
import p027D.AbstractC0274b;
import p141P5.EnumC1991r;
import p186U5.AbstractC2563n;
import p186U5.C2554e;
import p186U5.C2557h;
import p415s6.C7252c;
import p415s6.InterfaceC7250a;

/* JADX INFO: renamed from: com.journeyapps.barcodescanner.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C5696e {

    /* JADX INFO: renamed from: o */
    private static final String f24795o = "e";

    /* JADX INFO: renamed from: p */
    private static int f24796p = 250;

    /* JADX INFO: renamed from: a */
    private Activity f24797a;

    /* JADX INFO: renamed from: b */
    private DecoratedBarcodeView f24798b;

    /* JADX INFO: renamed from: h */
    private C2557h f24804h;

    /* JADX INFO: renamed from: i */
    private C2554e f24805i;

    /* JADX INFO: renamed from: j */
    private Handler f24806j;

    /* JADX INFO: renamed from: m */
    private final AbstractC5692a.f f24809m;

    /* JADX INFO: renamed from: n */
    private boolean f24810n;

    /* JADX INFO: renamed from: c */
    private int f24799c = -1;

    /* JADX INFO: renamed from: d */
    private boolean f24800d = false;

    /* JADX INFO: renamed from: e */
    private boolean f24801e = true;

    /* JADX INFO: renamed from: f */
    private String f24802f = "";

    /* JADX INFO: renamed from: g */
    private boolean f24803g = false;

    /* JADX INFO: renamed from: k */
    private boolean f24807k = false;

    /* JADX INFO: renamed from: l */
    private InterfaceC7250a f24808l = new a();

    public C5696e(Activity activity, DecoratedBarcodeView decoratedBarcodeView) {
        b bVar = new b();
        this.f24809m = bVar;
        this.f24810n = false;
        this.f24797a = activity;
        this.f24798b = decoratedBarcodeView;
        decoratedBarcodeView.getBarcodeView().m28390i(bVar);
        this.f24806j = new Handler();
        this.f24804h = new C2557h(activity, new Runnable() { // from class: s6.d
            @Override // java.lang.Runnable
            public final void run() {
                C5696e.m28405c(this.f31407n);
            }
        });
        this.f24805i = new C2554e(activity);
    }

    /* JADX INFO: renamed from: A */
    private void m28402A() {
        Intent intent = new Intent("com.google.zxing.client.android.SCAN");
        intent.putExtra("MISSING_CAMERA_PERMISSION", true);
        this.f24797a.setResult(0, intent);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m28405c(C5696e c5696e) {
        c5696e.getClass();
        Log.d(f24795o, "Finishing due to inactivity");
        c5696e.m28413n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public void m28413n() {
        this.f24797a.finish();
    }

    /* JADX INFO: renamed from: o */
    private String m28414o(C7252c c7252c) {
        if (!this.f24800d) {
            return null;
        }
        Bitmap bitmapM34043b = c7252c.m34043b();
        try {
            File fileCreateTempFile = File.createTempFile("barcodeimage", ".jpg", this.f24797a.getCacheDir());
            FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
            bitmapM34043b.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
            fileOutputStream.close();
            return fileCreateTempFile.getAbsolutePath();
        } catch (IOException e9) {
            Log.w(f24795o, "Unable to create temporary file and store bitmap! " + e9);
            return null;
        }
    }

    /* JADX INFO: renamed from: w */
    private void m28415w() {
        if (AbstractC0274b.m1178a(this.f24797a, "android.permission.CAMERA") == 0) {
            this.f24798b.m28360g();
        } else {
            if (this.f24810n) {
                return;
            }
            AbstractC0212a.m763o(this.f24797a, new String[]{"android.permission.CAMERA"}, f24796p);
            this.f24810n = true;
        }
    }

    /* JADX INFO: renamed from: x */
    public static Intent m28416x(C7252c c7252c, String str) {
        Intent intent = new Intent("com.google.zxing.client.android.SCAN");
        intent.addFlags(524288);
        intent.putExtra("SCAN_RESULT", c7252c.toString());
        intent.putExtra("SCAN_RESULT_FORMAT", c7252c.m34042a().toString());
        byte[] bArrM34044c = c7252c.m34044c();
        if (bArrM34044c != null && bArrM34044c.length > 0) {
            intent.putExtra("SCAN_RESULT_BYTES", bArrM34044c);
        }
        Map mapM34045d = c7252c.m34045d();
        if (mapM34045d != null) {
            EnumC1991r enumC1991r = EnumC1991r.UPC_EAN_EXTENSION;
            if (mapM34045d.containsKey(enumC1991r)) {
                intent.putExtra("SCAN_RESULT_UPC_EAN_EXTENSION", mapM34045d.get(enumC1991r).toString());
            }
            Number number = (Number) mapM34045d.get(EnumC1991r.ORIENTATION);
            if (number != null) {
                intent.putExtra("SCAN_RESULT_ORIENTATION", number.intValue());
            }
            String str2 = (String) mapM34045d.get(EnumC1991r.ERROR_CORRECTION_LEVEL);
            if (str2 != null) {
                intent.putExtra("SCAN_RESULT_ERROR_CORRECTION_LEVEL", str2);
            }
            Iterable iterable = (Iterable) mapM34045d.get(EnumC1991r.BYTE_SEGMENTS);
            if (iterable != null) {
                Iterator it = iterable.iterator();
                int i8 = 0;
                while (it.hasNext()) {
                    intent.putExtra("SCAN_RESULT_BYTE_SEGMENTS_" + i8, (byte[]) it.next());
                    i8++;
                }
            }
        }
        if (str != null) {
            intent.putExtra("SCAN_RESULT_IMAGE_PATH", str);
        }
        return intent;
    }

    /* JADX INFO: renamed from: B */
    public void m28417B(boolean z8, String str) {
        this.f24801e = z8;
        if (str == null) {
            str = "";
        }
        this.f24802f = str;
    }

    /* JADX INFO: renamed from: k */
    protected void m28418k() {
        if (this.f24798b.getBarcodeView().m28396s()) {
            m28413n();
        } else {
            this.f24807k = true;
        }
        this.f24798b.m28358e();
        this.f24804h.m12152d();
    }

    /* JADX INFO: renamed from: l */
    public void m28419l() {
        this.f24798b.m28356b(this.f24808l);
    }

    /* JADX INFO: renamed from: m */
    protected void m28420m(String str) {
        if (this.f24797a.isFinishing() || this.f24803g || this.f24807k) {
            return;
        }
        if (str.isEmpty()) {
            str = this.f24797a.getString(AbstractC2563n.f10896c);
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(this.f24797a);
        builder.setTitle(this.f24797a.getString(AbstractC2563n.f10894a));
        builder.setMessage(str);
        builder.setPositiveButton(AbstractC2563n.f10895b, new DialogInterface.OnClickListener() { // from class: s6.e
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i8) {
                this.f31408n.m28413n();
            }
        });
        builder.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: s6.f
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                this.f31409n.m28413n();
            }
        });
        builder.show();
    }

    /* JADX INFO: renamed from: p */
    public void m28421p(Intent intent, Bundle bundle) {
        this.f24797a.getWindow().addFlags(128);
        if (bundle != null) {
            this.f24799c = bundle.getInt("SAVED_ORIENTATION_LOCK", -1);
        }
        if (intent != null) {
            if (intent.getBooleanExtra("SCAN_ORIENTATION_LOCKED", true)) {
                m28422q();
            }
            if ("com.google.zxing.client.android.SCAN".equals(intent.getAction())) {
                this.f24798b.m28357d(intent);
            }
            if (!intent.getBooleanExtra("BEEP_ENABLED", true)) {
                this.f24805i.m12141e(false);
            }
            if (intent.hasExtra("SHOW_MISSING_CAMERA_PERMISSION_DIALOG")) {
                m28417B(intent.getBooleanExtra("SHOW_MISSING_CAMERA_PERMISSION_DIALOG", true), intent.getStringExtra("MISSING_CAMERA_PERMISSION_DIALOG_MESSAGE"));
            }
            if (intent.hasExtra("TIMEOUT")) {
                this.f24806j.postDelayed(new Runnable() { // from class: com.journeyapps.barcodescanner.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f24792n.m28429z();
                    }
                }, intent.getLongExtra("TIMEOUT", 0L));
            }
            if (intent.getBooleanExtra("BARCODE_IMAGE_ENABLED", false)) {
                this.f24800d = true;
            }
        }
    }

    /* JADX INFO: renamed from: q */
    protected void m28422q() {
        if (this.f24799c == -1) {
            int rotation = this.f24797a.getWindowManager().getDefaultDisplay().getRotation();
            int i8 = this.f24797a.getResources().getConfiguration().orientation;
            int i9 = 0;
            if (i8 == 2) {
                if (rotation != 0 && rotation != 1) {
                    i9 = 8;
                }
            } else if (i8 == 1) {
                i9 = (rotation == 0 || rotation == 3) ? 1 : 9;
            }
            this.f24799c = i9;
        }
        this.f24797a.setRequestedOrientation(this.f24799c);
    }

    /* JADX INFO: renamed from: r */
    public void m28423r() {
        this.f24803g = true;
        this.f24804h.m12152d();
        this.f24806j.removeCallbacksAndMessages(null);
    }

    /* JADX INFO: renamed from: s */
    public void m28424s() {
        this.f24804h.m12152d();
        this.f24798b.m28359f();
    }

    /* JADX INFO: renamed from: t */
    public void m28425t(int i8, String[] strArr, int[] iArr) {
        if (i8 == f24796p) {
            if (iArr.length > 0 && iArr[0] == 0) {
                this.f24798b.m28360g();
                return;
            }
            m28402A();
            if (this.f24801e) {
                m28420m(this.f24802f);
            } else {
                m28418k();
            }
        }
    }

    /* JADX INFO: renamed from: u */
    public void m28426u() {
        m28415w();
        this.f24804h.m12153h();
    }

    /* JADX INFO: renamed from: v */
    public void m28427v(Bundle bundle) {
        bundle.putInt("SAVED_ORIENTATION_LOCK", this.f24799c);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: y */
    public void m28428y(C7252c c7252c) {
        this.f24797a.setResult(-1, m28416x(c7252c, m28414o(c7252c)));
        m28418k();
    }

    /* JADX INFO: renamed from: z */
    protected void m28429z() {
        Intent intent = new Intent("com.google.zxing.client.android.SCAN");
        intent.putExtra("TIMEOUT", true);
        this.f24797a.setResult(0, intent);
        m28418k();
    }

    /* JADX INFO: renamed from: com.journeyapps.barcodescanner.e$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b implements AbstractC5692a.f {
        b() {
        }

        @Override // com.journeyapps.barcodescanner.AbstractC5692a.f
        /* JADX INFO: renamed from: b */
        public void mo28368b(Exception exc) {
            C5696e c5696e = C5696e.this;
            c5696e.m28420m(c5696e.f24797a.getString(AbstractC2563n.f10896c));
        }

        @Override // com.journeyapps.barcodescanner.AbstractC5692a.f
        /* JADX INFO: renamed from: d */
        public void mo28370d() {
            if (C5696e.this.f24807k) {
                Log.d(C5696e.f24795o, "Camera closed; finishing activity");
                C5696e.this.m28413n();
            }
        }

        @Override // com.journeyapps.barcodescanner.AbstractC5692a.f
        /* JADX INFO: renamed from: a */
        public void mo28367a() {
        }

        @Override // com.journeyapps.barcodescanner.AbstractC5692a.f
        /* JADX INFO: renamed from: c */
        public void mo28369c() {
        }

        @Override // com.journeyapps.barcodescanner.AbstractC5692a.f
        /* JADX INFO: renamed from: e */
        public void mo28371e() {
        }
    }

    /* JADX INFO: renamed from: com.journeyapps.barcodescanner.e$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements InterfaceC7250a {
        a() {
        }

        @Override // p415s6.InterfaceC7250a
        /* JADX INFO: renamed from: a */
        public void mo28363a(final C7252c c7252c) {
            C5696e.this.f24798b.m28358e();
            C5696e.this.f24805i.m12140d();
            C5696e.this.f24806j.post(new Runnable() { // from class: com.journeyapps.barcodescanner.d
                @Override // java.lang.Runnable
                public final void run() {
                    C5696e.this.m28428y(c7252c);
                }
            });
        }

        @Override // p415s6.InterfaceC7250a
        /* JADX INFO: renamed from: b */
        public void mo28364b(List list) {
        }
    }
}
