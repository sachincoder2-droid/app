package defpackage;

import android.os.Build;
import android.util.Pair;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class AZ {
    public static final KA a;

    static {
        ArrayList arrayList = new ArrayList();
        String str = Build.BRAND;
        if (("HUAWEI".equalsIgnoreCase(str) && "SNE-LX1".equalsIgnoreCase(Build.MODEL)) || ("HONOR".equalsIgnoreCase(str) && "STK-LX1".equalsIgnoreCase(Build.MODEL))) {
            arrayList.add(new C0923Iw0());
        } else {
            String str2 = Build.FINGERPRINT;
            if (!str2.startsWith("generic") && !str2.startsWith("unknown")) {
                String str3 = Build.MODEL;
                if (!str3.contains("google_sdk") && !str3.contains("Emulator") && !str3.contains("Cuttlefish") && !str3.contains("Android SDK built for x86") && !Build.MANUFACTURER.contains("Genymotion") && ((!str.startsWith("generic") || !Build.DEVICE.startsWith("generic")) && !Build.PRODUCT.equals("google_sdk"))) {
                    Build.HARDWARE.contains("ranchu");
                }
            }
        }
        arrayList.add(new C0273Cp2());
        HashSet hashSet = C6772pA.a;
        Locale locale = Locale.US;
        String upperCase = str.toUpperCase(locale);
        String str4 = Build.MODEL;
        if (C6772pA.a.contains(Pair.create(upperCase, str4.toUpperCase(locale)))) {
            arrayList.add(new C6772pA());
        }
        if (JR0.a.contains(str4.toUpperCase(locale))) {
            arrayList.add(new JR0());
        }
        if (TH0.a.contains(str4.toUpperCase(locale))) {
            arrayList.add(new TH0());
        }
        HashSet hashSet2 = C1974Sz0.a;
        if ("Samsung".equalsIgnoreCase(str) && C1974Sz0.a.contains(Build.DEVICE.toUpperCase(locale))) {
            arrayList.add(new C1974Sz0());
        }
        a = new KA(arrayList);
    }
}
