package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: iy2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5108iy2 {
    public static final C5108iy2 a = new C5108iy2();
    public static final C4842hy2 b = new C4842hy2(1, null);
    public static final Xh3 c = new Xh3(3, (Integer) null, (Integer) null, 14);
    public static final Xh3 d = new Xh3(4, (Integer) null, (Integer) null, 14);
    public static final Set e = B52.i("sudo", "time", "exec", "command", "env", "nice", "ionice", "stdbuf", "setsid", "unbuffer", "{");
    public static final Set f = B52.i("uvicorn", "gunicorn", "hypercorn", "daphne");
    public static final Set g = B52.i("notebook", "lab", "server");
    public static final Set h = B52.i("s", "serve", "server");
    public static final Set i = B52.i("dev", "start", "preview");
    public static final Set j = B52.i("http", "tcp", "tls", "start");
    public static final Set k = B52.i("run", "file-server", "reverse-proxy");
    public static final Set l = B52.i("npm", "pnpm", "yarn", "bun");
    public static final Set m = B52.i("npx", "bunx", "pnpx");
    public static final Set n = B52.i("start", "dev", "serve", "server", "watch", "preview", "develop", "storybook");
    public static final List o = AbstractC6820pM.i("dev:", "start:", "serve:", "watch:");
    public static final Set p = B52.i("--port", "-p", "--server.port", "--listen", "-l", "-P");
    public static final Set q = B52.i("--port", "--server.port");
    public static final Set r = B52.i("--bind", "-b", "--host", "-H", "--hostname", "--ip", "--address");
    public static final Set s = B52.i("--bind", "-b", "--directory", "-d", "--protocol", "-p");

    public static String b(String str) {
        C4038ey2 c4038ey2;
        String string = AbstractC5868ln2.u0(str).toString();
        return (AbstractC8011tn2.l(string, "&", false) && (c4038ey2 = (C4038ey2) AbstractC6552oM.S(i(string))) != null && c4038ey2.b) ? AbstractC5868ln2.u0(AbstractC5868ln2.B(1, string)).toString() : str;
    }

    public static C5911ly1 c(String str) {
        int iL = AbstractC5868ln2.L(str, "://", 0, false, 6);
        if (iL > 0) {
            str = str.substring(iL + 3);
        }
        String strL0 = AbstractC5868ln2.l0(str, '/', str);
        int iP = AbstractC5868ln2.P(strL0, ':', 0, 6);
        if (iP < 0 || iP == strL0.length() - 1) {
            return null;
        }
        String strSubstring = strL0.substring(iP + 1);
        if (strSubstring.length() > 5) {
            return null;
        }
        for (int i2 = 0; i2 < strSubstring.length(); i2++) {
            if (!Character.isDigit(strSubstring.charAt(i2))) {
                return null;
            }
        }
        int i3 = Integer.parseInt(strSubstring);
        if (!p(i3)) {
            return null;
        }
        String strSubstring2 = strL0.substring(0, iP);
        if (strSubstring2.length() == 0 || strSubstring2.equals("localhost") || strSubstring2.equals("*") || strSubstring2.equals("[::]") || strSubstring2.equals("[::1]") || d(strSubstring2) || iL > 0) {
            return new C5911ly1(strSubstring2, Integer.valueOf(i3));
        }
        return null;
    }

    public static boolean d(String str) {
        List<String> listD0 = AbstractC5868ln2.d0(str, new char[]{'.'}, 0, 6);
        if (listD0.size() == 4) {
            if (listD0.isEmpty()) {
                return true;
            }
            for (String str2 : listD0) {
                if (str2.length() > 0 && str2.length() <= 3) {
                    for (int i2 = 0; i2 < str2.length(); i2++) {
                        if (Character.isDigit(str2.charAt(i2))) {
                        }
                    }
                    if (Integer.parseInt(str2) <= 255) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0094 A[PHI: r4 r7 r8
  0x0094: PHI (r4v14 java.lang.String) = (r4v9 java.lang.String), (r4v15 java.lang.String) binds: [B:64:0x00ca, B:44:0x0092] A[DONT_GENERATE, DONT_INLINE]
  0x0094: PHI (r7v8 java.lang.Integer) = (r7v1 java.lang.Integer), (r7v9 java.lang.Integer) binds: [B:64:0x00ca, B:44:0x0092] A[DONT_GENERATE, DONT_INLINE]
  0x0094: PHI (r8v8 java.lang.Integer) = (r8v4 java.lang.Integer), (r8v1 java.lang.Integer) binds: [B:64:0x00ca, B:44:0x0092] A[DONT_GENERATE, DONT_INLINE]] */
    public static C4574gy2 f(List list, C4306fy2 c4306fy2, Xh3 xh3) {
        Integer num;
        Integer num2;
        C5911ly1 c5911ly1C;
        Set set = xh3 != null ? p : q;
        String str = xh3 != null ? (String) xh3.d : null;
        int i2 = 1;
        Integer num3 = null;
        Integer num4 = null;
        while (true) {
            int i3 = 0;
            if (i2 >= list.size()) {
                break;
            }
            String str2 = (String) list.get(i2);
            int i4 = i2 + 1;
            String str3 = (String) AbstractC6552oM.L(i4, list);
            String str4 = str3 != null ? str3 : "";
            int iK = AbstractC5868ln2.K(str2, '=', 0, false, 6);
            boolean z = AbstractC8011tn2.u(str2, "--", false) && iK > 0;
            String strSubstring = z ? str2.substring(0, iK) : str2;
            String strSubstring2 = z ? str2.substring(iK + 1) : null;
            if (set.contains(strSubstring)) {
                if (strSubstring2 != null) {
                    str4 = strSubstring2;
                }
                C5911ly1 c5911ly1C2 = c(str4);
                Integer numValueOf = c5911ly1C2 != null ? Integer.valueOf(((Number) c5911ly1C2.P).intValue()) : AbstractC7743sn2.j(10, str4);
                if (numValueOf != null && p(numValueOf.intValue()) && num3 == null) {
                    if (c5911ly1C2 != null && str == null) {
                        str = (String) c5911ly1C2.O;
                    }
                    num3 = numValueOf;
                }
                if (strSubstring2 == null) {
                    i2 = i4;
                }
            } else if (xh3 != null && r.contains(strSubstring)) {
                if (strSubstring2 != null) {
                    str4 = strSubstring2;
                }
                C5911ly1 c5911ly1C3 = c(str4);
                if (c5911ly1C3 != null) {
                    if (str == null) {
                        str = (String) c5911ly1C3.O;
                    }
                    if (num4 == null) {
                        num4 = (Integer) c5911ly1C3.P;
                    }
                } else if (str == null && str4.length() > 0 && !AbstractC8011tn2.u(str4, "-", false)) {
                    str = str4;
                }
                if (strSubstring2 == null) {
                    i2 = i4;
                }
            } else if (xh3 == null || str2.length() <= 2 || !AbstractC8011tn2.u(str2, "-p", false)) {
                c5911ly1C = c(str2);
                if (c5911ly1C == null && num4 == null) {
                    num4 = (Integer) c5911ly1C.P;
                    if (str == null) {
                        str = (String) c5911ly1C.O;
                    }
                }
            } else {
                String strA = AbstractC5868ln2.A(2, str2);
                while (true) {
                    if (i3 >= strA.length()) {
                        Integer numJ = AbstractC7743sn2.j(10, AbstractC5868ln2.A(2, str2));
                        if (numJ != null && p(numJ.intValue()) && num3 == null) {
                            num3 = numJ;
                        }
                    } else if (Character.isDigit(strA.charAt(i3))) {
                        i3++;
                    } else {
                        c5911ly1C = c(str2);
                        if (c5911ly1C == null) {
                        }
                    }
                }
            }
            i2++;
        }
        if (xh3 != null && (num2 = (Integer) xh3.c) != null) {
            num3 = num2;
        } else if (num3 == null) {
            num3 = num4 == null ? c4306fy2.b : num4;
        }
        String str5 = "127.0.0.1";
        if (num3 != null) {
            int iIntValue = num3.intValue();
            if (str == null) {
                str = "";
            }
            if (d(str) && !str.equals("0.0.0.0")) {
                str5 = str;
            }
            return new C4574gy2(str5, iIntValue, false);
        }
        if (xh3 == null || (num = (Integer) xh3.b) == null) {
            return null;
        }
        int iIntValue2 = num.intValue();
        if (str == null) {
            str = "";
        }
        if (d(str) && !str.equals("0.0.0.0")) {
            str5 = str;
        }
        return new C4574gy2(str5, iIntValue2, true);
    }

    public static final boolean h(List list, String... strArr) {
        if (list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (AbstractC0450Ei.k(strArr, (String) it.next())) {
                return true;
            }
        }
        return false;
    }

    public static ArrayList i(String str) {
        C4696hQ1 c4696hQ1;
        StringBuilder sb;
        C5766lQ1 c5766lQ1;
        char c2;
        char c3;
        String string = str;
        char c4 = '\"';
        char c5 = '\'';
        if (AbstractC5868ln2.x(string, "<<", false)) {
            StringBuilder sb2 = new StringBuilder();
            int i2 = 6;
            Iterator it = AbstractC5868ln2.d0(string, new char[]{'\n'}, 0, 6).iterator();
            loop0: while (true) {
                String str2 = null;
                while (true) {
                    if (!it.hasNext()) {
                        break loop0;
                    }
                    String str3 = (String) it.next();
                    if (str2 == null) {
                        sb2.append(str3);
                        sb2.append('\n');
                        int iL = AbstractC5868ln2.L(str3, "<<", 0, false, i2);
                        if (iL >= 0 && !str3.startsWith("<<<", iL)) {
                            String strX0 = AbstractC5868ln2.x0(str3.substring(iL + 2), '-', ' ', '\t');
                            int length = strX0.length();
                            for (int i3 = 0; i3 < length; i3++) {
                                char cCharAt = strX0.charAt(i3);
                                if (!Character.isLetterOrDigit(cCharAt) && cCharAt != '_' && cCharAt != '\'' && cCharAt != '\"') {
                                    strX0 = strX0.substring(0, i3);
                                    break;
                                }
                            }
                            String strR = AbstractC8011tn2.r(AbstractC8011tn2.r(strX0, "'", "", false), "\"", "", false);
                            if (strR.length() > 0) {
                                str2 = strR;
                            }
                        }
                        i2 = 6;
                    } else if (AbstractC2894ag3.b(AbstractC5868ln2.s0(str3).toString(), str2)) {
                    }
                }
            }
            string = sb2.toString();
        }
        ArrayList arrayList = new ArrayList();
        C5766lQ1 c5766lQ2 = new C5766lQ1();
        c5766lQ2.O = new ArrayList();
        C5766lQ1 c5766lQ3 = new C5766lQ1();
        c5766lQ3.O = new ArrayList();
        StringBuilder sb3 = new StringBuilder();
        C4696hQ1 c4696hQ2 = new C4696hQ1();
        char c6 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i4 < string.length()) {
            char cCharAt2 = string.charAt(i4);
            i4++;
            char cCharAt3 = i4 < string.length() ? string.charAt(i4) : (char) 0;
            char cCharAt4 = i4 > 0 ? string.charAt(i4 - 1) : (char) 0;
            if (c6 == c5) {
                if (cCharAt2 != c5) {
                    sb3.append(cCharAt2);
                    c2 = c6;
                    c4696hQ1 = c4696hQ2;
                    sb = sb3;
                    c5766lQ1 = c5766lQ3;
                    i4 = i4;
                    c6 = c2;
                }
                c4696hQ1 = c4696hQ2;
                sb = sb3;
                c5766lQ1 = c5766lQ3;
                c6 = 0;
            } else {
                if (c6 == c4) {
                    if (cCharAt2 == c4) {
                        c4696hQ1 = c4696hQ2;
                        sb = sb3;
                        c5766lQ1 = c5766lQ3;
                        c6 = 0;
                    } else if (cCharAt2 != '\\' || i4 >= string.length()) {
                        sb3.append(cCharAt2);
                        c2 = c6;
                        c4696hQ1 = c4696hQ2;
                        sb = sb3;
                        c5766lQ1 = c5766lQ3;
                        i4 = i4;
                        c6 = c2;
                    } else {
                        sb3.append(cCharAt3);
                    }
                } else if (cCharAt2 != '\\' || i4 >= string.length()) {
                    if (cCharAt2 == '\'' || cCharAt2 == c4) {
                        int i6 = i4;
                        c4696hQ1 = c4696hQ2;
                        sb = sb3;
                        c5766lQ1 = c5766lQ3;
                        c4696hQ1.O = true;
                        i4 = i6;
                        c6 = cCharAt2;
                    } else if (cCharAt2 == '$' && cCharAt3 == '(') {
                        i5++;
                        sb3.append(cCharAt2);
                        sb3.append(cCharAt3);
                        c4696hQ2.O = true;
                    } else if (i5 > 0) {
                        if (cCharAt2 == '(') {
                            i5++;
                        } else if (cCharAt2 == ')') {
                            i5--;
                        }
                        sb3.append(cCharAt2);
                        c4696hQ1 = c4696hQ2;
                        sb = sb3;
                        c5766lQ1 = c5766lQ3;
                    } else {
                        if (cCharAt2 == '&' && cCharAt3 == '&') {
                            c2 = c6;
                            c4696hQ1 = c4696hQ2;
                            sb = sb3;
                            j(c5766lQ2, arrayList, c5766lQ3, c4696hQ2, sb3, false);
                            c5766lQ1 = c5766lQ3;
                        } else {
                            c2 = c6;
                            StringBuilder sb4 = sb3;
                            C4696hQ1 c4696hQ3 = c4696hQ2;
                            if (cCharAt2 == '|' && cCharAt3 == '|') {
                                j(c5766lQ2, arrayList, c5766lQ3, c4696hQ3, sb4, false);
                                i4 = i4;
                                c5766lQ1 = c5766lQ3;
                                c6 = c2;
                                sb = sb4;
                                c4696hQ1 = c4696hQ3;
                            } else {
                                sb3 = sb4;
                                c4696hQ2 = c4696hQ3;
                                if (cCharAt2 == '|') {
                                    k(c5766lQ3, c5766lQ2, c4696hQ2, sb3);
                                    if (cCharAt3 == '&') {
                                        c4696hQ1 = c4696hQ2;
                                        sb = sb3;
                                        c5766lQ1 = c5766lQ3;
                                    }
                                } else {
                                    if (cCharAt2 == ';' || cCharAt2 == '\n') {
                                        i4 = i4;
                                        c4696hQ1 = c4696hQ2;
                                        sb = sb3;
                                        c5766lQ1 = c5766lQ3;
                                        j(c5766lQ2, arrayList, c5766lQ1, c4696hQ1, sb, false);
                                    } else if (cCharAt2 == '&' && (cCharAt3 == '>' || cCharAt4 == '>' || cCharAt4 == '<')) {
                                        sb3.append(cCharAt2);
                                        c4696hQ2.O = true;
                                    } else if (cCharAt2 == '&') {
                                        c4696hQ1 = c4696hQ2;
                                        sb = sb3;
                                        j(c5766lQ2, arrayList, c5766lQ3, c4696hQ2, sb3, true);
                                        c5766lQ1 = c5766lQ3;
                                    } else {
                                        i4 = i4;
                                        c4696hQ1 = c4696hQ2;
                                        sb = sb3;
                                        c5766lQ1 = c5766lQ3;
                                        if (cCharAt2 == '(' || cCharAt2 == ')') {
                                            c3 = '\t';
                                            l(c4696hQ1, c5766lQ1, sb);
                                        } else {
                                            c3 = '\t';
                                            if (cCharAt2 == ' ' || cCharAt2 == '\t' || cCharAt2 == '\r') {
                                                l(c4696hQ1, c5766lQ1, sb);
                                            } else {
                                                sb.append(cCharAt2);
                                                c4696hQ1.O = true;
                                            }
                                        }
                                    }
                                    i4 = i4;
                                    c6 = c2;
                                }
                                c4696hQ1 = c4696hQ2;
                                sb = sb3;
                                c5766lQ1 = c5766lQ3;
                                i4 = i4;
                                c6 = c2;
                            }
                        }
                        c6 = c2;
                    }
                } else if (cCharAt3 != '\n') {
                    sb3.append(cCharAt3);
                    c4696hQ2.O = true;
                }
                i4 = i4;
                c4696hQ1 = c4696hQ2;
                sb = sb3;
                c5766lQ1 = c5766lQ3;
            }
            i4++;
            c5766lQ3 = c5766lQ1;
            c4696hQ2 = c4696hQ1;
            sb3 = sb;
            c4 = '\"';
            c5 = '\'';
        }
        j(c5766lQ2, arrayList, c5766lQ3, c4696hQ2, sb3, false);
        return arrayList;
    }

    public static final void j(C5766lQ1 c5766lQ1, ArrayList arrayList, C5766lQ1 c5766lQ2, C4696hQ1 c4696hQ1, StringBuilder sb, boolean z) {
        k(c5766lQ2, c5766lQ1, c4696hQ1, sb);
        if (!((Collection) c5766lQ1.O).isEmpty()) {
            arrayList.add(new C4038ey2((List) c5766lQ1.O, z));
        }
        c5766lQ1.O = new ArrayList();
    }

    public static final void k(C5766lQ1 c5766lQ1, C5766lQ1 c5766lQ2, C4696hQ1 c4696hQ1, StringBuilder sb) {
        l(c4696hQ1, c5766lQ1, sb);
        if (!((Collection) c5766lQ1.O).isEmpty()) {
            ((ArrayList) c5766lQ2.O).add(c5766lQ1.O);
        }
        c5766lQ1.O = new ArrayList();
    }

    public static final void l(C4696hQ1 c4696hQ1, C5766lQ1 c5766lQ1, StringBuilder sb) {
        if (c4696hQ1.O) {
            ((ArrayList) c5766lQ1.O).add(sb.toString());
        }
        sb.setLength(0);
        c4696hQ1.O = false;
    }

    public static Xh3 m(Integer num) {
        return new Xh3(2, num, (Integer) null, 12);
    }

    public static /* synthetic */ Xh3 n(C5108iy2 c5108iy2) {
        c5108iy2.getClass();
        return m(null);
    }

    public static boolean o(String str, char c2) {
        return str.length() >= 2 && str.charAt(0) == '-' && str.charAt(1) != '-' && !Character.isDigit(str.charAt(1)) && AbstractC5868ln2.K(str, c2, 0, false, 6) > 0;
    }

    public static boolean p(int i2) {
        return 1 <= i2 && i2 < 65536;
    }

    public static boolean q(List list) {
        if (list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (AbstractC2894ag3.b(str, "--watch") || AbstractC2894ag3.b(str, "--watchAll") || AbstractC8011tn2.u(str, "--watch=", false)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:79:0x01b7  */
    public final C4842hy2 a(String str) {
        C4306fy2 c4306fy2;
        C5911ly1 c5911ly1;
        Xh3 xh3G;
        Iterator it = i(str).iterator();
        C4842hy2 c4842hy2 = null;
        C4842hy2 c4842hy3 = null;
        C4842hy2 c4842hy4 = null;
        while (it.hasNext()) {
            C4038ey2 c4038ey2 = (C4038ey2) it.next();
            Q50 q50 = Q50.O;
            C4306fy2 c4306fy3 = new C4306fy2();
            C4306fy2 c4306fy4 = new C4306fy2();
            C4306fy2 c4306fy5 = new C4306fy2();
            Iterator it2 = c4038ey2.a.iterator();
            List list = q50;
            Xh3 xh3 = null;
            List list2 = null;
            List list3 = null;
            while (it2.hasNext()) {
                List listD = (List) it2.next();
                boolean z = false;
                Integer num = null;
                while (true) {
                    if (!(!listD.isEmpty())) {
                        it = it;
                        q50 = q50;
                        c4306fy2 = c4306fy5;
                        it2 = it2;
                        c5911ly1 = new C5911ly1(listD, new C4306fy2(z, num));
                        break;
                    }
                    it = it;
                    String str2 = (String) listD.get(0);
                    q50 = q50;
                    it2 = it2;
                    int iK = AbstractC5868ln2.K(str2, '=', 0, false, 6);
                    if (!AbstractC2894ag3.b(str2, "nohup")) {
                        if (!e.contains(str2)) {
                            if (iK <= 0 || Character.isDigit(str2.charAt(0))) {
                                c4306fy2 = c4306fy5;
                            } else {
                                String strSubstring = str2.substring(0, iK);
                                c4306fy2 = c4306fy5;
                                int i2 = 0;
                                while (true) {
                                    if (i2 < strSubstring.length()) {
                                        char cCharAt = strSubstring.charAt(i2);
                                        if (!Character.isLetterOrDigit(cCharAt) && cCharAt != '_') {
                                        }
                                        i2++;
                                        strSubstring = strSubstring;
                                    } else {
                                        if (str2.substring(0, iK).equals("PORT")) {
                                            Integer numJ = AbstractC7743sn2.j(10, str2.substring(iK + 1));
                                            if (numJ == null || !p(numJ.intValue())) {
                                                numJ = null;
                                            }
                                            num = numJ;
                                        }
                                        listD = AbstractC6552oM.D(listD, 1);
                                        c4306fy5 = c4306fy2;
                                    }
                                }
                            }
                            c5911ly1 = new C5911ly1(listD, new C4306fy2(z, num));
                            break;
                        }
                        listD = AbstractC6552oM.D(listD, 1);
                        for (boolean z2 = true; (listD.isEmpty() ^ z2) && AbstractC8011tn2.u((String) listD.get(0), "-", false); z2 = true) {
                            listD = AbstractC6552oM.D(listD, (AbstractC2894ag3.b(listD.get(0), "-n") || AbstractC2894ag3.b(listD.get(0), "-u") || AbstractC2894ag3.b(listD.get(0), "-c")) ? 2 : 1);
                        }
                    } else {
                        listD = AbstractC6552oM.D(listD, 1);
                        z = true;
                    }
                }
                List list4 = (List) c5911ly1.O;
                C4306fy2 c4306fy6 = (C4306fy2) c5911ly1.P;
                if (list4.isEmpty()) {
                    c4306fy5 = c4306fy2;
                } else {
                    if (list3 == null) {
                        list3 = list4;
                        c4306fy5 = c4306fy6;
                    } else {
                        c4306fy5 = c4306fy2;
                    }
                    if (c4306fy6.a && list2 == null) {
                        list2 = list4;
                        c4306fy4 = c4306fy6;
                    }
                    if (xh3 == null && (xh3G = g(0, list4)) != null) {
                        list = list4;
                        c4306fy3 = c4306fy6;
                        xh3 = xh3G;
                    }
                }
            }
            Iterator it3 = it;
            Q50 q51 = q50;
            C4306fy2 c4306fy7 = c4306fy5;
            if (xh3 != null) {
                if (c4842hy2 == null) {
                    c4842hy2 = new C4842hy2(xh3.a, f(list, c4306fy3, xh3));
                }
            } else if (list2 != null) {
                if (c4842hy3 == null) {
                    c4842hy3 = new C4842hy2(5, f(list2, c4306fy4, null));
                }
            } else if (c4038ey2.b && c4842hy4 == null) {
                if (list3 == null) {
                    list3 = q51;
                }
                c4842hy4 = new C4842hy2(6, f(list3, c4306fy7, null));
            }
            it = it3;
        }
        if (c4842hy2 != null) {
            return c4842hy2;
        }
        if (c4842hy3 == null) {
            return c4842hy4 == null ? b : c4842hy4;
        }
        return c4842hy3;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x00e1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:65:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:67:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:68:0x00eb  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0086, code lost:
    
        if (r1.equals("run") != false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x008e, code lost:
    
        if (r1.equals("run-script") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0090, code lost:
    
        r10 = (java.lang.String) defpackage.AbstractC6552oM.L(1, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0096, code lost:
    
        if (r10 == null) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0098, code lost:
    
        r1 = r10.toLowerCase(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x009e, code lost:
    
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x009f, code lost:
    
        if (r1 != null) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00a1, code lost:
    
        r1 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00a9, code lost:
    
        if (defpackage.C5108iy2.n.contains(r1) != false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00ab, code lost:
    
        r10 = defpackage.C5108iy2.o;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00af, code lost:
    
        if ((r10 instanceof java.util.Collection) == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00b5, code lost:
    
        if (r10.isEmpty() == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00b8, code lost:
    
        r10 = r10.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00c0, code lost:
    
        if (r10.hasNext() == false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00cc, code lost:
    
        if (defpackage.AbstractC8011tn2.u(r1, (java.lang.String) r10.next(), false) == false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00cf, code lost:
    
        if (r11 == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00d3, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00d8, code lost:
    
        return m(null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:?, code lost:
    
        return r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.Xh3 e(int r10, java.lang.String r11, java.util.List r12) {
        /*
            Method dump skipped, instruction units count: 250
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C5108iy2.e(int, java.lang.String, java.util.List):Xh3");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x03b5, code lost:
    
        if (q(r7) != false) goto L203;
     */
    /* JADX WARN: Code restructure failed: missing block: B:249:0x0468, code lost:
    
        if (r2 != false) goto L203;
     */
    /* JADX WARN: Code restructure failed: missing block: B:257:0x0488, code lost:
    
        if (h(r7, "-f", "--follow") != false) goto L203;
     */
    /* JADX WARN: Code restructure failed: missing block: B:262:0x04a4, code lost:
    
        if (h(r7, "-d", "-t", "-c", "-g") != false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:269:0x04be, code lost:
    
        if (h(r7, "-d", "-t", "-c", "-g") == false) goto L203;
     */
    /* JADX WARN: Code restructure failed: missing block: B:274:0x04d6, code lost:
    
        if (h(r7, r23, "--monitor") != false) goto L203;
     */
    /* JADX WARN: Code restructure failed: missing block: B:307:0x0553, code lost:
    
        if (defpackage.AbstractC2894ag3.b(r8, "inf") == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:333:0x05ae, code lost:
    
        if (r1 != false) goto L308;
     */
    /* JADX WARN: Code restructure failed: missing block: B:338:0x05c0, code lost:
    
        if (defpackage.AbstractC2894ag3.b(r8, "false") != false) goto L308;
     */
    /* JADX WARN: Code restructure failed: missing block: B:511:0x08dd, code lost:
    
        if (defpackage.AbstractC2894ag3.b(r8, "watch") == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:531:0x093d, code lost:
    
        if (r3.equals("notebook") == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:534:0x0947, code lost:
    
        if (r3.equals("hypercorn") == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:537:0x0951, code lost:
    
        if (r3.equals("jupyterlab") == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:540:0x095b, code lost:
    
        if (r3.equals("http.server") == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:543:0x0966, code lost:
    
        if (r3.equals("waitress") == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:546:0x0970, code lost:
    
        if (r3.equals("SimpleHTTPServer") == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:548:0x0974, code lost:
    
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:550:0x097b, code lost:
    
        if (r4 >= r1.size()) goto L693;
     */
    /* JADX WARN: Code restructure failed: missing block: B:551:0x097d, code lost:
    
        r5 = (java.lang.String) r1.get(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:552:0x0989, code lost:
    
        if (defpackage.C5108iy2.s.contains(r5) == false) goto L694;
     */
    /* JADX WARN: Code restructure failed: missing block: B:553:0x098b, code lost:
    
        r4 = r4 + 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:555:0x0992, code lost:
    
        if (r5.length() <= 0) goto L568;
     */
    /* JADX WARN: Code restructure failed: missing block: B:557:0x0999, code lost:
    
        if (r5.length() > 5) goto L568;
     */
    /* JADX WARN: Code restructure failed: missing block: B:558:0x099b, code lost:
    
        r6 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:560:0x09a0, code lost:
    
        if (r6 >= r5.length()) goto L696;
     */
    /* JADX WARN: Code restructure failed: missing block: B:562:0x09aa, code lost:
    
        if (java.lang.Character.isDigit(r5.charAt(r6)) != false) goto L564;
     */
    /* JADX WARN: Code restructure failed: missing block: B:564:0x09ad, code lost:
    
        r6 = r6 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:565:0x09b0, code lost:
    
        r1 = java.lang.Integer.parseInt(r5);
        r4 = java.lang.Integer.valueOf(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:566:0x09bc, code lost:
    
        if (p(r1) == false) goto L569;
     */
    /* JADX WARN: Code restructure failed: missing block: B:568:0x09bf, code lost:
    
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:569:0x09c2, code lost:
    
        r4 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:570:0x09c3, code lost:
    
        r3 = new defpackage.Xh3(2, (java.lang.Integer) 8000, r4, 8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:578:0x09ea, code lost:
    
        if (r3.equals("uvicorn") == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:587:0x0a0c, code lost:
    
        if (r3.equals("aiohttp.web") == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:601:0x0a47, code lost:
    
        if (r3.equals("gunicorn") == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:604:0x0a4e, code lost:
    
        if (r3.equals("jupyter") == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:608:0x0a61, code lost:
    
        if (r3.equals("daphne") == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:756:?, code lost:
    
        return m(8080);
     */
    /* JADX WARN: Code restructure failed: missing block: B:759:?, code lost:
    
        return m(8888);
     */
    /* JADX WARN: Code restructure failed: missing block: B:760:?, code lost:
    
        return m(8000);
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.Xh3 g(int r26, java.util.List r27) {
        /*
            Method dump skipped, instruction units count: 2842
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C5108iy2.g(int, java.util.List):Xh3");
    }
}
