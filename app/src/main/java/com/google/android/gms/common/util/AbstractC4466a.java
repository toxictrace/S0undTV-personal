package com.google.android.gms.common.util;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import p282e4.C5986e;

/* JADX INFO: renamed from: com.google.android.gms.common.util.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4466a {
    /* JADX INFO: renamed from: a */
    public static byte[] m23437a(Context context, String str) {
        MessageDigest messageDigestM23438b;
        PackageInfo packageInfoM30035d = C5986e.m30038a(context).m30035d(str, 64);
        Signature[] signatureArr = packageInfoM30035d.signatures;
        if (signatureArr == null || signatureArr.length != 1 || (messageDigestM23438b = m23438b("SHA1")) == null) {
            return null;
        }
        return messageDigestM23438b.digest(packageInfoM30035d.signatures[0].toByteArray());
    }

    /* JADX INFO: renamed from: b */
    public static MessageDigest m23438b(String str) {
        for (int i8 = 0; i8 < 2; i8++) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance(str);
                if (messageDigest != null) {
                    return messageDigest;
                }
            } catch (NoSuchAlgorithmException unused) {
            }
        }
        return null;
    }
}
