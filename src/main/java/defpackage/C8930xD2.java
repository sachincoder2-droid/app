package defpackage;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: renamed from: xD2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8930xD2 {
    public static final C8930xD2 a = new C8930xD2();
    public static final List b = AbstractC6820pM.i("seal", "capture", "tell_owner", "warn_intruder", "siren");

    public static final long a(long j, TimeZone timeZone) {
        Calendar calendar = Calendar.getInstance(timeZone);
        calendar.setTimeInMillis(j);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    public static String b(EnumC8662wD2 enumC8662wD2) {
        int iOrdinal = enumC8662wD2.ordinal();
        if (iOrdinal == 0) {
            return "Screen was woken";
        }
        if (iOrdinal == 1) {
            return "Phone was picked up";
        }
        if (iOrdinal == 2) {
            return "Charger was pulled out";
        }
        if (iOrdinal == 3) {
            return "Someone else tried to switch it off";
        }
        if (iOrdinal == 4) {
            return "Phone was unlocked with the passcode";
        }
        throw new C6288nN();
    }

    public static String c(EnumC8662wD2 enumC8662wD2, int i, int i2, EnumC8126uD2 enumC8126uD2, boolean z, String str) {
        String str2;
        StringBuilder sb = new StringBuilder("[SYSTEM EVENT - TOUCH GUARD] ");
        if (z) {
            sb.append("GOD MODE on hai. ");
        }
        sb.append("Phone ko kisi ne chhua (");
        sb.append(b(enumC8662wD2));
        sb.append("). Is arming ka strike ");
        sb.append(i);
        sb.append(" hai. ");
        if (i2 > 0) {
            sb.append("Front camera se ");
            sb.append(i2);
            sb.append(" photo le li gayi hai. ");
        }
        if (!AbstractC8011tn2.o(str)) {
            sb.append(str);
            sb.append(" ");
        }
        int iOrdinal = enumC8126uD2.ordinal();
        if (iOrdinal == 0) {
            str2 = "Stealth mode hai - kuch bola ya bajaya nahi gaya, sirf record hua.";
        } else if (iOrdinal == 1) {
            str2 = "Warning bol di gayi hai, siren abhi nahi bajaya.";
        } else if (iOrdinal == 2) {
            str2 = "Warning ke baad siren baja diya gaya hai.";
        } else {
            if (iOrdinal != 3) {
                throw new C6288nN();
            }
            str2 = "Siren baj raha hai aur SOS contacts ko location bhej di gayi hai.";
        }
        return NK.h(sb, str2, " Boss ko turant batao ki kya hua. Koi tool mat chalao - bas bol do, aur pooch lo ki touch guard band karna hai ya chalu rehne dena hai.");
    }

    public static String d(String str) {
        String string = AbstractC5868ln2.s0(str).toString();
        return AbstractC5868ln2.x(string, "maya", true) ? "" : string;
    }

    public static final String e(long j, TimeZone timeZone, String str) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str, Locale.US);
        simpleDateFormat.setTimeZone(timeZone);
        return simpleDateFormat.format(new Date(j));
    }

    public static String f(int i, List list) {
        ArrayList arrayList = new ArrayList();
        if (!list.isEmpty()) {
            arrayList.add(AbstractC6552oM.Q(AbstractC6552oM.C(list), ", ", null, null, null, 62).concat(" (saved chehra)"));
        }
        if (i == 1) {
            arrayList.add("ek anjaan chehra");
        }
        if (i > 1) {
            arrayList.add(i + " anjaan chehre");
        }
        return arrayList.isEmpty() ? "" : AbstractC6079mb1.e("Photo me dikhe: ", AbstractC6552oM.Q(arrayList, " aur ", null, null, null, 62), ".");
    }

    public static ArrayList g(C8394vD2 c8394vD2) {
        List listC = AbstractC6552oM.C(c8394vD2.b);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listC) {
            if (!AbstractC8011tn2.o((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        if (c8394vD2.c > 0) {
            arrayList2.add("anjaan");
        }
        if (arrayList2.isEmpty()) {
            arrayList2.add("chehra nahi pehchana gaya");
        }
        return arrayList2;
    }
}
