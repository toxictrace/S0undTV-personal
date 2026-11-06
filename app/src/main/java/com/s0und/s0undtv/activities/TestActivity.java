package com.s0und.s0undtv.activities;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.s0und.s0undtv.activities.TestActivity;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Enumeration;
import p102L2.AbstractC1541a;
import p115M6.AbstractC1617G;
import p256c.C4315a;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class TestActivity extends Activity {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.s0und.s0undtv.activities.TestActivity$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public class C5751a implements C4315a.b {
        C5751a() {
        }

        @Override // p256c.C4315a.b
        /* JADX INFO: renamed from: a */
        public void mo22643a(String str) {
            if (str.equals("exit")) {
                C4315a.m22632r();
                TestActivity.this.finish();
            }
            Log.d("TestActivity", "onTokenResult: " + str);
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m28831a(TestActivity testActivity) {
        String strM28832b = testActivity.m28832b();
        Log.d("TestActivity", "IP: " + strM28832b);
        C4315a.m22631q(strM28832b, 13378, "/assets/", testActivity.new C5751a());
    }

    /* JADX INFO: renamed from: b */
    private String m28832b() {
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                while (inetAddresses.hasMoreElements()) {
                    InetAddress inetAddressNextElement = inetAddresses.nextElement();
                    if (!inetAddressNextElement.isLoopbackAddress() && (inetAddressNextElement instanceof Inet4Address)) {
                        return inetAddressNextElement.getHostAddress();
                    }
                }
            }
            return null;
        } catch (SocketException e9) {
            e9.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    private void m28833c() {
        AbstractC1541a.m7235a(new AbstractC1541a.c() { // from class: v6.P0
            @Override // p102L2.AbstractC1541a.c
            /* JADX INFO: renamed from: a */
            public final void mo96a() {
                TestActivity.m28831a(this.f32698a);
            }
        });
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(AbstractC1617G.m7609d(context));
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().requestFeature(12);
        m28833c();
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        C4315a.m22632r();
    }
}
