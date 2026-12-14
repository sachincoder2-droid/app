package defpackage;

import android.os.Build;
import android.util.Pair;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class DZ {
    public static final KA a;

    /* JADX WARN: Code duplicated, block: B:105:0x021a  */
    /* JADX WARN: Code duplicated, block: B:62:0x0135  */
    static {
        boolean zContains;
        boolean zContains2;
        ArrayList arrayList = new ArrayList();
        List list = C0819Hw0.a;
        String str = Build.MODEL;
        if (list.contains(str) && "Google".equals(Build.MANUFACTURER)) {
            arrayList.add(new C0819Hw0());
        }
        if (U80.d()) {
            arrayList.add(new U80());
        }
        List list2 = AbstractC7742sn1.a;
        String str2 = Build.BRAND;
        "GOOGLE".equalsIgnoreCase(str2);
        if (("OnePlus".equalsIgnoreCase(str2) && "OnePlus6".equalsIgnoreCase(Build.DEVICE)) || (("OnePlus".equalsIgnoreCase(str2) && "OnePlus6T".equalsIgnoreCase(Build.DEVICE)) || (("HUAWEI".equalsIgnoreCase(str2) && "HWANE".equalsIgnoreCase(Build.DEVICE)) || C3817e80.d() || C3817e80.c() || ("REDMI".equalsIgnoreCase(str2) && "joyeuse".equalsIgnoreCase(Build.DEVICE))))) {
            arrayList.add(new C3817e80());
        }
        List list3 = C6320nV.a;
        Locale locale = Locale.US;
        if (C6320nV.a.contains(str.toUpperCase(locale))) {
            arrayList.add(new C6320nV());
        }
        List list4 = MK1.a;
        String str3 = Build.MANUFACTURER;
        if ("Google".equals(str3)) {
            if (MK1.a.contains(Build.DEVICE.toLowerCase(Locale.getDefault()))) {
                arrayList.add(new MK1());
            }
        }
        if ("SAMSUNG".equals(str3.toUpperCase(locale)) && str.toUpperCase(locale).startsWith("SM-A716")) {
            arrayList.add(new C9347ym2());
        }
        C6680op2 c6680op2 = X80.a;
        String str4 = Build.DEVICE;
        boolean z = false;
        if ("heroqltevzw".equalsIgnoreCase(str4) || "heroqltetmo".equalsIgnoreCase(str4)) {
            arrayList.add(new X80());
        } else {
            if ("samsung".equalsIgnoreCase(str2)) {
                zContains = X80.d.contains(str.toUpperCase(locale));
            } else {
                zContains = false;
            }
            if (zContains) {
                arrayList.add(new X80());
            } else {
                if ("google".equalsIgnoreCase(str2)) {
                    zContains2 = X80.e.contains(str.toUpperCase(locale));
                } else {
                    zContains2 = false;
                }
                if (zContains2) {
                    arrayList.add(new X80());
                }
            }
        }
        if (C5023ie0.a.contains(new Pair(str3.toLowerCase(locale), str.toLowerCase(locale)))) {
            arrayList.add(new C5023ie0());
        }
        if ("Huawei".equalsIgnoreCase(str2) && "mha-l29".equalsIgnoreCase(str)) {
            arrayList.add(new C4172fT1());
        }
        List list5 = C2771aD2.a;
        if (C2771aD2.a.contains(str.toLowerCase(locale))) {
            arrayList.add(new C2771aD2());
        }
        if (("samsung".equalsIgnoreCase(str2) && str.toUpperCase(locale).startsWith("SM-F936")) || ("xiaomi".equalsIgnoreCase(str2) && str.toUpperCase(locale).startsWith("MI 8"))) {
            arrayList.add(new C8210uY2());
        }
        if ("motorola".equalsIgnoreCase(str2) && "moto e5 play".equalsIgnoreCase(str)) {
            z = true;
        }
        if (z) {
            arrayList.add(new V80());
        }
        List list6 = AD0.a;
        if ("samsung".equalsIgnoreCase(str2) && Build.ID.toLowerCase(Locale.ROOT).startsWith("tp1a")) {
            arrayList.add(new AD0());
        } else {
            Locale locale2 = Locale.ROOT;
            if (AD0.a.contains(str.toLowerCase(locale2))) {
                String str5 = Build.ID;
                if (str5.toLowerCase(locale2).startsWith("tp1a") || str5.toLowerCase(locale2).startsWith("td1a")) {
                    arrayList.add(new AD0());
                }
            }
        }
        if (C3146bd2.a.containsKey(str.toUpperCase(locale))) {
            arrayList.add(new C3146bd2());
        }
        a = new KA(arrayList);
    }
}
