package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.SystemClock;
import android.provider.Settings;
import android.security.keystore.KeyGenParameterSpec;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.UnrecoverableEntryException;
import java.security.cert.CertificateException;
import java.util.Base64;
import java.util.Iterator;
import java.util.List;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class WD1 {
    public static final C0772Hk1 a = AbstractC9162y53.a();

    public static final O2 a() throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException, NoSuchProviderException, UnrecoverableEntryException, InvalidAlgorithmParameterException {
        SecretKey secretKeyC;
        Object nu1;
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        KeyStore.Entry entry = keyStore.getEntry("maya_applock_pepper_v1", null);
        KeyStore.SecretKeyEntry secretKeyEntry = entry instanceof KeyStore.SecretKeyEntry ? (KeyStore.SecretKeyEntry) entry : null;
        SecretKey secretKey = secretKeyEntry != null ? secretKeyEntry.getSecretKey() : null;
        if (secretKey == null) {
            if (Build.VERSION.SDK_INT >= 28) {
                try {
                    nu1 = c(true);
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                if (OU1.a(nu1) != null) {
                    nu1 = c(false);
                }
                secretKeyC = (SecretKey) nu1;
            } else {
                secretKeyC = c(false);
            }
            secretKey = secretKeyC;
        }
        return new O2(secretKey, 22);
    }

    public static long b(Context context) {
        Object nu1;
        try {
            nu1 = Long.valueOf(Settings.Global.getInt(context.getContentResolver(), "boot_count"));
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = -1L;
        }
        return ((Number) nu1).longValue();
    }

    public static final SecretKey c(boolean z) throws NoSuchAlgorithmException, NoSuchProviderException, InvalidAlgorithmParameterException {
        KeyGenParameterSpec.Builder builder = new KeyGenParameterSpec.Builder("maya_applock_pepper_v1", 4);
        if (z && Build.VERSION.SDK_INT >= 28) {
            builder.setIsStrongBoxBacked(true);
        }
        KeyGenerator keyGenerator = KeyGenerator.getInstance("HmacSHA256", "AndroidKeyStore");
        keyGenerator.init(builder.build());
        return keyGenerator.generateKey();
    }

    public static SharedPreferences d(Context context) {
        return C5303jh.b.m(context).a;
    }

    public static ED1 e(Context context) {
        Object nu1;
        Object next;
        String string = d(context).getString("pin_record", null);
        try {
            if (string == null) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(string);
            int i = jSONObject.getInt("v");
            byte[] bArrDecode = Base64.getDecoder().decode(jSONObject.getString("salt"));
            int i2 = jSONObject.getInt("it");
            byte[] bArrDecode2 = Base64.getDecoder().decode(jSONObject.getString("ver"));
            C0715Gw0 c0715Gw0 = CD1.P;
            String strOptString = jSONObject.optString("kind");
            c0715Gw0.getClass();
            Iterator it = CD1.T.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!AbstractC2894ag3.b(((CD1) next).O, strOptString));
            CD1 cd1 = (CD1) next;
            nu1 = new ED1(i, bArrDecode, i2, bArrDecode2, cd1 == null ? CD1.DIGITS : cd1, jSONObject.optInt("len"));
            if (i != 1 || bArrDecode.length != 16 || i2 < 100000 || bArrDecode2.length != 32) {
                nu1 = null;
            }
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        return (ED1) (nu1 instanceof NU1 ? null : nu1);
    }

    public static C3042bE1 f(Context context) {
        Object nu1;
        C3042bE1 c3042bE1;
        String string = d(context).getString("pin_waits", null);
        try {
            if (string == null) {
                c3042bE1 = new C3042bE1();
            } else {
                JSONObject jSONObject = new JSONObject(string);
                nu1 = new C3042bE1(jSONObject.optInt("f"), jSONObject.optLong("w"), jSONObject.optLong("sw"), jSONObject.optLong("se"), jSONObject.optLong("b"));
                Object c3042bE2 = new C3042bE1();
                if (nu1 instanceof NU1) {
                    nu1 = c3042bE2;
                }
                c3042bE1 = (C3042bE1) nu1;
            }
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        List list = AbstractC3309cE1.a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long jB = b(context);
        long j = c3042bE1.b;
        C3042bE1 c3042bE3 = (j <= 0 || (c3042bE1.e == jB && jElapsedRealtime >= c3042bE1.d)) ? c3042bE1 : new C3042bE1(c3042bE1.a, j, c3042bE1.c, jElapsedRealtime, jB);
        if (!c3042bE3.equals(c3042bE1)) {
            d(context).edit().putString("pin_waits", c3042bE3.a()).commit();
        }
        return c3042bE3;
    }
}
