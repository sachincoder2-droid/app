package defpackage;

import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.Signature;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class YM0 {
    public static final SecureRandom a = new SecureRandom();

    public static String a() {
        byte[] bArr = new byte[32];
        a.nextBytes(bArr);
        return Base64.getEncoder().withoutPadding().encodeToString(bArr);
    }

    public static byte[] b(String str, String str2, List list) {
        Object nu1;
        Object nu2;
        Object nu3;
        if (str.length() == 0 || str2.length() == 0 || list.isEmpty()) {
            return null;
        }
        try {
            nu1 = Base64.getDecoder().decode(str);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        byte[] bArr = (byte[]) nu1;
        if (bArr == null) {
            return null;
        }
        try {
            nu2 = Base64.getDecoder().decode(str2);
        } catch (Throwable th2) {
            nu2 = new NU1(th2);
        }
        if (nu2 instanceof NU1) {
            nu2 = null;
        }
        byte[] bArr2 = (byte[]) nu2;
        if (bArr2 == null || bArr.length == 0 || bArr2.length == 0) {
            return null;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            byte[] bArr3 = (byte[]) it.next();
            if (bArr3.length != 0) {
                try {
                    PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("EC").generatePublic(new X509EncodedKeySpec(bArr3));
                    Signature signature = Signature.getInstance("SHA256withECDSA");
                    signature.initVerify(publicKeyGeneratePublic);
                    signature.update(bArr);
                    nu3 = Boolean.valueOf(signature.verify(bArr2));
                } catch (Throwable th3) {
                    nu3 = new NU1(th3);
                }
                Object obj = Boolean.FALSE;
                if (nu3 instanceof NU1) {
                    nu3 = obj;
                }
                if (((Boolean) nu3).booleanValue()) {
                    return bArr;
                }
            }
        }
        return null;
    }
}
