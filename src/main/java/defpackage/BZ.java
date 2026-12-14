package defpackage;

import android.os.Build;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class BZ {
    public static final KA a;

    /* JADX WARN: Code duplicated, block: B:106:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:139:0x023a  */
    /* JADX WARN: Code duplicated, block: B:143:0x0256  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:65:0x0117  */
    /* JADX WARN: Code duplicated, block: B:68:0x012f  */
    static {
        String str;
        String str2;
        HashSet hashSet;
        String str3;
        Locale locale;
        ArrayList arrayList = new ArrayList();
        List list = C5285jd1.a;
        String str4 = Build.BRAND;
        if (("Nokia".equalsIgnoreCase(str4) && "Nokia 1".equalsIgnoreCase(Build.MODEL)) || (("motorola".equalsIgnoreCase(str4) && "moto c".equalsIgnoreCase(Build.MODEL)) || (("infinix".equalsIgnoreCase(str4) && "infinix x650".equalsIgnoreCase(Build.MODEL)) || (("LGE".equalsIgnoreCase(str4) && "LG-X230".equalsIgnoreCase(Build.MODEL)) || (("Huawei".equalsIgnoreCase(str4) && "mha-l29".equalsIgnoreCase(Build.MODEL)) || (("Redmi".equalsIgnoreCase(str4) && "Redmi Note 8 Pro".equalsIgnoreCase(Build.MODEL)) || ("positivo".equalsIgnoreCase(str4) && "twist 2 pro".equalsIgnoreCase(Build.MODEL)))))))) {
            arrayList.add(new C5285jd1());
        } else {
            if (C5285jd1.a.contains(Build.MODEL.toLowerCase(Locale.US))) {
                arrayList.add(new C5285jd1());
            }
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 31) {
            if (C0726Gz.b.contains(Build.SOC_MODEL.toLowerCase())) {
                arrayList.add(new C0726Gz());
            }
            if (JT1.c() || JT1.d() || (("Vivo".equalsIgnoreCase(str4) && "vivo 1820".equalsIgnoreCase(Build.MODEL)) || JT1.e())) {
                arrayList.add(new JT1());
            }
            List list2 = C8628w60.a;
            str = Build.MODEL;
            if (C8628w60.a.contains(str.toUpperCase())) {
                arrayList.add(new C8628w60());
            }
            if ("positivo".equalsIgnoreCase(str4) && "twist 2 pro".equalsIgnoreCase(str)) {
                arrayList.add(new C4409gL2());
            }
            if (("Samsung".equalsIgnoreCase(str4) && "SM-J400G".equalsIgnoreCase(str)) || C3550d80.d() || C3550d80.c()) {
                arrayList.add(new C3550d80());
            }
            if (("positivo".equalsIgnoreCase(str4) && "twist 2 pro".equalsIgnoreCase(str)) || ("itel".equalsIgnoreCase(str4) && "itel w6004".equalsIgnoreCase(str))) {
                arrayList.add(new C0120Bd1());
            }
            if ("Sony".equalsIgnoreCase(str4) && "G3125".equalsIgnoreCase(str)) {
                arrayList.add(new C6653oj());
            }
            if ("Samsung".equalsIgnoreCase(str4) && i < 29) {
                arrayList.add(new C6015mL2());
            }
            if (i < 34) {
                arrayList.add(new C0780Hm1());
            }
            str2 = Build.MANUFACTURER;
            if (("HUAWEI".equalsIgnoreCase(str2) && "HUAWEI ALE-L04".equalsIgnoreCase(str)) || (("Samsung".equalsIgnoreCase(str2) && "sm-j320f".equalsIgnoreCase(str)) || (("Samsung".equalsIgnoreCase(str2) && "sm-j700f".equalsIgnoreCase(str)) || (("Samsung".equalsIgnoreCase(str2) && "sm-j111f".equalsIgnoreCase(str)) || (("OPPO".equalsIgnoreCase(str2) && "A37F".equalsIgnoreCase(str)) || ("Samsung".equalsIgnoreCase(str2) && "sm-j510fn".equalsIgnoreCase(str))))))) {
                arrayList.add(new PK1());
            }
            HashSet hashSet2 = JK1.a;
            if ("Huawei".equalsIgnoreCase(str2)) {
                hashSet = JK1.a;
                str3 = Build.DEVICE;
                locale = Locale.US;
                if (hashSet.contains(str3.toUpperCase(locale)) || JK1.b.contains(str.toUpperCase(locale))) {
                    arrayList.add(new JK1());
                }
            }
            if ("Xiaomi".equalsIgnoreCase(str4) && "Redmi 6A".equalsIgnoreCase(str)) {
                arrayList.add(new C1078Kj());
            }
            if (("blu".equalsIgnoreCase(str4) && "studio x10".equalsIgnoreCase(str)) || (("itel".equalsIgnoreCase(str4) && "itel w6004".equalsIgnoreCase(str)) || (("vivo".equalsIgnoreCase(str4) && "vivo 1805".equalsIgnoreCase(str)) || ("positivo".equalsIgnoreCase(str4) && "twist 2 pro".equalsIgnoreCase(str))))) {
                arrayList.add(new C0403Dw0());
            }
            if ("motorola".equalsIgnoreCase(str4) && "moto e5 play".equalsIgnoreCase(str)) {
                arrayList.add(new W80());
            }
            a = new KA(arrayList);
        }
        HashSet hashSet3 = C0726Gz.a;
        if (("SAMSUNG".equalsIgnoreCase(str4) && C0726Gz.a.contains(Build.HARDWARE.toLowerCase())) || C0726Gz.c.contains(Build.MODEL.toLowerCase())) {
            arrayList.add(new C0726Gz());
        }
        if (JT1.c()) {
            arrayList.add(new JT1());
        } else {
            arrayList.add(new JT1());
        }
        List list3 = C8628w60.a;
        str = Build.MODEL;
        if (C8628w60.a.contains(str.toUpperCase())) {
            arrayList.add(new C8628w60());
        }
        if ("positivo".equalsIgnoreCase(str4)) {
            arrayList.add(new C4409gL2());
        }
        if ("Samsung".equalsIgnoreCase(str4)) {
            arrayList.add(new C3550d80());
        } else {
            arrayList.add(new C3550d80());
        }
        if ("positivo".equalsIgnoreCase(str4)) {
            arrayList.add(new C0120Bd1());
        } else {
            arrayList.add(new C0120Bd1());
        }
        if ("Sony".equalsIgnoreCase(str4)) {
            arrayList.add(new C6653oj());
        }
        if ("Samsung".equalsIgnoreCase(str4)) {
            arrayList.add(new C6015mL2());
        }
        if (i < 34) {
            arrayList.add(new C0780Hm1());
        }
        str2 = Build.MANUFACTURER;
        if ("HUAWEI".equalsIgnoreCase(str2)) {
            arrayList.add(new PK1());
        } else {
            arrayList.add(new PK1());
        }
        HashSet hashSet4 = JK1.a;
        if ("Huawei".equalsIgnoreCase(str2)) {
            hashSet = JK1.a;
            str3 = Build.DEVICE;
            locale = Locale.US;
            if (hashSet.contains(str3.toUpperCase(locale))) {
                arrayList.add(new JK1());
            } else {
                arrayList.add(new JK1());
            }
        }
        if ("Xiaomi".equalsIgnoreCase(str4)) {
            arrayList.add(new C1078Kj());
        }
        if ("blu".equalsIgnoreCase(str4)) {
            arrayList.add(new C0403Dw0());
        } else {
            arrayList.add(new C0403Dw0());
        }
        if ("motorola".equalsIgnoreCase(str4)) {
            arrayList.add(new W80());
        }
        a = new KA(arrayList);
    }
}
