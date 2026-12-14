package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: renamed from: fr0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4276fr0 {
    public static final Set a = B52.i(",", "aur", "and", "tatha", "evam", "plus", "bhi");
    public static final Set b = B52.i("all", "sab", "sabhi", "sabko", "sari", "saari", "sare", "saare", "saara", "sara", "every", "everything", "har", "puri", "poori", "pure", "poore", "jitni", "jitne", "jo", "sb", "saaree");
    public static final Set c = B52.i("lights", "fans", "plugs", "bulbs", "switches", "devices", "lighte", "lightein", "lighten", "batti", "battiyan");
    public static final Set d = B52.i("the", "my", "mera", "meri", "mere", "wala", "wali", "wale", "ko", "ka", "ki", "ke", "device", "devices", "switch", "please", "plz", "ek", "do", "yeh", "ye", "woh", "wo", "abhi", "jal", "raha", "rahi", "rahe", "hai", "hain");
    public static final List e = AbstractC6820pM.i("on", "chalu", "chaalu", "start", "open", "jala", "jalao", "jala do", "shuru", "laga", "lagao", "enable");
    public static final List f = AbstractC6820pM.i("off", "band", "bandh", "stop karo", "close", "bujha", "bujhao", "disable", "hata");
    public static final List g = AbstractC6820pM.i("toggle", "switch", "palat", "ulta");
    public static final List h = AbstractC6820pM.i("blink", "flash", "jhapak", "jhapkao", "jhilmil", "on off", "chalu band", "band chalu");
    public static final List i = AbstractC6820pM.i("chase", "party", "disco", "ek ek karke", "one by one", "sequence", "running");
    public static final List j = AbstractC6820pM.i("cancel", "stop pattern", "pattern stop", "stop timer", "timer cancel", "rok do pattern");

    public static long a(double d2, double d3) {
        double d4 = d2 > 0.0d ? d2 : d3;
        if (d4 <= 0.0d) {
            return 0L;
        }
        return AbstractC7404rY0.m(AbstractC9316yf3.g(d4, 0.3d, 3600.0d) * ((double) 1000));
    }

    public static ArrayList b(String str) {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        String lowerCase = str.toLowerCase(Locale.ROOT);
        int length = lowerCase.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = lowerCase.charAt(i2);
            if (Character.isLetterOrDigit(cCharAt)) {
                sb.append(cCharAt);
            } else if (cCharAt == ',' || cCharAt == '&' || cCharAt == '+' || cCharAt == '/' || cCharAt == ';') {
                c(sb, arrayList);
                arrayList.add(",");
            } else {
                c(sb, arrayList);
            }
        }
        c(sb, arrayList);
        return arrayList;
    }

    public static final void c(StringBuilder sb, ArrayList arrayList) {
        if (sb.length() > 0) {
            AbstractC3708dj.q(sb, arrayList, 0);
        }
    }

    public static ArrayList d(String str) {
        ArrayList arrayListB = b(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListB) {
            String str2 = (String) obj;
            if (!AbstractC2894ag3.b(str2, ",") && str2.length() > 1) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
