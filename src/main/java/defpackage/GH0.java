package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class GH0 {
    public static final Set a = B52.i("on", "off", "the", "a", "an", "to", "of", "in", "and", "or", "tap", "click", "press", "button", "icon", "here", "now", "me", "pe", "par", "ko", "ka", "ki", "ke", "se", "karo", "kar", "do", "wala", "wali", "option", "menu", "item", "link", "tab");

    public static double a(String str, String str2) {
        int length;
        String strP0 = AbstractC5868ln2.p0(80, str);
        String strP1 = AbstractC5868ln2.p0(80, str2);
        int iMax = Math.max(strP0.length(), strP1.length());
        if (iMax == 0) {
            return 0.0d;
        }
        if (strP0.length() == 0) {
            length = strP1.length();
        } else if (strP1.length() == 0) {
            length = strP0.length();
        } else {
            int length2 = strP1.length() + 1;
            int[] iArr = new int[length2];
            for (int i = 0; i < length2; i++) {
                iArr[i] = i;
            }
            int[] iArr2 = new int[strP1.length() + 1];
            int length3 = strP0.length();
            if (1 <= length3) {
                int i2 = 1;
                while (true) {
                    iArr2[0] = i2;
                    int length4 = strP1.length();
                    if (1 <= length4) {
                        int i3 = 1;
                        while (true) {
                            int i4 = i3 - 1;
                            iArr2[i3] = Math.min(iArr2[i4] + 1, Math.min(iArr[i3] + 1, iArr[i4] + (strP0.charAt(i2 + (-1)) == strP1.charAt(i4) ? 0 : 1)));
                            if (i3 == length4) {
                                break;
                            }
                            i3++;
                        }
                    }
                    AbstractC0450Ei.o(0, 0, 14, iArr2, iArr);
                    if (i2 == length3) {
                        break;
                    }
                    i2++;
                }
            }
            length = iArr[strP1.length()];
        }
        return 1.0d - (((double) length) / ((double) iMax));
    }

    public static C2493Xz b(List list) {
        if (list.isEmpty()) {
            return null;
        }
        C2493Xz c2493Xz = (C2493Xz) list.get(0);
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (!((C2493Xz) it.next()).e.h(c2493Xz.e)) {
                    return null;
                }
            }
        }
        return (C2493Xz) AbstractC6552oM.I(AbstractC6552oM.k0(list, B52.b(C7872tH0.S, C7872tH0.T)));
    }

    public static String c(String str) {
        int type;
        String strD = AbstractC7837t83.d(str);
        StringBuilder sb = new StringBuilder(strD.length());
        int length = strD.length();
        boolean z = true;
        for (int i = 0; i < length; i++) {
            char cCharAt = strD.charAt(i);
            if (Character.isLetterOrDigit(cCharAt) || (type = Character.getType(cCharAt)) == 6 || type == 8) {
                sb.append(cCharAt);
                z = false;
            } else if (!z) {
                sb.append(' ');
                z = true;
            }
        }
        return AbstractC6494o8.l(sb);
    }
}
