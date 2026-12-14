package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: renamed from: ey1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4037ey1 {
    public static final Set a = B52.i("application/json", "application/xml", "application/xhtml+xml", "application/javascript", "application/x-javascript", "application/ld+json");
    public static final Set b = B52.i("application/octet-stream", "application/zip", "application/x-zip-compressed", "application/x-rar-compressed", "application/x-7z-compressed", "application/gzip", "application/x-tar", "application/vnd.android.package-archive", "application/msword", "application/vnd.openxmlformats-officedocument.wordprocessingml.document", "application/vnd.ms-excel", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet", "application/epub+zip");
    public static final List c = AbstractC6820pM.i(".local", ".internal", ".home.arpa", ".lan", ".intranet");

    public static AbstractC7951ta3 a(String str) {
        String strT0 = AbstractC5868ln2.t0(AbstractC5868ln2.s0(str).toString(), '[', ']');
        String strV0 = AbstractC5868ln2.v0(AbstractC5868ln2.l0(strT0, '%', strT0).toLowerCase(Locale.ROOT), '.');
        if (strV0.length() == 0) {
            return new C3502cy1("URL me host nahi hai.");
        }
        if (strV0.equals("localhost") || AbstractC8011tn2.l(strV0, ".localhost", false)) {
            return new C3234by1("localhost ka matlab ye phone khud hai");
        }
        Iterator it = c.iterator();
        while (it.hasNext()) {
            if (AbstractC8011tn2.l(strV0, (String) it.next(), false)) {
                return new C3234by1(strV0.concat(" local network ka naam hai"));
            }
        }
        int[] iArrB = b(strV0);
        if (iArrB != null) {
            return c(strV0, iArrB);
        }
        if (AbstractC5868ln2.K(strV0, ':', 0, false, 6) >= 0) {
            return d(strV0);
        }
        return AbstractC5868ln2.K(strV0, '.', 0, false, 6) < 0 ? new C3234by1(AbstractC6079mb1.e("\"", strV0, "\" local naam hai, website nahi")) : C3769dy1.a;
    }

    public static int[] b(String str) {
        List listD0 = AbstractC5868ln2.d0(str, new char[]{'.'}, 0, 6);
        if (listD0.size() != 4) {
            return null;
        }
        int[] iArr = new int[4];
        for (int i = 0; i < 4; i++) {
            String str2 = (String) listD0.get(i);
            if (str2.length() == 0 || str2.length() > 3) {
                return null;
            }
            int length = str2.length();
            int i2 = 0;
            for (int i3 = 0; i3 < length; i3++) {
                char cCharAt = str2.charAt(i3);
                if (AbstractC2894ag3.c(cCharAt, 48) < 0 || AbstractC2894ag3.c(cCharAt, 57) > 0) {
                    return null;
                }
                i2 = (i2 * 10) + (cCharAt - '0');
            }
            if (i2 > 255) {
                return null;
            }
            iArr[i] = i2;
        }
        return iArr;
    }

    public static AbstractC7951ta3 c(String str, int[] iArr) {
        int i;
        int i2;
        int i3 = iArr[0];
        if (i3 == 0) {
            return new C3234by1(str.concat(" ka matlab ye phone khud hai"));
        }
        if (i3 == 127) {
            return new C3234by1(str.concat(" loopback hai (ye phone khud)"));
        }
        if (i3 == 10) {
            return new C3234by1(str.concat(" private network (10.x) hai"));
        }
        if (i3 == 172 && 16 <= (i2 = iArr[1]) && i2 < 32) {
            return new C3234by1(str.concat(" private network (172.16-31.x) hai"));
        }
        if (i3 == 192 && iArr[1] == 168) {
            return new C3234by1(str.concat(" private network (192.168.x) hai"));
        }
        if (i3 == 169 && iArr[1] == 254) {
            return new C3234by1(str.concat(" link-local (169.254.x) hai"));
        }
        if (i3 == 100 && 64 <= (i = iArr[1]) && i < 128) {
            return new C3234by1(str.concat(" carrier NAT (100.64/10) hai"));
        }
        if (i3 == 192 && iArr[1] == 0 && iArr[2] == 0) {
            return new C3234by1(str.concat(" reserved address hai"));
        }
        return i3 >= 224 ? new C3234by1(str.concat(" multicast/reserved hai, website nahi")) : C3769dy1.a;
    }

    /* JADX WARN: Code duplicated, block: B:59:0x00f6  */
    public static AbstractC7951ta3 d(String str) {
        Object next;
        int i;
        int[] iArrB;
        int iP = AbstractC5868ln2.P(str, ':', 0, 6);
        if (iP >= 0 && (iArrB = b(str.substring(iP + 1))) != null) {
            return c(str, iArrB);
        }
        List<String> listD0 = AbstractC5868ln2.d0(str, new char[]{':'}, 0, 6);
        for (String str2 : listD0) {
            if (str2.length() != 0) {
                if (str2.length() > 4) {
                    return new C3502cy1(AbstractC6079mb1.e("\"", str, "\" IPv6 address jaisa nahi hai"));
                }
                int length = str2.length();
                for (int i2 = 0; i2 < length; i2++) {
                    char cCharAt = str2.charAt(i2);
                    if (('0' > cCharAt || cCharAt >= ':') && ('a' > cCharAt || cCharAt >= 'g')) {
                        return new C3502cy1(AbstractC6079mb1.e("\"", str, "\" IPv6 address jaisa nahi hai"));
                    }
                }
            }
        }
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(listD0, 10));
        for (String str3 : listD0) {
            if (str3.length() == 0) {
                i = 0;
            } else {
                Qg3.g(16);
                i = Integer.parseInt(str3, 16);
            }
            arrayList.add(Integer.valueOf(i));
        }
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (((Number) it.next()).intValue() != 0) {
                    List listE = AbstractC6552oM.E(arrayList);
                    if (!listE.isEmpty()) {
                        Iterator it2 = listE.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (((Number) it2.next()).intValue() == 0) {
                                }
                            } else if (((Number) AbstractC6552oM.R(arrayList)).intValue() == 1) {
                                return new C3234by1(str.concat(" loopback hai (ye phone khud)"));
                            }
                        }
                    } else if (((Number) AbstractC6552oM.R(arrayList)).intValue() == 1) {
                        return new C3234by1(str.concat(" loopback hai (ye phone khud)"));
                    }
                    Iterator it3 = arrayList.iterator();
                    do {
                        if (!it3.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it3.next();
                    } while (((Number) next).intValue() == 0);
                    Integer num = (Integer) next;
                    C3769dy1 c3769dy1 = C3769dy1.a;
                    if (num == null) {
                        return c3769dy1;
                    }
                    int iIntValue = num.intValue();
                    int i3 = iIntValue >> 8;
                    if (i3 == 252 || i3 == 253) {
                        return new C3234by1(str.concat(" unique-local (fc00::/7) hai"));
                    }
                    if (65152 > iIntValue || iIntValue >= 65216) {
                        return i3 == 255 ? new C3234by1(str.concat(" multicast hai, website nahi")) : c3769dy1;
                    }
                    return new C3234by1(str.concat(" link-local (fe80::/10) hai"));
                }
            }
        }
        return new C3234by1(str.concat(" unspecified address hai"));
    }

    public static AbstractC7148qa3 e(long j, String str) {
        String str2;
        String str3;
        String strE;
        if (str == null) {
            str = "";
        }
        String lowerCase = AbstractC5868ln2.s0(AbstractC5868ln2.l0(str, ';', str)).toString().toLowerCase(Locale.ROOT);
        if (lowerCase.length() <= 0 || AbstractC8011tn2.u(lowerCase, "text/", false) || a.contains(lowerCase) || AbstractC8011tn2.l(lowerCase, "+xml", false) || AbstractC8011tn2.l(lowerCase, "+json", false)) {
            return j > 3145728 ? new C2967ay1(AbstractC2951au1.f((j + ((long) 1048575)) / ((long) 1048576), "Ye page bahut bada hai (~", " MB) — Maya itna bada page padh nahi sakti, phone ki memory bhar jaayegi. Kisi chhote page ka link do."), "too_big") : C2695Zx1.a;
        }
        if (lowerCase.equals("application/pdf")) {
            strE = "Ye link PDF hai, web page nahi — Maya PDF se text nahi nikaal sakti. Usi cheez ka normal page ka link do.";
        } else {
            if (AbstractC8011tn2.u(lowerCase, "image/", false)) {
                str2 = "Ye link ek image hai (";
                str3 = "), page nahi — isme padhne wala text nahi hai.";
            } else if (AbstractC8011tn2.u(lowerCase, "video/", false) || AbstractC8011tn2.u(lowerCase, "audio/", false)) {
                str2 = "Ye link video/audio file hai (";
                str3 = "), web page nahi — isme text nahi hai.";
            } else if (b.contains(lowerCase)) {
                str2 = "Ye link download karne wali file hai (";
                str3 = "), web page nahi — Maya ise padh nahi sakti.";
            } else {
                str2 = "Is link ka type '";
                str3 = "' hai — Maya sirf web page ya text padh sakti hai.";
            }
            strE = AbstractC6079mb1.e(str2, lowerCase, str3);
        }
        return new C2967ay1(strE, "not_a_page");
    }
}
