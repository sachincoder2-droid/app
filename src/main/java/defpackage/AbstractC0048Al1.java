package defpackage;

import java.text.Normalizer;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: Al1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0048Al1 {
    public static final List a = AbstractC6820pM.i("maya", "maaya", new String(new int[]{2350, 2366, 2351, 2366}, 0, 4), new String(new int[]{2478, 2494, 2479, 2492, 2494}, 0, 5), new String(new int[]{1605, 1575, 1740, 1575}, 0, 4), new String(new int[]{1605, 1575, 1610, 1575}, 0, 4));

    public static boolean a(String str, List list) {
        if (AbstractC8011tn2.o(str) || list.isEmpty()) {
            return false;
        }
        HashSet hashSetO0 = AbstractC6552oM.o0(list);
        String lowerCase = Normalizer.normalize(AbstractC5868ln2.s0(str).toString(), Normalizer.Form.NFC).toLowerCase(Locale.ROOT);
        StringBuilder sb = new StringBuilder();
        int length = lowerCase.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = lowerCase.charAt(i);
            if (AbstractC4779hj.c(cCharAt)) {
                String string = sb.toString();
                sb.setLength(0);
                if (string.length() > 0 && hashSetO0.contains(string)) {
                    return true;
                }
            } else {
                sb.append(cCharAt);
            }
        }
        String string2 = sb.toString();
        sb.setLength(0);
        return string2.length() > 0 && hashSetO0.contains(string2);
    }

    public static int b(String str) {
        int length = str.length();
        int i = 0;
        boolean z = false;
        for (int i2 = 0; i2 < length; i2++) {
            if (AbstractC4779hj.c(str.charAt(i2))) {
                z = false;
            } else if (!z) {
                i++;
                z = true;
            }
        }
        return i;
    }
}
