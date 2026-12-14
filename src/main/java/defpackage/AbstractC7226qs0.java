package defpackage;

import java.net.InetAddress;
import java.net.URI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: qs0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7226qs0 {
    public static final List a = AbstractC6820pM.i(".local", ".internal", ".home.arpa", ".lan", ".intranet");

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r2v3, types: [NU1] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.util.ArrayList] */
    public static AbstractC6958ps0 a(String str) {
        Object nu1;
        ?? nu2;
        try {
            nu1 = new URI(str);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        URI uri = (URI) nu1;
        if (uri == null) {
            return new C5618ks0("URL padha nahi gaya");
        }
        String scheme = uri.getScheme();
        String lowerCase = scheme != null ? scheme.toLowerCase(Locale.ROOT) : null;
        if (!AbstractC2894ag3.b(lowerCase, "http") && !AbstractC2894ag3.b(lowerCase, "https")) {
            return new C5618ks0("sirf http/https chalta hai");
        }
        String host = uri.getHost();
        if (host == null) {
            return new C5618ks0("URL me host nahi hai");
        }
        AbstractC6958ps0 abstractC6958ps0B = b(host);
        if (!(abstractC6958ps0B instanceof C5886ls0)) {
            return abstractC6958ps0B;
        }
        try {
            InetAddress[] allByName = InetAddress.getAllByName(host);
            nu2 = new ArrayList();
            for (InetAddress inetAddress : allByName) {
                String hostAddress = inetAddress.getHostAddress();
                if (hostAddress != null) {
                    nu2.add(hostAddress);
                }
            }
        } catch (Throwable th2) {
            nu2 = new NU1(th2);
        }
        List<String> list = (List) (nu2 instanceof NU1 ? 0 : nu2);
        if (list == null) {
            return new C6690os0(host.concat(" ka address nahi mila (DNS)"));
        }
        if (list.isEmpty()) {
            return new C6690os0(host.concat(" ka koi address nahi mila"));
        }
        for (String str2 : list) {
            AbstractC6958ps0 abstractC6958ps0C = c(str2);
            if (abstractC6958ps0C instanceof C6154ms0) {
                return new C6154ms0(host + " -> " + str2 + ": " + ((C6154ms0) abstractC6958ps0C).a);
            }
        }
        return C6422ns0.a;
    }

    public static AbstractC6958ps0 b(String str) {
        String strT0 = AbstractC5868ln2.t0(AbstractC5868ln2.s0(str).toString(), '[', ']');
        String strV0 = AbstractC5868ln2.v0(AbstractC5868ln2.l0(strT0, '%', strT0).toLowerCase(Locale.ROOT), '.');
        if (strV0.length() == 0) {
            return new C5618ks0("host nahi mila");
        }
        if (strV0.equals("localhost") || AbstractC8011tn2.l(strV0, ".localhost", false)) {
            return new C6154ms0("localhost = ye phone khud");
        }
        Iterator it = a.iterator();
        while (it.hasNext()) {
            if (AbstractC8011tn2.l(strV0, (String) it.next(), false)) {
                return new C6154ms0(strV0.concat(" local network ka naam hai"));
            }
        }
        int[] iArrD = d(strV0);
        if (iArrD != null) {
            return e(strV0, iArrD);
        }
        if (AbstractC5868ln2.K(strV0, ':', 0, false, 6) >= 0) {
            return f(strV0);
        }
        return AbstractC5868ln2.K(strV0, '.', 0, false, 6) < 0 ? new C6154ms0(AbstractC6079mb1.e("\"", strV0, "\" local naam hai, public website nahi")) : C5886ls0.a;
    }

    public static AbstractC6958ps0 c(String str) {
        String strT0 = AbstractC5868ln2.t0(AbstractC5868ln2.s0(str).toString(), '[', ']');
        String lowerCase = AbstractC5868ln2.l0(strT0, '%', strT0).toLowerCase(Locale.ROOT);
        if (lowerCase.length() == 0) {
            return new C5618ks0("address khaali hai");
        }
        int[] iArrD = d(lowerCase);
        if (iArrD != null) {
            return e(lowerCase, iArrD);
        }
        return AbstractC5868ln2.K(lowerCase, ':', 0, false, 6) >= 0 ? f(lowerCase) : new C5618ks0(AbstractC6079mb1.e("\"", str, "\" address jaisa nahi hai"));
    }

    public static int[] d(String str) {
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
                if (!Character.isDigit(cCharAt)) {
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

    public static AbstractC6958ps0 e(String str, int[] iArr) {
        int i;
        int i2;
        int i3 = iArr[0];
        if (i3 == 0) {
            return new C6154ms0(str.concat(" = 0.0.0.0/8 (ye phone khud)"));
        }
        if (i3 == 127) {
            return new C6154ms0(str.concat(" loopback hai (ye phone khud)"));
        }
        if (i3 == 10) {
            return new C6154ms0(str.concat(" private network (10.x) hai"));
        }
        if (i3 == 172 && 16 <= (i2 = iArr[1]) && i2 < 32) {
            return new C6154ms0(str.concat(" private network (172.16-31.x) hai"));
        }
        if (i3 == 192 && iArr[1] == 168) {
            return new C6154ms0(str.concat(" private network (192.168.x) hai"));
        }
        if (i3 == 169 && iArr[1] == 254) {
            return new C6154ms0(str.concat(" link-local (169.254.x) hai"));
        }
        if (i3 == 100 && 64 <= (i = iArr[1]) && i < 128) {
            return new C6154ms0(str.concat(" carrier NAT (100.64/10) hai"));
        }
        if (i3 == 192 && iArr[1] == 0 && iArr[2] == 0) {
            return new C6154ms0(str.concat(" reserved (192.0.0.x) hai"));
        }
        return i3 >= 224 ? new C6154ms0(str.concat(" multicast/reserved hai - website nahi")) : C6422ns0.a;
    }

    /* JADX WARN: Code duplicated, block: B:68:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ed  */
    public static AbstractC6958ps0 f(String str) {
        Object next;
        Integer numJ;
        int[] iArrD;
        int iP = AbstractC5868ln2.P(str, ':', 0, 6);
        if (iP >= 0 && (iArrD = d(str.substring(iP + 1))) != null) {
            return e(str, iArrD);
        }
        List<String> listD0 = AbstractC5868ln2.d0(str, new char[]{':'}, 0, 6);
        if (!listD0.isEmpty()) {
            for (String str2 : listD0) {
                if (str2.length() > 0) {
                    if (str2.length() <= 4) {
                        for (int i = 0; i < str2.length(); i++) {
                            char cCharAt = str2.charAt(i);
                            if (!(!(('0' <= cCharAt && cCharAt < ':') || ('a' <= cCharAt && cCharAt < 'g') || ('A' <= cCharAt && cCharAt < 'G')))) {
                            }
                        }
                    }
                    return new C5618ks0(AbstractC6079mb1.e("\"", str, "\" IPv6 address jaisa nahi hai"));
                }
            }
        }
        if (!listD0.isEmpty()) {
            for (String str3 : listD0) {
                if (str3.length() != 0) {
                    Qg3.g(16);
                    if (Integer.parseInt(str3, 16) != 0) {
                        String str4 = (String) AbstractC6552oM.R(listD0);
                        List listE = AbstractC6552oM.E(listD0);
                        if (!listE.isEmpty()) {
                            Iterator it = listE.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    String str5 = (String) it.next();
                                    if (str5.length() != 0) {
                                        Qg3.g(16);
                                        if (Integer.parseInt(str5, 16) == 0) {
                                        }
                                    }
                                } else if (str4.length() > 0) {
                                    Qg3.g(16);
                                    if (Integer.parseInt(str4, 16) == 1) {
                                        return new C6154ms0(str.concat(" loopback hai (ye phone khud)"));
                                    }
                                }
                            }
                        } else if (str4.length() > 0) {
                            Qg3.g(16);
                            if (Integer.parseInt(str4, 16) == 1) {
                                return new C6154ms0(str.concat(" loopback hai (ye phone khud)"));
                            }
                        }
                        Iterator it2 = listD0.iterator();
                        do {
                            if (!it2.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it2.next();
                        } while (((String) next).length() <= 0);
                        String str6 = (String) next;
                        C6422ns0 c6422ns0 = C6422ns0.a;
                        if (str6 == null || (numJ = AbstractC7743sn2.j(16, str6)) == null) {
                            return c6422ns0;
                        }
                        int iIntValue = numJ.intValue();
                        int i2 = iIntValue >> 8;
                        if (i2 == 252 || i2 == 253) {
                            return new C6154ms0(str.concat(" unique-local (fc00::/7) hai"));
                        }
                        if (65152 > iIntValue || iIntValue >= 65216) {
                            return i2 == 255 ? new C6154ms0(str.concat(" multicast hai - website nahi")) : c6422ns0;
                        }
                        return new C6154ms0(str.concat(" link-local (fe80::/10) hai"));
                    }
                }
            }
        }
        return new C6154ms0(str.concat(" unspecified address hai"));
    }
}
