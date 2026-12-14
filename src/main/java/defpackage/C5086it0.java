package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: it0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C5086it0 {
    public String a;
    public String d;
    public final ArrayList f;
    public ArrayList g;
    public String h;
    public String b = "";
    public String c = "";
    public int e = -1;

    public C5086it0() {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        arrayList.add("");
    }

    public final C5354jt0 a() {
        ArrayList arrayList;
        String str = this.a;
        if (str == null) {
            throw new IllegalStateException("scheme == null");
        }
        String strO = C8770wd3.O(this.b, 0, 0, false, 7);
        String strO2 = C8770wd3.O(this.c, 0, 0, false, 7);
        String str2 = this.d;
        if (str2 == null) {
            throw new IllegalStateException("host == null");
        }
        int iB = b();
        ArrayList arrayList2 = this.f;
        ArrayList arrayList3 = new ArrayList(AbstractC7088qM.r(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(C8770wd3.O((String) it.next(), 0, 0, false, 7));
        }
        ArrayList<String> arrayList4 = this.g;
        if (arrayList4 != null) {
            arrayList = new ArrayList(AbstractC7088qM.r(arrayList4, 10));
            for (String str3 : arrayList4) {
                arrayList.add(str3 != null ? C8770wd3.O(str3, 0, 0, true, 3) : null);
            }
        } else {
            arrayList = null;
        }
        String str4 = this.h;
        return new C5354jt0(str, strO, strO2, str2, iB, arrayList3, arrayList, str4 != null ? C8770wd3.O(str4, 0, 0, false, 7) : null, toString());
    }

    public final int b() {
        int i = this.e;
        if (i != -1) {
            return i;
        }
        String str = this.a;
        if (str.equals("http")) {
            return 80;
        }
        return str.equals("https") ? 443 : -1;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0227  */
    /* JADX WARN: Code duplicated, block: B:107:0x022f  */
    /* JADX WARN: Code duplicated, block: B:110:0x0234  */
    /* JADX WARN: Code duplicated, block: B:113:0x023f  */
    /* JADX WARN: Code duplicated, block: B:120:0x0255  */
    /* JADX WARN: Code duplicated, block: B:129:0x028d  */
    /* JADX WARN: Code duplicated, block: B:132:0x0293  */
    /* JADX WARN: Code duplicated, block: B:133:0x029b  */
    /* JADX WARN: Code duplicated, block: B:135:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:137:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:138:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:140:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:141:0x02df  */
    /* JADX WARN: Code duplicated, block: B:200:0x040d  */
    /* JADX WARN: Code duplicated, block: B:230:0x0245 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:231:0x024b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:233:0x0247 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:234:0x023c A[EDGE_INSN: B:234:0x023c->B:112:0x023c BREAK  A[LOOP:4: B:108:0x0231->B:236:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:4:0x0024  */
    /* JADX WARN: Code duplicated, block: B:77:0x015c  */
    /* JADX WARN: Code duplicated, block: B:80:0x0169  */
    /* JADX WARN: Code duplicated, block: B:82:0x016f  */
    /* JADX WARN: Instruction removed from duplicated block: B:133:0x029b, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:200:0x040d, please report this as an issue */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 3 */
    public final void c(C5354jt0 c5354jt0, String str) {
        int i;
        int i2;
        String str2;
        String str3;
        char c;
        char c2;
        int i3;
        int iF;
        char cCharAt;
        int i4;
        ArrayList arrayList;
        int i5;
        int i6;
        int i7;
        int i8;
        char c3;
        int i9;
        int i10;
        int i11;
        String str4;
        int i12;
        int i13;
        int i14;
        int i15;
        char cCharAt2;
        int i16;
        int i17;
        char c4;
        ArrayList arrayList2;
        char cCharAt3;
        byte[] bArr = AbstractC5471kJ2.a;
        int iN = AbstractC5471kJ2.n(0, str, str.length());
        int iO = AbstractC5471kJ2.o(iN, str, str.length());
        if (iO - iN < 2) {
            i = -1;
            break;
        }
        char cCharAt4 = str.charAt(iN);
        if ((AbstractC2894ag3.c(cCharAt4, 97) < 0 || AbstractC2894ag3.c(cCharAt4, 122) > 0) && (AbstractC2894ag3.c(cCharAt4, 65) < 0 || AbstractC2894ag3.c(cCharAt4, 90) > 0)) {
            i = -1;
            break;
        }
        int i18 = iN + 1;
        while (true) {
            if (i18 >= iO) {
                i = -1;
                break;
            }
            char cCharAt5 = str.charAt(i18);
            if (('a' > cCharAt5 || cCharAt5 >= '{') && (('A' > cCharAt5 || cCharAt5 >= '[') && !(('0' <= cCharAt5 && cCharAt5 < ':') || cCharAt5 == '+' || cCharAt5 == '-' || cCharAt5 == '.'))) {
                if (cCharAt5 != ':') {
                    i18 = -1;
                }
                i = i18;
                break;
            }
            i18++;
        }
        if (i != -1) {
            i2 = 1;
            str2 = "https";
            str3 = "http";
            int i19 = i;
            if (AbstractC8011tn2.p(iN, 0, 6, str, "https:", true)) {
                this.a = str2;
                iN += 6;
            } else {
                if (!AbstractC8011tn2.p(iN, 0, 5, str, "http:", true)) {
                    throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but was '" + str.substring(0, i19) + '\'');
                }
                this.a = str3;
                iN += 5;
            }
        } else {
            i2 = 1;
            str2 = "https";
            str3 = "http";
            if (c5354jt0 == null) {
                throw new IllegalArgumentException(AbstractC1329Mu.h("Expected URL scheme 'http' or 'https' but no scheme was found for ", str.length() > 6 ? AbstractC5868ln2.p0(6, str).concat("...") : str));
            }
            this.a = c5354jt0.a;
        }
        int i20 = iN;
        int i21 = 0;
        while (true) {
            c = '/';
            c2 = '\\';
            if (i20 >= iO || !((cCharAt3 = str.charAt(i20)) == '\\' || cCharAt3 == '/')) {
                break;
            }
            i21++;
            i20++;
        }
        ArrayList arrayList3 = this.f;
        char c5 = '?';
        char c6 = '#';
        if (i21 >= 2 || c5354jt0 == null) {
            i3 = iN + i21;
            int i22 = 0;
            int i23 = 0;
            while (true) {
                iF = AbstractC5471kJ2.f(i3, iO, str, "@/\\?#");
                if (iF != iO) {
                    cCharAt = str.charAt(iF);
                } else {
                    cCharAt = 65535;
                }
                if (cCharAt == 65535 || cCharAt == c6 || cCharAt == c || cCharAt == c2 || cCharAt == c5) {
                    break;
                }
                if (cCharAt == '@') {
                    if (i22 == 0) {
                        int iG = AbstractC5471kJ2.g(str, ':', i3, iF);
                        i16 = iF;
                        String strS = C8770wd3.s(str, i3, iG, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, 240);
                        if (i23 != 0) {
                            strS = AbstractC1329Mu.i(this.b, "%40", strS, new StringBuilder());
                        }
                        this.b = strS;
                        if (iG != i16) {
                            this.c = C8770wd3.s(str, iG + 1, i16, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, 240);
                            i17 = i2;
                        } else {
                            i17 = i22;
                        }
                        i22 = i17;
                        i23 = i2;
                    } else {
                        i16 = iF;
                        this.c += "%40" + C8770wd3.s(str, i3, i16, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, 240);
                    }
                    i3 = i16 + 1;
                    arrayList3 = arrayList3;
                    c6 = '#';
                    c5 = '?';
                    c2 = '\\';
                    c = '/';
                }
            }
            i4 = iF;
            arrayList = arrayList3;
            i5 = i3;
            while (true) {
                if (i5 >= i4) {
                    i6 = i2;
                    i7 = i4;
                    break;
                }
                cCharAt2 = str.charAt(i5);
                if (cCharAt2 == '[') {
                    i6 = i2;
                    do {
                        i5 += i6;
                        if (i5 < i4) {
                            break;
                        }
                    } while (str.charAt(i5) != ']');
                } else {
                    i6 = i2;
                    if (cCharAt2 == ':') {
                        i7 = i5;
                        break;
                    }
                }
                i5 += i6;
                i2 = i6;
            }
            i8 = i7 + 1;
            if (i8 < i4) {
                this.d = Ac3.k(C8770wd3.O(str, i3, i7, false, 4));
                i13 = i7;
                i14 = i3;
                try {
                    i15 = Integer.parseInt(C8770wd3.s(str, i8, i4, "", false, false, false, false, 248));
                    if (i6 <= i15 || i15 >= 65536) {
                        i15 = -1;
                    }
                } catch (NumberFormatException unused) {
                }
                this.e = i15;
                if (i15 != -1) {
                    throw new IllegalArgumentException(("Invalid URL port: \"" + str.substring(i8, i4) + '\"').toString());
                }
                i9 = i13;
                i10 = i14;
                c3 = '\"';
                i11 = 0;
            } else {
                c3 = '\"';
                i9 = i7;
                i10 = i3;
                i11 = 0;
                this.d = Ac3.k(C8770wd3.O(str, i10, i9, false, 4));
                str4 = this.a;
                if (str4.equals(str3)) {
                    i12 = 80;
                } else if (str4.equals(str2)) {
                    i12 = 443;
                } else {
                    i12 = -1;
                }
                this.e = i12;
            }
            if (this.d == null) {
                throw new IllegalArgumentException(("Invalid URL host: \"" + str.substring(i10, i9) + c3).toString());
            }
        } else if (AbstractC2894ag3.b(c5354jt0.a, this.a)) {
            this.b = c5354jt0.e();
            this.c = c5354jt0.a();
            this.d = c5354jt0.d;
            this.e = c5354jt0.e;
            arrayList3.clear();
            arrayList3.addAll(c5354jt0.c());
            if (iN == iO || str.charAt(iN) == '#') {
                String strD = c5354jt0.d();
                this.g = strD != null ? C8770wd3.g0(C8770wd3.s(strD, 0, 0, " \"'<>#", true, false, true, false, 211)) : null;
            }
            arrayList = arrayList3;
            i6 = i2;
            i4 = iN;
            i11 = 0;
        } else {
            i3 = iN + i21;
            int i24 = 0;
            int i25 = 0;
            while (true) {
                iF = AbstractC5471kJ2.f(i3, iO, str, "@/\\?#");
                if (iF != iO) {
                    cCharAt = str.charAt(iF);
                } else {
                    cCharAt = 65535;
                }
                if (cCharAt == 65535) {
                    break;
                } else {
                    break;
                }
            }
            i4 = iF;
            arrayList = arrayList3;
            i5 = i3;
            while (true) {
                if (i5 >= i4) {
                    i6 = i2;
                    i7 = i4;
                    break;
                }
                cCharAt2 = str.charAt(i5);
                if (cCharAt2 == '[') {
                    i6 = i2;
                    do {
                        i5 += i6;
                        if (i5 < i4) {
                            break;
                            break;
                        }
                    } while (str.charAt(i5) != ']');
                } else {
                    i6 = i2;
                    if (cCharAt2 == ':') {
                        i7 = i5;
                        break;
                    }
                }
                i5 += i6;
                i2 = i6;
            }
            i8 = i7 + 1;
            if (i8 < i4) {
                this.d = Ac3.k(C8770wd3.O(str, i3, i7, false, 4));
                i13 = i7;
                i14 = i3;
                i15 = Integer.parseInt(C8770wd3.s(str, i8, i4, "", false, false, false, false, 248));
                if (i6 <= i15) {
                    i15 = -1;
                } else {
                    i15 = -1;
                }
                this.e = i15;
                if (i15 != -1) {
                    throw new IllegalArgumentException(("Invalid URL port: \"" + str.substring(i8, i4) + '\"').toString());
                }
                i9 = i13;
                i10 = i14;
                c3 = '\"';
                i11 = 0;
            } else {
                c3 = '\"';
                i9 = i7;
                i10 = i3;
                i11 = 0;
                this.d = Ac3.k(C8770wd3.O(str, i10, i9, false, 4));
                str4 = this.a;
                if (str4.equals(str3)) {
                    i12 = 80;
                } else if (str4.equals(str2)) {
                    i12 = 443;
                } else {
                    i12 = -1;
                }
                this.e = i12;
            }
            if (this.d == null) {
                throw new IllegalArgumentException(("Invalid URL host: \"" + str.substring(i10, i9) + c3).toString());
            }
        }
        int iF2 = AbstractC5471kJ2.f(i4, iO, str, "?#");
        if (i4 != iF2) {
            char cCharAt6 = str.charAt(i4);
            if (cCharAt6 == '/' || cCharAt6 == '\\') {
                arrayList2 = arrayList;
                arrayList2.clear();
                arrayList2.add("");
                i4++;
            } else {
                arrayList2 = arrayList;
                arrayList2.set(arrayList.size() - i6, "");
            }
            int i26 = i4;
            while (i26 < iF2) {
                int iF3 = AbstractC5471kJ2.f(i26, iF2, str, "/\\");
                int i27 = iF3 < iF2 ? i6 : i11;
                ArrayList arrayList4 = arrayList2;
                i11 = i11;
                String strS2 = C8770wd3.s(str, i26, iF3, " \"<>^`{}|/\\?#", true, false, false, false, 240);
                if (strS2.equals(".") || strS2.equalsIgnoreCase("%2e")) {
                    arrayList2 = arrayList4;
                } else if (strS2.equals("..") || strS2.equalsIgnoreCase("%2e.") || strS2.equalsIgnoreCase(".%2e") || strS2.equalsIgnoreCase("%2e%2e")) {
                    arrayList2 = arrayList4;
                    if (((String) arrayList2.remove(arrayList2.size() - i6)).length() != 0 || ((arrayList2.isEmpty() ? 1 : 0) ^ i6) == 0) {
                        arrayList2.add("");
                    } else {
                        arrayList2.set(arrayList2.size() - i6, "");
                    }
                } else {
                    arrayList2 = arrayList4;
                    if (((CharSequence) AbstractC1329Mu.d(arrayList2, i6)).length() == 0) {
                        arrayList2.set(arrayList2.size() - i6, strS2);
                    } else {
                        arrayList2.add(strS2);
                    }
                    if (i27 != 0) {
                        arrayList2.add("");
                    }
                }
                i26 = i27 != 0 ? iF3 + 1 : iF3;
            }
        }
        if (iF2 >= iO || str.charAt(iF2) != '?') {
            c4 = '#';
        } else {
            c4 = '#';
            int iG2 = AbstractC5471kJ2.g(str, '#', iF2, iO);
            this.g = C8770wd3.g0(C8770wd3.s(str, iF2 + 1, iG2, " \"'<>#", true, false, true, false, 208));
            iF2 = iG2;
        }
        if (iF2 >= iO || str.charAt(iF2) != c4) {
            return;
        }
        this.h = C8770wd3.s(str, iF2 + 1, iO, "", true, false, false, true, 176);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x008b  */
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        String str = this.a;
        if (str != null) {
            sb.append(str);
            sb.append("://");
        } else {
            sb.append("//");
        }
        if (this.b.length() > 0 || this.c.length() > 0) {
            sb.append(this.b);
            if (this.c.length() > 0) {
                sb.append(':');
                sb.append(this.c);
            }
            sb.append('@');
        }
        String str2 = this.d;
        if (str2 != null) {
            if (AbstractC5868ln2.y(str2, ':')) {
                sb.append('[');
                sb.append(this.d);
                sb.append(']');
            } else {
                sb.append(this.d);
            }
        }
        int i = -1;
        if (this.e != -1 || this.a != null) {
            int iB = b();
            String str3 = this.a;
            if (str3 == null) {
                sb.append(':');
                sb.append(iB);
            } else {
                if (str3.equals("http")) {
                    i = 80;
                } else if (str3.equals("https")) {
                    i = 443;
                }
                if (iB != i) {
                    sb.append(':');
                    sb.append(iB);
                }
            }
        }
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            sb.append('/');
            sb.append((String) arrayList.get(i2));
        }
        if (this.g != null) {
            sb.append('?');
            ArrayList arrayList2 = this.g;
            XB0 xb0N = AbstractC9316yf3.n(AbstractC9316yf3.o(0, arrayList2.size()), 2);
            int i3 = xb0N.O;
            int i4 = xb0N.P;
            int i5 = xb0N.Q;
            if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                while (true) {
                    String str4 = (String) arrayList2.get(i3);
                    String str5 = (String) arrayList2.get(i3 + 1);
                    if (i3 > 0) {
                        sb.append('&');
                    }
                    sb.append(str4);
                    if (str5 != null) {
                        sb.append('=');
                        sb.append(str5);
                    }
                    if (i3 == i4) {
                        break;
                    }
                    i3 += i5;
                }
            }
        }
        if (this.h != null) {
            sb.append('#');
            sb.append(this.h);
        }
        return sb.toString();
    }
}
