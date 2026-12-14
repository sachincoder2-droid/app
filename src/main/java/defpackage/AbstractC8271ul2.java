package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: ul2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8271ul2 {
    public static final Map a = PU0.g(new C5911ly1('&', "और"), new C5911ly1('@', "एट"), new C5911ly1('+', C1522Oq0.m), new C5911ly1('=', "बराबर"), new C5911ly1('%', "परसेंट"));

    public static boolean a(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt != 2364) {
                if (cCharAt == 2399) {
                    sb.append((char) 2351);
                } else if (cCharAt != 8204 && cCharAt != 8205) {
                    sb.append(cCharAt);
                }
            }
        }
        List list = C0985Jl2.a0;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (AbstractC5868ln2.x(sb, (String) it.next(), false)) {
                return true;
            }
        }
        return false;
    }

    public static String b(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        int length = str.length();
        boolean z = false;
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == ' ') {
                z = sb.length() > 0;
            } else {
                if (z) {
                    sb.append(' ');
                }
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:109:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:110:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:113:0x0201  */
    /* JADX WARN: Code duplicated, block: B:114:0x0204  */
    /* JADX WARN: Code duplicated, block: B:160:0x02b4 A[LOOP:13: B:158:0x02ae->B:160:0x02b4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:188:0x031c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:189:0x031e  */
    /* JADX WARN: Code duplicated, block: B:193:0x032d A[LOOP:14: B:191:0x0327->B:193:0x032d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:196:0x033d  */
    /* JADX WARN: Code duplicated, block: B:99:0x01cf  */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:117:0x020c
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    public static defpackage.InterfaceC8003tl2 c(defpackage.C5592kl2 r28, defpackage.InterfaceC0139Bi0 r29) {
        /*
            Method dump skipped, instruction units count: 2816
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.AbstractC8271ul2.c(kl2, Bi0):tl2");
    }

    public static final String d(C5766lQ1 c5766lQ1, InterfaceC0139Bi0 interfaceC0139Bi0, LinkedHashMap linkedHashMap, String str, boolean z) {
        String str2;
        int iF;
        String strC = AbstractC6101mf3.c(str);
        if (strC == null) {
            String str3 = (String) c5766lQ1.O;
            if (str3 == null) {
                str3 = "a letter of another script it cannot read";
            }
            c5766lQ1.O = str3;
            return "";
        }
        if (!z) {
            strC = D53.g(strC);
        }
        StringBuilder sb = new StringBuilder(strC.length());
        int i = 0;
        int iCharCount = 0;
        while (iCharCount < strC.length()) {
            int iCodePointAt = Character.codePointAt(strC, iCharCount);
            iCharCount += Character.charCount(iCodePointAt);
            if (iCodePointAt == 10 || iCodePointAt == 13) {
                sb.append(z ? " " : ". ");
            } else if (iCodePointAt <= 65535 && AbstractC1730Qq0.h((char) iCodePointAt)) {
                sb.append(' ');
            } else if (e(iCodePointAt)) {
                sb.append(' ');
            } else if (!z || Character.isLetterOrDigit(iCodePointAt) || g(iCodePointAt) || iCodePointAt == 39) {
                sb.appendCodePoint(iCodePointAt);
            } else {
                sb.append(' ');
            }
        }
        String strB = b(sb.toString());
        if (strB.length() == 0) {
            if (z) {
                String str4 = (String) c5766lQ1.O;
                if (str4 == null) {
                    str4 = "a name with nothing sayable in it";
                }
                c5766lQ1.O = str4;
            }
            return "";
        }
        if (strB.length() > (z ? 60 : 400)) {
            String str5 = (String) c5766lQ1.O;
            if (str5 == null) {
                str5 = z ? "a name too long to be one" : "too much text to respell";
            }
            c5766lQ1.O = str5;
            return "";
        }
        if (!f(strB)) {
            return strB;
        }
        if (AbstractC5868ln2.x(strB, "maya", true)) {
            String str6 = (String) c5766lQ1.O;
            if (str6 == null) {
                str6 = "it carries the wake word";
            }
            c5766lQ1.O = str6;
            return "";
        }
        String str7 = (String) interfaceC0139Bi0.k(strB);
        if (str7 != null) {
            return str7;
        }
        if (!z) {
            C6594oW1 c6594oW1 = C6326nW1.a;
            C0991Jn0 c0991Jn0E = C6326nW1.e(strB, true);
            if (!((List) c0991Jn0E.Q).isEmpty()) {
                str2 = null;
                break;
            }
            while (true) {
                str2 = (String) c0991Jn0E.R;
                if (i >= str2.length()) {
                    break;
                }
                char cCharAt = str2.charAt(i);
                if (cCharAt == '[' && (iF = C6326nW1.f(i, str2)) > i) {
                    i = iF;
                } else {
                    if (C6326nW1.c(cCharAt)) {
                        str2 = null;
                        break;
                    }
                    i++;
                }
            }
            if (str2 != null) {
                String str8 = f(str2) ^ true ? str2 : null;
                if (str8 != null) {
                    return str8;
                }
            }
        }
        linkedHashMap.put(strB, new C6932pl2(strB, z));
        return "";
    }

    public static boolean e(int i) {
        if (g(i)) {
            return false;
        }
        int type = Character.getType(i);
        return type == 0 || type == 6 || type == 7 || type == 8 || type == 15 || type == 16 || type == 18 || type == 19 || type == 27 || type == 28;
    }

    public static boolean f(String str) {
        int iCharCount = 0;
        while (iCharCount < str.length()) {
            int iCodePointAt = Character.codePointAt(str, iCharCount);
            iCharCount += Character.charCount(iCodePointAt);
            if (97 <= iCodePointAt && iCodePointAt < 123) {
                return true;
            }
            if (65 <= iCodePointAt && iCodePointAt < 91) {
                return true;
            }
            if (iCodePointAt > 127 && Character.isLetter(iCodePointAt) && Character.UnicodeScript.of(iCodePointAt) == Character.UnicodeScript.LATIN) {
                return true;
            }
        }
        return false;
    }

    public static boolean g(int i) {
        return 2304 <= i && i < 2432;
    }

    public static boolean h(int i) {
        return (2308 <= i && i < 2362) || (2392 <= i && i < 2402) || (2418 <= i && i < 2432);
    }

    public static ArrayList i(String str) {
        int i;
        String str2;
        char cCharAt;
        ArrayList arrayList = new ArrayList(4);
        int i2 = 0;
        loop0: while (true) {
            i = i2;
            while (true) {
                if (i2 >= str.length()) {
                    break loop0;
                }
                char cCharAt2 = str.charAt(i2);
                if (cCharAt2 == '.' || cCharAt2 == '?' || cCharAt2 == '!' || cCharAt2 == 2404) {
                    break;
                }
                i2++;
            }
            while (i2 < str.length() && ((cCharAt = str.charAt(i2)) == '.' || cCharAt == '?' || cCharAt == '!' || cCharAt == 2404)) {
                i2++;
            }
            String string = AbstractC5868ln2.s0(str.substring(i, i2)).toString();
            str2 = string.length() > 0 ? string : null;
            if (str2 != null) {
                arrayList.add(str2);
            }
        }
        String string2 = AbstractC5868ln2.s0(str.substring(i)).toString();
        str2 = string2.length() > 0 ? string2 : null;
        if (str2 != null) {
            arrayList.add(str2);
        }
        return arrayList;
    }
}
