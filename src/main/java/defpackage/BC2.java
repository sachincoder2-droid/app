package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class BC2 {
    public static volatile InterfaceC0139Bi0 c;
    public static final Set a = B52.i("search_web", "find_tool", "get_current_time", "read_screen_elements", "get_weather", "get_battery_status");
    public static volatile C0991Jn0 b = new C0991Jn0(Q50.O);
    public static final AtomicInteger d = new AtomicInteger(0);
    public static final List e = AbstractC6820pM.i("call", "function", "tool", "respon", "repons", "result", "declar", "output");
    public static final List f = AbstractC6820pM.i("respon", "repons", "result", "output");
    public static final Set g = B52.i("call", "calling", "function", "function_", "functioncall", "function_call", "tool_code", "tool_call", "tool", "to");
    public static final List h = AbstractC6820pM.i("<tool_code>", "</tool_code>", "<tool_call>", "</tool_call>", "<function_calls>", "</function_calls>", "<tool_name>", "{tool_code}");
    public static final List i = AbstractC6820pM.i("whatsapp", "youtube", "phonepe", "chatgpt", "capcut", "tradingview", "linkedin", "paypal", "tiktok", "iphone", "ipad", "icloud", "gpay", "jiosaavn", "jiocinema", "jiohotstar", "makemytrip", "freefire", "playstore", "powerpoint", "javascript", "github", "openai", "deepseek", "paytm", "bookmyshow", "truecaller", "sharechat", "pubg", "macbook", "airpods", "onedrive", "onenote", "mxplayer", "kinemaster", "picsart", "inshot", "blinkit", "bigbasket", "irctc", "digilocker", "tataplay", "gamepad", "wifi");

    public static void a(int i2, int i3, String str, StringBuilder sb) {
        if (sb.length() > 0 && !Qg3.j(AbstractC5868ln2.N(sb)) && i2 < i3 && !Qg3.j(str.charAt(i2))) {
            sb.append(' ');
        }
        sb.append((CharSequence) str, i2, i3);
    }

    public static boolean b(char c2) {
        return ('a' <= c2 && c2 < '{') || ('A' <= c2 && c2 < '[');
    }

    public static boolean c(String str) {
        if (!AbstractC2894ag3.b(str, "cal")) {
            List list = e;
            if ((list instanceof Collection) && list.isEmpty()) {
                return false;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (AbstractC5868ln2.x(str, (String) it.next(), false)) {
                }
            }
            return false;
        }
        return true;
    }

    public static Integer d(int i2, String str) {
        int iMin = Math.min(str.length(), i2 + 400);
        int i3 = 0;
        while (i2 < iMin) {
            char cCharAt = str.charAt(i2);
            if (cCharAt == '(') {
                i3++;
            } else if (cCharAt == ')') {
                i3--;
                if (i3 == 0) {
                    return Integer.valueOf(i2);
                }
            } else if (cCharAt == '\n') {
                return null;
            }
            i2++;
        }
        return null;
    }

    public static String e(C0991Jn0 c0991Jn0, String str, boolean z) {
        AC2 ac2;
        int i2;
        if (!l(str)) {
            return str;
        }
        List listJ = j(c0991Jn0, str, z);
        int length = -1;
        if (z) {
            int length2 = str.length();
            int i3 = length2;
            while (i3 > 0 && h(str.charAt(i3 - 1))) {
                i3--;
            }
            String strSubstring = str.substring(i3, length2);
            if (strSubstring.length() <= 0 || (!((HashSet) c0991Jn0.Q).contains(strSubstring) && (((HashSet) c0991Jn0.R).contains(strSubstring) || ((HashSet) c0991Jn0.Q).size() == 0))) {
                if (i3 > 0 && str.charAt(i3 - 1) == '`') {
                    i3--;
                }
                if (i3 > 0 && str.charAt(i3 - 1) == ' ' && strSubstring.length() > 0) {
                    i3--;
                }
                int i4 = 0;
                while (i3 > 0 && str.charAt(i3 - 1) == ':' && i4 < 2) {
                    i3--;
                    i4++;
                }
                if (i4 != 0) {
                    int i5 = i3;
                    while (i5 > 0) {
                        int i6 = i5 - 1;
                        if ((!b(str.charAt(i6)) && str.charAt(i6) != '_') || i3 - i5 >= 24) {
                            break;
                        }
                        i5--;
                    }
                    if (c(str.substring(i5, i3).toLowerCase(Locale.ROOT))) {
                        length = i5;
                    }
                }
            }
        }
        if (listJ.isEmpty() && length < 0) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str.length());
        if (length < 0) {
            length = str.length();
        }
        Iterator it = listJ.iterator();
        int iMax = 0;
        while (it.hasNext() && (i2 = (ac2 = (AC2) it.next()).a) < length) {
            if (i2 > iMax) {
                a(iMax, i2, str, sb);
            }
            iMax = Math.max(iMax, Math.min(ac2.b, length));
        }
        if (iMax < length) {
            a(iMax, length, str, sb);
        }
        StringBuilder sb2 = new StringBuilder(sb.length());
        boolean z2 = false;
        for (int i7 = 0; i7 < sb.length(); i7++) {
            char cCharAt = sb.charAt(i7);
            if (cCharAt == ' ' || cCharAt == '\t') {
                if (!z2) {
                    sb2.append(' ');
                }
                z2 = true;
            } else {
                sb2.append(cCharAt);
                z2 = false;
            }
        }
        return AbstractC6494o8.l(sb2);
    }

    public static void f(Exception exc) {
        if (d.incrementAndGet() <= 3) {
            try {
                InterfaceC0139Bi0 interfaceC0139Bi0 = c;
                if (interfaceC0139Bi0 != null) {
                    interfaceC0139Bi0.k(exc);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static boolean g(int i2, String str, int i3) {
        char cCharAt;
        int i4 = i2;
        while (i4 < i3 && (('a' <= (cCharAt = str.charAt(i4)) && cCharAt < '{') || str.charAt(i4) == '_')) {
            i4++;
        }
        if (i4 <= i2 || i4 >= i3 || str.charAt(i4) != ':') {
            return false;
        }
        return (i4 - i2 <= 12) | AbstractC5868ln2.y(str.substring(i2, i4), '_');
    }

    public static boolean h(char c2) {
        return ('a' <= c2 && c2 < '{') || ('0' <= c2 && c2 < ':') || c2 == '_';
    }

    /* JADX WARN: Code duplicated, block: B:36:0x006e  */
    public static int i(int i2, int i3, String str, boolean z) {
        char cCharAt;
        int i4 = i3 - 1;
        int i5 = i2;
        int i6 = i5;
        while (i5 < i4) {
            if (str.charAt(i5) == ',') {
                int i7 = i5 + 1;
                if (g(i7, str, i3)) {
                    i6 = i7;
                }
            }
            i5++;
        }
        int i8 = i6 + 1;
        while (true) {
            if (i8 >= i3) {
                if (z) {
                    return i3;
                }
                while (i6 < i4) {
                    char cCharAt2 = str.charAt(i6);
                    if (cCharAt2 == '\n') {
                        return i6 + 1;
                    }
                    if ((cCharAt2 == ',' || cCharAt2 == '.' || cCharAt2 == '?' || cCharAt2 == '!' || cCharAt2 == 2404) && str.charAt(i6 + 1) == ' ') {
                        if (cCharAt2 == ',') {
                            int i9 = i6 + 2;
                            if (g(i9, str, i3)) {
                                i6 = i9;
                            }
                        }
                        return i6 + 2;
                    }
                    i6++;
                }
                return i3;
            }
            char cCharAt3 = str.charAt(i8);
            char cCharAt4 = str.charAt(i8 - 1);
            boolean z2 = 'A' <= cCharAt3 && cCharAt3 < '[';
            if (cCharAt4 != '\"' && cCharAt4 != '\'') {
                if (!z2) {
                }
                if (!z2) {
                }
                if (!z2) {
                }
            } else if (i8 >= 2) {
                int i10 = i8 - 2;
                if (str.charAt(i10) != ' ' && str.charAt(i10) != ':' && str.charAt(i10) != ',' && str.charAt(i10) != '{' && str.charAt(i10) != '(') {
                    if (!z2 && '0' <= cCharAt4 && cCharAt4 < ':') {
                        int i11 = i8 + 1;
                        if (i11 < str.length() && 'a' <= (cCharAt = str.charAt(i11)) && cCharAt < '{') {
                            return i8;
                        }
                    } else {
                        if (!z2 && (('a' <= cCharAt4 && cCharAt4 < '{') || AbstractC5868ln2.y(".!?)\"'", cCharAt4))) {
                            int i12 = i8;
                            while (i12 > 0 && b(str.charAt(i12 - 1))) {
                                i12--;
                            }
                            int i13 = i8;
                            while (i13 < str.length() && b(str.charAt(i13))) {
                                i13++;
                            }
                            String lowerCase = str.substring(i12, i13).toLowerCase(Locale.ROOT);
                            List<String> list = i;
                            if (!(list instanceof Collection) || !list.isEmpty()) {
                                for (String str2 : list) {
                                    if (!AbstractC8011tn2.u(lowerCase, str2, false) || i8 - i12 >= str2.length()) {
                                    }
                                }
                            }
                            return i8;
                        }
                        if ((!z2 && ((2304 <= cCharAt4 && cCharAt4 < 3456) || (1536 <= cCharAt4 && cCharAt4 < 1792))) || (((2304 <= cCharAt3 && cCharAt3 < 3456) || (1536 <= cCharAt3 && cCharAt3 < 1792)) && (b(cCharAt4) || (('0' <= cCharAt4 && cCharAt4 < ':') || AbstractC5868ln2.y(".!?)\"'", cCharAt4))))) {
                            return i8;
                        }
                    }
                }
            } else {
                continue;
            }
            i8++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:110:0x018d A[EDGE_INSN: B:110:0x018d->B:111:0x018f BREAK  A[LOOP:4: B:105:0x0177->B:443:?]] */
    /* JADX WARN: Code duplicated, block: B:134:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:167:0x0255  */
    /* JADX WARN: Code duplicated, block: B:175:0x0279 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:179:0x0280  */
    /* JADX WARN: Code duplicated, block: B:197:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:209:0x02f1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:371:0x05a0  */
    /* JADX WARN: Code duplicated, block: B:376:0x05af  */
    /* JADX WARN: Code duplicated, block: B:379:0x05c9  */
    /* JADX WARN: Code duplicated, block: B:382:0x05ce A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:386:0x05d6  */
    /* JADX WARN: Code duplicated, block: B:406:0x0658 A[PHI: r5
  0x0658: PHI (r5v5 int) = (r5v4 int), (r5v4 int), (r5v4 int), (r5v7 int) binds: [B:399:0x0631, B:401:0x063a, B:403:0x063e, B:405:0x0656] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:425:0x0319 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:429:0x0310 A[SYNTHETIC] */
    public static List j(C0991Jn0 c0991Jn0, String str, boolean z) {
        String str2;
        String str3;
        int iL;
        int i2;
        Object next;
        Iterator it;
        boolean z2;
        int i3;
        int i4;
        String strSubstring;
        boolean z3;
        boolean z4;
        String str4;
        int i5;
        String str5;
        int i6;
        String str6;
        boolean z5;
        String str7;
        Set set;
        char c2;
        int i7;
        int i8;
        boolean z6;
        int i9;
        int i10;
        C8122uC2 c8122uC2;
        int i11;
        int length;
        boolean z7;
        String str8;
        boolean z8;
        char c3;
        int i12;
        C8122uC2 c8122uC3;
        Integer numD;
        String strSubstring2;
        String strSubstring3;
        if (!l(str)) {
            return Q50.O;
        }
        int length2 = str.length();
        ArrayList arrayList = new ArrayList();
        int i13 = 0;
        while (true) {
            int i14 = -1;
            String str9 = "";
            str2 = "to";
            C8122uC2 c8122uC4 = null;
            if (i13 >= length2) {
                break;
            }
            char cCharAt = str.charAt(i13);
            if ('a' > cCharAt || cCharAt >= '{' || (i13 != 0 && m(str.charAt(i13 - 1)))) {
                i9 = length2;
                i13++;
                length2 = i9;
            } else {
                int i15 = i13 + 1;
                while (i15 < length2 && h(str.charAt(i15))) {
                    i15++;
                }
                int length3 = str.length();
                String strSubstring4 = str.substring(i13, i15);
                boolean z9 = i13 > 0 && str.charAt(i13 + (-1)) == '`';
                int iMin = z9 ? i13 - 1 : i13;
                int i16 = (iMin <= 0 || str.charAt(iMin + (-1)) != ' ') ? iMin : iMin - 1;
                int i17 = 0;
                while (i16 > 0 && str.charAt(i16 - 1) == ':' && i17 < 2) {
                    i16--;
                    i17++;
                }
                if (i17 > 0) {
                    int i18 = i16;
                    while (i18 > 0) {
                        int i19 = i18 - 1;
                        if ((!b(str.charAt(i19)) && str.charAt(i19) != '_') || i16 - i18 >= 24) {
                            break;
                        }
                        i18--;
                    }
                    String lowerCase = str.substring(i18, i16).toLowerCase(Locale.ROOT);
                    if ((lowerCase.equals("tool") || lowerCase.equals("name")) && i18 > 0) {
                        int i20 = i18 - 1;
                        i9 = length2;
                        i10 = i15;
                        if (str.charAt(i20) == ',' || str.charAt(i20) == '{' || (str.charAt(i20) == ' ' && i18 > 1 && str.charAt(i18 - 2) == ',')) {
                            c8122uC2 = c8122uC4;
                            if (c8122uC2 != null) {
                                arrayList.add(c8122uC2);
                                i13 = c8122uC2.c;
                                length2 = i9;
                            } else {
                                length2 = i9;
                                i13 = i10;
                            }
                        }
                    } else {
                        i9 = length2;
                        i10 = i15;
                    }
                    if (lowerCase.equals("to") && i18 >= 5 && str.startsWith("call ", i18 - 5) && (i18 == 5 || !m(str.charAt(i18 - 6)))) {
                        i18 -= 5;
                        lowerCase = "call";
                    }
                    str9 = lowerCase;
                    if (c(str9) || (str9.length() > 0 && i16 + i17 == iMin && !z9)) {
                        i14 = i18;
                    }
                    if (c(str9)) {
                        iMin = i18;
                    }
                } else {
                    i9 = length2;
                    i10 = i15;
                }
                int i21 = i14;
                String str10 = str9;
                boolean z10 = i17 > 0 && c(str10);
                if (i17 <= 0) {
                    i11 = 1;
                    break;
                }
                List list = f;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it2 = list.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            i11 = 1;
                            break;
                        }
                        if (AbstractC5868ln2.x(str10, (String) it2.next(), false)) {
                            i11 = 2;
                            break;
                        }
                    }
                } else {
                    i11 = 1;
                    break;
                }
                boolean z11 = i17 == 0 && !z9 && i13 >= 12 && str.startsWith("default_api.", i13 + (-12));
                boolean zContains = ((HashSet) c0991Jn0.Q).contains(strSubstring4);
                HashSet hashSet = (HashSet) c0991Jn0.Q;
                int i22 = c0991Jn0.P;
                if (zContains || !z10) {
                    length = i10;
                } else {
                    int iMin2 = Math.min(strSubstring4.length(), i22);
                    while (true) {
                        if (iMin2 < 4) {
                            strSubstring3 = null;
                            break;
                        }
                        strSubstring3 = strSubstring4.substring(0, iMin2);
                        if (hashSet.contains(strSubstring3) && AbstractC5868ln2.y(strSubstring3, '_')) {
                            break;
                        }
                        iMin2--;
                    }
                    if (strSubstring3 != null) {
                        length = strSubstring3.length() + i13;
                        strSubstring4 = strSubstring3;
                        zContains = true;
                    } else {
                        length = i10;
                    }
                }
                int i23 = (length >= length3 || str.charAt(length) != ' ') ? length : length + 1;
                char cCharAt2 = i23 < length3 ? str.charAt(i23) : ' ';
                if (zContains || cCharAt2 != '{') {
                    z7 = zContains;
                } else {
                    int iMax = Math.max(1, strSubstring4.length() - i22);
                    while (true) {
                        if (iMax > strSubstring4.length() - 6) {
                            z7 = zContains;
                            strSubstring2 = null;
                            break;
                        }
                        strSubstring2 = strSubstring4.substring(iMax);
                        if (hashSet.contains(strSubstring2)) {
                            z7 = zContains;
                            if (AbstractC5868ln2.y(strSubstring2, '_')) {
                                break;
                            }
                        } else {
                            z7 = zContains;
                        }
                        iMax++;
                        zContains = z7;
                    }
                    if (strSubstring2 != null) {
                        str8 = strSubstring2;
                        c3 = '_';
                        z8 = true;
                    }
                    boolean zY = AbstractC5868ln2.y(str8, c3);
                    if (cCharAt2 == '{' || !(z8 || (z10 && zY))) {
                        i12 = i10;
                        if (cCharAt2 != '(' && z8 && (zY || z10)) {
                            if (z10 || z11) {
                                i10 = i12;
                            } else {
                                if (i23 == 0 || str.charAt(i23 - 1) == ' ' || (numD = d(i23, str)) == null) {
                                    i10 = i12;
                                } else {
                                    String strSubstring5 = str.substring(i23 + 1, numD.intValue());
                                    if (AbstractC8011tn2.o(strSubstring5)) {
                                        i10 = i12;
                                    } else {
                                        i10 = i12;
                                        if (AbstractC5868ln2.K(strSubstring5, '=', 0, false, 6) >= 0 || AbstractC5868ln2.K(strSubstring5, '\"', 0, false, 6) >= 0 || AbstractC5868ln2.K(strSubstring5, '\'', 0, false, 6) >= 0) {
                                        }
                                    }
                                }
                                if (!z10) {
                                }
                            }
                            if (z11) {
                                int i24 = i13 - 12;
                                if (i24 >= 6) {
                                    int i25 = i13 - 18;
                                    if (str.startsWith("print(", i25)) {
                                        i24 = i25;
                                    }
                                }
                                iMin = i24;
                            }
                            c8122uC3 = new C8122uC2(iMin, i13, length, str8, i11, i23, true, z10, z11);
                        } else {
                            i10 = i12;
                            if (!z10 && zY && (z8 || ((HashSet) c0991Jn0.R).contains(str8))) {
                                c8122uC3 = new C8122uC2(iMin, i13, length, str8, i11, -1, false, true, false);
                            }
                        }
                        c8122uC4 = c8122uC3;
                    } else {
                        if (z8 && i21 >= 0) {
                            iMin = Math.min(iMin, i21);
                        }
                        c8122uC4 = new C8122uC2(iMin, i13, length, str8, i11, i23, false, z10, false);
                    }
                    c8122uC2 = c8122uC4;
                    if (c8122uC2 != null) {
                        arrayList.add(c8122uC2);
                        i13 = c8122uC2.c;
                        length2 = i9;
                    } else {
                        length2 = i9;
                        i13 = i10;
                    }
                }
                str8 = strSubstring4;
                z8 = z7;
                c3 = '_';
                boolean zY2 = AbstractC5868ln2.y(str8, c3);
                if (cCharAt2 == '{') {
                    i12 = i10;
                    if (cCharAt2 != '(') {
                        i10 = i12;
                        if (!z10) {
                        }
                    } else {
                        i10 = i12;
                        if (!z10) {
                        }
                    }
                    c8122uC4 = c8122uC3;
                } else {
                    i12 = i10;
                    if (cCharAt2 != '(') {
                        i10 = i12;
                        if (!z10) {
                        }
                    } else {
                        i10 = i12;
                        if (!z10) {
                        }
                    }
                    c8122uC4 = c8122uC3;
                }
                c8122uC2 = c8122uC4;
                if (c8122uC2 != null) {
                    arrayList.add(c8122uC2);
                    i13 = c8122uC2.c;
                    length2 = i9;
                } else {
                    length2 = i9;
                    i13 = i10;
                }
            }
        }
        int i26 = length2;
        ArrayList<AC2> arrayList2 = new ArrayList();
        Iterator it3 = arrayList.iterator();
        int i27 = 0;
        int i28 = 0;
        while (it3.hasNext()) {
            int i29 = i27 + 1;
            C8122uC2 c8122uC5 = (C8122uC2) it3.next();
            int i30 = c8122uC5.a;
            int i31 = c8122uC5.b;
            if (i30 >= i28 || i31 >= i28) {
                Iterator it4 = AbstractC6552oM.D(arrayList, i29).iterator();
                while (true) {
                    boolean zHasNext = it4.hasNext();
                    i2 = c8122uC5.c;
                    if (!zHasNext) {
                        next = null;
                        break;
                    }
                    next = it4.next();
                    C8122uC2 c8122uC6 = (C8122uC2) next;
                    if (c8122uC6.a >= i2 && (!c8122uC6.g || c8122uC6.h || c8122uC6.i)) {
                        break;
                    }
                }
                C8122uC2 c8122uC7 = (C8122uC2) next;
                int i32 = c8122uC7 != null ? c8122uC7.a : i26;
                int iMax2 = Math.max(c8122uC5.a, i28);
                int length4 = str.length();
                int i33 = c8122uC5.f;
                String str11 = "response:name";
                boolean z12 = c8122uC5.g;
                boolean z13 = c8122uC5.h;
                boolean z14 = c8122uC5.i;
                ArrayList arrayList3 = arrayList;
                int i34 = c8122uC5.e;
                if (i33 < 0) {
                    it = it3;
                    z2 = z12;
                    str4 = null;
                    str5 = i34 != 2 ? "call:name" : "response:name";
                    i5 = i2;
                    z4 = false;
                } else {
                    it = it3;
                    if (z12) {
                        Integer numD2 = d(i33, str);
                        if (numD2 != null) {
                            int iIntValue = numD2.intValue();
                            int i35 = iIntValue + 1;
                            String strSubstring6 = str.substring(i33 + 1, numD2.intValue());
                            if (!z14 || i35 >= length4) {
                                str7 = strSubstring6;
                            } else {
                                str7 = strSubstring6;
                                if (str.charAt(i35) == ')' && iMax2 < i31 - 12) {
                                    i6 = iIntValue + 2;
                                }
                                str6 = str7;
                                z5 = true;
                            }
                            i6 = i35;
                            str6 = str7;
                            z5 = true;
                        } else {
                            i6 = i(i33 + 1, i32, str, true);
                            str6 = null;
                            z5 = false;
                        }
                        i5 = i6;
                        str4 = str6;
                        z2 = z12;
                        z4 = z5;
                        str5 = (z14 || z13) ? "api.name()" : "name()";
                    } else {
                        int iMin3 = Math.min(i32, i33 + 2500);
                        int i36 = i33;
                        int i37 = -1;
                        int i38 = 0;
                        while (true) {
                            z2 = z12;
                            if (i36 >= iMin3) {
                                break;
                            }
                            char cCharAt3 = str.charAt(i36);
                            int i39 = iMin3;
                            if (cCharAt3 == '{') {
                                i38++;
                            } else if (cCharAt3 == '}' && (i38 = i38 - 1) == 0) {
                                i37 = i36;
                            }
                            if (i37 >= 0) {
                                break;
                            }
                            i36++;
                            z12 = z2;
                            iMin3 = i39;
                        }
                        int i40 = i37;
                        if (i40 >= 0) {
                            strSubstring = str.substring(i33 + 1, i40);
                            i4 = i40 + 1;
                            z3 = true;
                            i3 = 2;
                        } else {
                            i3 = 2;
                            i4 = i(i33 + 1, i32, str, i34 == 2 || (z && i32 == length4));
                            strSubstring = null;
                            z3 = false;
                        }
                        if (i34 != i3) {
                            str11 = z13 ? z3 ? "call:name{}" : "call:name{" : z3 ? "name{}" : "name{";
                        }
                        z4 = z3;
                        str4 = strSubstring;
                        i5 = i4;
                        str5 = str11;
                    }
                }
                while (i5 < length4 && str.charAt(i5) == '}') {
                    i5++;
                }
                int i41 = iMax2;
                while (true) {
                    int i42 = i41;
                    while (i42 > 0 && str.charAt(i42 - 1) == ' ') {
                        i42--;
                    }
                    int i43 = i42;
                    while (i43 > 0) {
                        int i44 = i43 - 1;
                        if (!b(str.charAt(i44)) && str.charAt(i44) != '_') {
                            break;
                        }
                        i43--;
                    }
                    String lowerCase2 = str.substring(i43, i42).toLowerCase(Locale.ROOT);
                    set = g;
                    if (i43 == i42 || !set.contains(lowerCase2) || (i43 > 0 && m(str.charAt(i43 - 1)))) {
                        break;
                    }
                    if (lowerCase2.equals(str2)) {
                        if (i43 < 5) {
                            break;
                            break;
                        }
                        z13 = z13;
                        str2 = str2;
                        i29 = i29;
                        z2 = z2;
                        if (!str.regionMatches(true, i43 - 5, "call ", 0, 5)) {
                            break;
                        }
                    } else {
                        z13 = z13;
                        str2 = str2;
                        i29 = i29;
                        z2 = z2;
                    }
                    z2 = z2;
                    i41 = i43;
                    str2 = str2;
                    i29 = i29;
                    z13 = z13;
                }
                if (i41 <= 0 || i5 >= length4) {
                    c2 = '`';
                } else {
                    int i45 = i41 - 1;
                    if (str.charAt(i45) != '[' || str.charAt(i5) != ']') {
                        c2 = '`';
                        if (str.charAt(i45) != '`' || str.charAt(i5) != '`') {
                        }
                        i8 = i5;
                        while (i8 < length4 && str.charAt(i8) == ' ') {
                            i8++;
                        }
                        if (i8 < length4 || !set.contains(AbstractC5868ln2.s0(str.substring(i8)).toString().toLowerCase(Locale.ROOT))) {
                            i28 = i5;
                        } else {
                            i28 = length4;
                        }
                        if (z2 || z14 || z13) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        arrayList2.add(new AC2(i7, i28, c8122uC5.d, c8122uC5.e, str5, z4, str4, z6));
                        str2 = str2;
                        i27 = i29;
                        arrayList = arrayList3;
                        it3 = it;
                    }
                    i5++;
                    i7 = i41 - 1;
                    i8 = i5;
                    while (i8 < length4) {
                        i8++;
                    }
                    if (i8 < length4) {
                        i28 = i5;
                    } else {
                        i28 = i5;
                    }
                    if (z2) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    arrayList2.add(new AC2(i7, i28, c8122uC5.d, c8122uC5.e, str5, z4, str4, z6));
                    str2 = str2;
                    i27 = i29;
                    arrayList = arrayList3;
                    it3 = it;
                }
                if (i5 < length4 && str.charAt(i5) == c2 && AbstractC5868ln2.y(str.substring(i41, i31), c2)) {
                    i5++;
                }
                i7 = i41;
                i8 = i5;
                while (i8 < length4) {
                    i8++;
                }
                if (i8 < length4) {
                    i28 = i5;
                } else {
                    i28 = i5;
                }
                if (z2) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                arrayList2.add(new AC2(i7, i28, c8122uC5.d, c8122uC5.e, str5, z4, str4, z6));
                str2 = str2;
                i27 = i29;
                arrayList = arrayList3;
                it3 = it;
            } else {
                i27 = i29;
            }
        }
        if (AbstractC5868ln2.K(str, '<', 0, false, 6) >= 0 || AbstractC5868ln2.x(str, "{tool_code}", false)) {
            for (String str12 : h) {
                boolean z15 = false;
                int iL2 = AbstractC5868ln2.L(str, str12, 0, false, 6);
                while (iL2 >= 0) {
                    int length5 = str12.length() + iL2;
                    if (!str12.equals("<tool_name>") || length5 > (iL = AbstractC5868ln2.L(str, "</tool_name>", length5, z15, 4)) || iL > length5 + 60) {
                        str3 = "";
                    } else {
                        String string = AbstractC5868ln2.s0(str.substring(length5, iL)).toString();
                        length5 = iL + 12;
                        if (((HashSet) c0991Jn0.Q).contains(string)) {
                            str3 = string;
                        } else {
                            str3 = "";
                        }
                    }
                    arrayList2.add(new AC2(iL2, length5, str3, 1, "tag", false, null, false));
                    z15 = false;
                    iL2 = AbstractC5868ln2.L(str, str12, length5, false, 4);
                }
            }
        }
        if (arrayList2.size() > 1) {
            AbstractC7891tM.t(arrayList2, new O92(14));
        }
        ArrayList arrayList4 = new ArrayList();
        for (AC2 ac2 : arrayList2) {
            AC2 ac3 = (AC2) AbstractC6552oM.S(arrayList4);
            if (ac3 != null) {
                int i46 = ac2.a;
                int i47 = ac3.b;
                if (i46 < i47) {
                    if (ac2.b > i47) {
                        arrayList4.set(arrayList4.size() - 1, new AC2(ac3.a, ac2.b, ac3.c, ac3.d, ac3.e, ac3.f, ac3.g, ac3.h));
                    }
                }
            }
            arrayList4.add(ac2);
        }
        return arrayList4;
    }

    public static String k(String str, int i2, boolean z) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        try {
            return e(b, str, z);
        } catch (Exception e2) {
            f(e2);
            return str;
        }
    }

    public static boolean l(String str) {
        return AbstractC5868ln2.K(str, '_', 0, false, 6) >= 0 || AbstractC5868ln2.K(str, '{', 0, false, 6) >= 0 || AbstractC5868ln2.x(str, "call:", false) || AbstractC5868ln2.x(str, "<tool", false) || AbstractC5868ln2.x(str, "<function", false) || AbstractC5868ln2.x(str, "function:", false) || AbstractC5868ln2.x(str, "tool:", false) || AbstractC5868ln2.x(str, "response:", false);
    }

    public static boolean m(char c2) {
        return b(c2) || ('0' <= c2 && c2 < ':') || c2 == '_';
    }
}
