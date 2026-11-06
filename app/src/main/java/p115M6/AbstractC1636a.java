package p115M6;

import android.util.Base64;
import android.util.Log;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: renamed from: M6.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1636a {

    /* JADX INFO: renamed from: a */
    private static String f7023a = "1c1VNaDZCdgOHJVSlJQSms==";

    /* JADX INFO: renamed from: b */
    private static String f7024b = "WcnBXM0szVwYjdHZUhDY0x==";

    /* JADX INFO: renamed from: a */
    public static String m7698a(String str) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            IvParameterSpec ivParameterSpec = new IvParameterSpec(new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0});
            SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("PBKDF2withHmacSHA1");
            StringBuilder sb = new StringBuilder();
            sb.append(f7024b.substring(11, 22));
            sb.append(f7024b.substring(0, 11));
            String str2 = f7024b;
            sb.append(str2.substring(str2.length() - 2));
            char[] charArray = new String(Base64.decode(sb.toString(), 0)).toCharArray();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(f7023a.substring(11, 22));
            sb2.append(f7023a.substring(0, 11));
            String str3 = f7023a;
            sb2.append(str3.substring(str3.length() - 2));
            SecretKeySpec secretKeySpec = new SecretKeySpec(secretKeyFactory.generateSecret(new PBEKeySpec(charArray, new String(Base64.decode(sb2.toString(), 0)).getBytes(), 65536, 256)).getEncoded(), "AES");
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5PADDING");
            cipher.init(2, secretKeySpec, ivParameterSpec);
            Log.wtf("GetHLSBackgroundKT", "Decode done: " + (System.currentTimeMillis() - jCurrentTimeMillis));
            return new String(cipher.doFinal(Base64.decode(str, 0)));
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
            return null;
        }
    }
}
