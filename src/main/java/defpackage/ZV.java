package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class ZV {
    public static final Set a;
    public static final Set b;
    public static final LinkedHashSet c;
    public static final Set d;

    static {
        Set setI = B52.i("chup", "chupp", "chuup", "khamosh", "khamoosh", "khaamosh", "quiet", "shh", "shhh", "shhhh", "silence");
        a = setI;
        b = B52.i("bolo", "bol", "bolna", "bolana", "boliye", "bolie");
        c = B52.g(B52.i("ruk", "ruko", "rukna", "rukana", "rukiye", "rukie", "rukja", "rukjao", "wait", "abort", "hold", "bas", "stop", "staap", "stap", "enough", "chhodo", "chodo", "rehne", "rahne", "rahane", "band", "bandh", "cancel", "shut", "up"), setI);
        d = B52.i("arre", "are", "arey", "abe", "oye", "oy", "hey", "maya", "yaar", "yar", "bhai", "jaan", "babu", "baby", "please", "plz", "pliz", "ok", "okay", "achha", "acha", "accha", "haan", "han", "ha", "ab", "abhi", "zara", "jara", "thoda", "ek", "second", "sekand", "minute", "minat", "min", "na", "naa", "to", "toh", "ho", "jao", "ja", "jaa", "jaao", "karo", "kar", "kardo", "do", "de", "dijiye", "it", "now", "this", "that", "on", "ye", "yeh", "sab", "tum", "tu", "aap", "hi", "bilkul", "ekdum", "please", "re", "ji");
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00a0  */
    public static int a(String str) {
        String str2;
        int i = 0;
        List listD0 = AbstractC5868ln2.d0(AbstractC6392nk2.m(AbstractC6392nk2.i(str)), new char[]{' '}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listD0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            boolean zC = AbstractC7711sg1.c(str);
            Set set = d;
            Set set2 = b;
            if (zC) {
                while (i < arrayList.size()) {
                    str2 = (String) arrayList.get(i);
                    if (!AbstractC2894ag3.b(str2, "mat")) {
                    }
                    if (!c.contains(str2)) {
                    }
                    i++;
                }
                return 2;
            }
            int i2 = 0;
            while (true) {
                if (i2 < arrayList.size() && i2 <= 4) {
                    String str3 = (String) arrayList.get(i2);
                    if (a.contains(str3) || ((AbstractC2894ag3.b(str3, "shut") && AbstractC2894ag3.b(AbstractC6552oM.L(i2 + 1, arrayList), "up")) || (AbstractC2894ag3.b(str3, "mat") && AbstractC6552oM.B(set2, AbstractC6552oM.L(i2 + 1, arrayList))))) {
                        break;
                    }
                    if (set.contains(str3)) {
                        i2++;
                    }
                }
            }
            while (i < arrayList.size()) {
                str2 = (String) arrayList.get(i);
                if (!AbstractC2894ag3.b(str2, "mat") && AbstractC6552oM.B(set2, AbstractC6552oM.L(i + 1, arrayList))) {
                    i += 2;
                } else if (!c.contains(str2) || set.contains(str2)) {
                    i++;
                }
            }
            return 2;
        }
        return 1;
    }
}
