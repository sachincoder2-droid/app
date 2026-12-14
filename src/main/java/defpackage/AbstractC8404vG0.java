package defpackage;

import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: renamed from: vG0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8404vG0 {
    public static final byte[] a;
    public static final byte[] b;
    public static final byte[] c;

    static {
        Charset charset = SD.b;
        a = "maya-agentic-wrap".getBytes(charset);
        b = "llm-key:v1".getBytes(charset);
        c = "kid:v1".getBytes(charset);
    }

    public static byte[] a(byte[] bArr, byte[] bArr2, byte[] bArr3, int i) throws NoSuchAlgorithmException, InvalidKeyException {
        Mac mac = Mac.getInstance("HmacSHA256");
        if (bArr2.length == 0) {
            bArr2 = new byte[32];
        }
        mac.init(new SecretKeySpec(bArr2, "HmacSHA256"));
        mac.init(new SecretKeySpec(mac.doFinal(bArr), "HmacSHA256"));
        byte[] bArr4 = new byte[i];
        byte[] bArrDoFinal = new byte[0];
        int i2 = 1;
        int i3 = 0;
        while (i3 < i) {
            mac.update(bArrDoFinal);
            mac.update(bArr3);
            mac.update((byte) i2);
            bArrDoFinal = mac.doFinal();
            int iMin = Math.min(bArrDoFinal.length, i - i3);
            System.arraycopy(bArrDoFinal, 0, bArr4, i3, iMin);
            i3 += iMin;
            i2++;
        }
        return bArr4;
    }

    public static String b(String str) {
        Object nu1;
        try {
            nu1 = Base64.getDecoder().decode(AbstractC5868ln2.s0(str).toString());
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        byte[] bArr = (byte[]) nu1;
        return (bArr != null && bArr.length >= 5 && bArr[0] == 1) ? AbstractC0450Ei.D(AbstractC0450Ei.r(bArr, 1, 5), "", null, null, C0283Cs0.o0, 30) : "";
    }

    public static AbstractC8136uG0 c(String str, byte[] bArr) {
        Object nu1;
        Object nu2;
        int length = bArr.length;
        C7868tG0 c7868tG0 = C7868tG0.a;
        if (length != 32) {
            return c7868tG0;
        }
        try {
            nu1 = Base64.getDecoder().decode(AbstractC5868ln2.s0(str).toString());
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        byte[] bArr2 = (byte[]) nu1;
        C7332rG0 c7332rG0 = C7332rG0.b;
        if (bArr2 == null || bArr2.length == 0) {
            return c7332rG0;
        }
        if (bArr2[0] != 1) {
            return C7332rG0.c;
        }
        if (bArr2.length < 34) {
            return c7332rG0;
        }
        byte[] bArrR = AbstractC0450Ei.r(bArr2, 0, 5);
        byte[] bArrR2 = AbstractC0450Ei.r(bArrR, 1, 5);
        byte[] bArr3 = c;
        byte[] bArr4 = a;
        if (!MessageDigest.isEqual(bArrR2, a(bArr, bArr4, bArr3, 4))) {
            return c7868tG0;
        }
        try {
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(2, new SecretKeySpec(a(bArr, bArr4, b, 32), "AES"), new GCMParameterSpec(128, bArr2, 5, 12));
            cipher.updateAAD(bArrR);
            nu2 = new C7600sG0(new String(cipher.doFinal(bArr2, 17, bArr2.length - 17), SD.a));
        } catch (Throwable th2) {
            nu2 = new NU1(th2);
        }
        Object obj = c7332rG0;
        if (!(nu2 instanceof NU1)) {
            obj = nu2;
        }
        return (AbstractC8136uG0) obj;
    }
}
