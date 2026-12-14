package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: sg1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7711sg1 {
    public static final Set a = B52.i("arre", "are", "arey", "abe", "oye", "oy", "hey", "maya", "yaar", "yar", "bhai", "jaan", "babu", "baby", "please", "plz", "pliz", "ok", "okay", "achha", "acha", "accha", "haan", "han", "ha", "nahi", "nahin", "naheen", "no", "abhi", "ab", "zara", "jara", "thoda", "ek", "second", "sekand", "minute", "minat", "min", "ye", "yeh", "isko", "ise", "isse", "usko", "use", "sab", "sabko", "kaam", "kam", "to", "toh", "na", "tum", "tu", "aap", "ke", "liye", "filhaal", "filhal", "bas");
    public static final Set b = B52.i("ruk", "ruko", "rukna", "rukana", "rukiye", "rukie", "rukja", "rukjao", "wait", "abort", "chhodo", "chodo", "chhoddo", "choddo");
    public static final Set c = B52.i("mat", "nahi", "nahin", "naheen");
    public static final List d = AbstractC6820pM.i(new C5911ly1("rehne", "do"), new C5911ly1("rehne", "de"), new C5911ly1("rahne", "do"), new C5911ly1("rahne", "de"), new C5911ly1("rahane", "do"), new C5911ly1("rahane", "de"), new C5911ly1("chhod", "do"), new C5911ly1("chhod", "de"), new C5911ly1("chod", "do"), new C5911ly1("chod", "de"), new C5911ly1("jane", "do"), new C5911ly1("jaane", "do"), new C5911ly1("mat", "karo"), new C5911ly1("mat", "kar"), new C5911ly1("mat", "karna"), new C5911ly1("mat", "karana"), new C5911ly1("nahi", "karna"), new C5911ly1("nahin", "karna"), new C5911ly1("naheen", "karana"), new C5911ly1("nahi", "chahiye"), new C5911ly1("nahin", "chahiye"), new C5911ly1("naheen", "chaahie"), new C5911ly1("naheen", "chaahiye"), new C5911ly1("hold", "on"));
    public static final Set e = B52.i("stop", "staap", "stap", "cancel", "kainsal", "kainsil", "kensal", "kansal", "roko", "rokna", "rokana");
    public static final List f = AbstractC6820pM.i(new C5911ly1("band", "karo"), new C5911ly1("band", "kar"), new C5911ly1("band", "kardo"), new C5911ly1("band", "kariye"), new C5911ly1("band", "ho"), new C5911ly1("bandh", "karo"), new C5911ly1("bandh", "kar"), new C5911ly1("bandh", "kardo"), new C5911ly1("rok", "do"), new C5911ly1("rok", "de"), new C5911ly1("rok", "dijiye"));
    public static final Set g = B52.i("karo", "kar", "kardo", "do", "de", "dijiye", "ja", "jao", "jaa", "it", "this", "that", "now", "na", "ye", "yeh", "isko", "ise", "sab", "kaam", "kam", "abhi", "ab", "please", "plz", "yaar", "yar", "maya", "bhai", "jaan", "babu", "bas", "to", "toh");
    public static final Set h = B52.i("nahi", "nahin", "naheen", "nai", "na", "no", "nope");
    public static final Set i = B52.i("mat", "na", "nahi", "nahin", "naheen");
    public static final Set j = B52.i("bhejo", "bhej", "bhejna", "bhejana", "bhejiye", "bhejie", "bhejoo", "bhejde", "bhejdo", "send", "sending", "sent");
    public static final Set k = B52.i("bas", "karo", "kar", "kardo", "bahut", "rehne", "rahne", "rahane", "ruk", "ruko", "yaar", "yar", "maya");

    public static boolean a(String str) {
        if (c(str)) {
            return true;
        }
        ArrayList arrayListD = d(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListD) {
            if (!AbstractC2894ag3.b((String) obj, "|")) {
                arrayList.add(obj);
            }
        }
        boolean z = false;
        if (arrayList.isEmpty()) {
            return false;
        }
        int size = arrayList.size();
        Set set = i;
        Set set2 = j;
        if (size >= 2) {
            Object obj2 = arrayList.get(0);
            Set set3 = h;
            if (set3.contains(obj2) && set3.contains(arrayList.get(1))) {
                int size2 = arrayListD.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    if (set2.contains(arrayListD.get(i2))) {
                        String str2 = (String) AbstractC6552oM.L(i2 - 1, arrayListD);
                        if (str2 == null) {
                            str2 = "";
                        }
                        if (!set.contains(str2) && !set3.contains(str2)) {
                            z = true;
                            break;
                        }
                    }
                }
                return !z;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : arrayListD) {
            if (!(!AbstractC2894ag3.b((String) obj3, "|"))) {
                break;
            }
            arrayList2.add(obj3);
        }
        List listL0 = AbstractC6552oM.l0(arrayList2, 9);
        int size3 = listL0.size();
        int i3 = 0;
        while (i3 < size3) {
            String str3 = (String) listL0.get(i3);
            int i4 = i3 + 1;
            String str4 = (String) AbstractC6552oM.L(i4, listL0);
            if (str4 == null) {
                str4 = "";
            }
            String str5 = (String) AbstractC6552oM.L(i3 + 2, listL0);
            if (str5 == null) {
                str5 = "";
            }
            if (set.contains(str3) && set2.contains(str4)) {
                return true;
            }
            if (AbstractC2894ag3.b(str3, "do") && str4.equals("not") && set2.contains(str5)) {
                return true;
            }
            if ((AbstractC2894ag3.b(str3, "don") || AbstractC2894ag3.b(str3, "dont")) && (set2.contains(str4) || (str4.equals("t") && set2.contains(str5)))) {
                return true;
            }
            if ((e.contains(str3) || b.contains(str3)) && !c.contains(str4)) {
                return true;
            }
            List<C5911ly1> list = f;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                for (C5911ly1 c5911ly1 : list) {
                    if (AbstractC2894ag3.b(c5911ly1.O, str3) && AbstractC2894ag3.b(c5911ly1.P, str4)) {
                        return true;
                    }
                }
            }
            i3 = i4;
        }
        return false;
    }

    public static boolean b(int i2, int i3) {
        if (i2 != 2) {
            return i2 == 1 && i3 >= 1;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0095  */
    /* JADX WARN: Code duplicated, block: B:40:0x0097  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:81:0x00bc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x00e2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x00a8 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:55:0x00ca
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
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
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    public static boolean c(java.lang.String r12) {
        /*
            Method dump skipped, instruction units count: 249
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.AbstractC7711sg1.c(java.lang.String):boolean");
    }

    public static ArrayList d(String str) {
        String strI = AbstractC6392nk2.i(str);
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        int length = strI.length();
        if (length >= 0) {
            int i2 = 0;
            while (true) {
                char cCharAt = i2 < strI.length() ? strI.charAt(i2) : ' ';
                if (Character.isLetterOrDigit(cCharAt)) {
                    sb.append(Character.toLowerCase(cCharAt));
                } else {
                    if (sb.length() > 0) {
                        AbstractC3708dj.q(sb, arrayList, 0);
                    }
                    if ((cCharAt == ',' || cCharAt == '.' || cCharAt == '!' || cCharAt == '?' || cCharAt == ';' || cCharAt == '\n' || cCharAt == 2404) && (!arrayList.isEmpty()) && !AbstractC2894ag3.b(AbstractC6552oM.R(arrayList), "|")) {
                        arrayList.add("|");
                    }
                }
                if (i2 == length) {
                    break;
                }
                i2++;
            }
        }
        if ((!arrayList.isEmpty()) && AbstractC2894ag3.b(AbstractC6552oM.R(arrayList), "|")) {
            NK.k(arrayList, 1);
        }
        return arrayList;
    }
}
