package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: Kj2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1081Kj2 {
    public static final List a = AbstractC6820pM.i("speaker", "handsfree", "स्पीकर", "स्पिकर");
    public static final Set b = B52.i("on", "enable", "enabled", "chalu", "chaalu", "चालू", "ऑन");
    public static final Set c = B52.i("off", "disable", "disabled", "band", "बंद", "ऑफ", "ऑफ़");

    public static EnumC0873Ij2 a(String str, C0769Hj2 c0769Hj2) {
        int iC = AbstractC0094Ax.C(c(str, c0769Hj2));
        if (iC == 0) {
            return EnumC0873Ij2.Q;
        }
        if (iC == 1 || iC == 2) {
            return EnumC0873Ij2.O;
        }
        if (iC == 3) {
            return EnumC0873Ij2.P;
        }
        throw new C6288nN();
    }

    public static String b(String str) {
        return AbstractC5868ln2.s0(Pattern.compile("\\s+").matcher(AbstractC2951au1.g("[^\\p{L}\\p{M}\\p{Nd} ]", AbstractC8011tn2.r(AbstractC8011tn2.r(str.toLowerCase(Locale.ROOT), "\u200c", "", false), "\u200d", "", false), " ")).replaceAll(" ")).toString();
    }

    public static int c(String str, C0769Hj2 c0769Hj2) {
        if (str == null) {
            str = "";
        }
        String strB = b(str);
        if (strB.length() == 0) {
            return 1;
        }
        if (c0769Hj2.e.contains(strB)) {
            return 4;
        }
        if (c0769Hj2.d.contains(strB)) {
            return 3;
        }
        if (c0769Hj2.f.contains(strB)) {
            return 2;
        }
        List<String> listD0 = AbstractC5868ln2.d0(strB, new char[]{' '}, 0, 6);
        if (listD0.size() <= 4 && !listD0.isEmpty()) {
            for (String str2 : listD0) {
                List list = a;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (AbstractC5868ln2.x(str2, (String) it.next(), false)) {
                            if (!listD0.isEmpty()) {
                                Iterator it2 = listD0.iterator();
                                while (it2.hasNext()) {
                                    if (c.contains((String) it2.next())) {
                                        return 4;
                                    }
                                }
                            }
                            if (!listD0.isEmpty()) {
                                Iterator it3 = listD0.iterator();
                                while (it3.hasNext()) {
                                    if (b.contains((String) it3.next())) {
                                        return 3;
                                    }
                                }
                            }
                            return 2;
                        }
                    }
                }
            }
        }
        return 1;
    }
}
