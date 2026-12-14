package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: renamed from: aJ2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2795aJ2 {
    public static final Map a = PU0.g(new C5911ly1('0', 'o'), new C5911ly1('1', 'i'), new C5911ly1('3', 'e'), new C5911ly1('4', 'a'), new C5911ly1('5', 's'), new C5911ly1('7', 't'), new C5911ly1('8', 'b'), new C5911ly1('@', 'a'), new C5911ly1('$', 's'), new C5911ly1('!', 'i'), new C5911ly1('|', 'l'));

    public static ZI2 a(String str, boolean z) {
        String string = AbstractC5868ln2.s0(str).toString();
        return (!d(string) || z) ? new XI2(string) : YI2.a;
    }

    public static String b(String str) {
        String string = str != null ? AbstractC5868ln2.s0(str).toString() : null;
        if (string == null) {
            string = "";
        }
        return string.length() == 0 ? "dost" : string;
    }

    public static String c(String str) {
        StringBuilder sb = new StringBuilder();
        String lowerCase = str.toLowerCase(Locale.ROOT);
        int length = lowerCase.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = lowerCase.charAt(i);
            Character ch = (Character) a.get(Character.valueOf(cCharAt));
            if (ch != null) {
                cCharAt = ch.charValue();
            }
            if ('a' <= cCharAt && cCharAt < '{') {
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }

    public static boolean d(String str) {
        String strC = c(str);
        if (strC.length() == 0) {
            return false;
        }
        if (AbstractC5868ln2.x(strC, "hunter", false)) {
            return true;
        }
        if (strC.length() <= 8 && e(strC) <= 1) {
            return true;
        }
        List listO = AbstractC0094Ax.o("[\\s\\-_.,/]+", 0, str);
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(listO, 10));
        Iterator it = listO.iterator();
        while (it.hasNext()) {
            arrayList.add(c((String) it.next()));
        }
        ArrayList<String> arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        if (arrayList2.isEmpty()) {
            return false;
        }
        for (String str2 : arrayList2) {
            if (str2.length() >= 5 && e(str2) <= 1) {
                return true;
            }
        }
        return false;
    }

    public static int e(String str) {
        if (str.equals("hunter")) {
            return 0;
        }
        if (str.length() == 0) {
            return 6;
        }
        if ("hunter".length() == 0) {
            return str.length();
        }
        int[] iArr = new int[7];
        for (int i = 0; i < 7; i++) {
            iArr[i] = i;
        }
        int[] iArr2 = new int[7];
        int length = str.length();
        if (1 <= length) {
            int i2 = 1;
            while (true) {
                int[] iArr3 = iArr;
                iArr = iArr2;
                iArr2 = iArr3;
                iArr[0] = i2;
                int i3 = 1;
                while (true) {
                    int i4 = i3 - 1;
                    iArr[i3] = Math.min(iArr[i4] + 1, Math.min(iArr2[i3] + 1, iArr2[i4] + (str.charAt(i2 + (-1)) == "hunter".charAt(i4) ? 0 : 1)));
                    if (i3 == 6) {
                        break;
                    }
                    i3++;
                }
                if (i2 == length) {
                    break;
                }
                i2++;
            }
        }
        return iArr[6];
    }
}
