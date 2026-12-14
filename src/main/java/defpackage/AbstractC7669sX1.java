package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: renamed from: sX1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7669sX1 {
    public static final List a;
    public static final Set b;
    public static final Set c;
    public static final Set d;
    public static final Set e;

    static {
        EnumC7134qX1 enumC7134qX1 = EnumC7134qX1.O;
        C7401rX1 c7401rX1D = d(enumC7134qX1, "guzar|गुजर", "gaye|gayi|gaya|gae|gai|gye|gyi|gya|गए|गई|गया|गये|गयी");
        C7401rX1 c7401rX1D2 = d(enumC7134qX1, "chal|चल", "base|basi|basa|बसे|बसी|बसा");
        C7401rX1 c7401rX1D3 = d(enumC7134qX1, "nahi|nhi|नहीं|नही", "rahe|rahi|रहे|रही");
        C7401rX1 c7401rX1D4 = d(enumC7134qX1, "passed", "away");
        C7401rX1 c7401rX1D5 = d(enumC7134qX1, "died");
        C7401rX1 c7401rX1D6 = d(enumC7134qX1, "death|डेथ", "ho|हो");
        C7401rX1 c7401rX1D7 = d(enumC7134qX1, "maut|मौत");
        C7401rX1 c7401rX1D8 = d(enumC7134qX1, "funeral");
        C7401rX1 c7401rX1D9 = d(enumC7134qX1, "antim|अंतिम", "sanskar|संस्कार");
        EnumC7134qX1 enumC7134qX2 = EnumC7134qX1.P;
        C7401rX1 c7401rX1D10 = d(enumC7134qX2, "hospital|अस्पताल|हॉस्पिटल", "me|mein|main|mai|में|मे");
        C7401rX1 c7401rX1D11 = d(enumC7134qX2, "admit|एडमिट");
        C7401rX1 c7401rX1D12 = d(enumC7134qX2, "bimar|बीमार");
        C7401rX1 c7401rX1D13 = d(enumC7134qX2, "bimari|बीमारी");
        C7401rX1 c7401rX1D14 = d(enumC7134qX2, "tabiyat|tabiat|tabyat|तबीयत|तबियत", "kharab|bigad|bigdi|खराब|बिगड़|बिगड़ी");
        C7401rX1 c7401rX1D15 = d(enumC7134qX2, "tabiyat|tabiat|tabyat|तबीयत|तबियत", "thik|ठीक", "nahi|nhi|नहीं|नही");
        C7401rX1 c7401rX1D16 = d(enumC7134qX2, "accident|एक्सीडेंट");
        C7401rX1 c7401rX1D17 = d(enumC7134qX2, "chot|चोट", "lagi|lag|लगी|लग");
        C7401rX1 c7401rX1D18 = d(enumC7134qX2, "bukhar|बुखार");
        C7401rX1 c7401rX1D19 = d(enumC7134qX2, "icu|आईसीयू");
        C7401rX1 c7401rX1D20 = d(enumC7134qX2, "cancer|कैंसर");
        EnumC7134qX1 enumC7134qX3 = EnumC7134qX1.Q;
        C7401rX1 c7401rX1D21 = d(enumC7134qX3, "breakup|ब्रेकअप");
        C7401rX1 c7401rX1D22 = d(enumC7134qX3, "break", "up");
        C7401rX1 c7401rX1D23 = d(enumC7134qX3, "dhokha|dhoka|धोखा");
        C7401rX1 c7401rX1D24 = d(enumC7134qX3, "dil|दिल", "tut|tuta|tooti|tuti|टूट|टूटा|टूटी");
        C7401rX1 c7401rX1D25 = d(enumC7134qX3, "divorce|talak|तलाक");
        C7401rX1 c7401rX1D26 = d(enumC7134qX3, "jhagda|jhagada|झगड़ा");
        C7401rX1 c7401rX1D27 = d(enumC7134qX3, "ladai|लड़ाई", "ho|हो");
        C7401rX1 c7401rX1D28 = d(enumC7134qX3, "bura|बुरा", "lag|laga|lagi|लग|लगा|लगी");
        C7401rX1 c7401rX1D29 = d(enumC7134qX3, "danta|danti|dant|daant|scold|scolded|डांटा|डांटी|डांट");
        C7401rX1 c7401rX1D30 = d(enumC7134qX3, "chod|छोड़", "ke|kar|के|कर", "chali|chala|चली|चला");
        EnumC7134qX1 enumC7134qX4 = EnumC7134qX1.R;
        C7401rX1 c7401rX1B = b(enumC7134qX4, "udas|उदास");
        C7401rX1 c7401rX1B2 = b(enumC7134qX4, "dukhi|दुखी");
        C7401rX1 c7401rX1B3 = b(enumC7134qX4, "dukh|दुख");
        C7401rX1 c7401rX1B4 = b(enumC7134qX4, "sad|सैड");
        C7401rX1 c7401rX1B5 = b(enumC7134qX4, "upset|अपसेट");
        C7401rX1 c7401rX1B6 = b(enumC7134qX4, "lonely");
        C7401rX1 c7401rX1B7 = b(enumC7134qX4, "akela|akeli|अकेला|अकेली");
        C7401rX1 c7401rX1B8 = b(enumC7134qX4, "akelapan|अकेलापन");
        C7401rX1 c7401rX1B9 = b(enumC7134qX4, "depressed|depression|डिप्रेशन|डिप्रेस्ड");
        C7401rX1 c7401rX1D31 = d(enumC7134qX4, "rona|रोना", "aa|a|आ");
        C7401rX1 c7401rX1D32 = d(enumC7134qX4, "ro|रो", "raha|rahi|rahe|rha|rhi|रहा|रही|रहे");
        C7401rX1 c7401rX1D33 = d(enumC7134qX4, "man|मन", "nahi|nhi|नहीं|नही", "lag|लग");
        C7401rX1 c7401rX1D34 = d(enumC7134qX4, "dil|दिल", "nahi|nhi|नहीं|नही", "lag|लग");
        C7401rX1 c7401rX1D35 = d(enumC7134qX4, "mood|मूड", "off|kharab|ऑफ|खराब");
        C7401rX1 c7401rX1D36 = d(enumC7134qX4, "kuch|कुछ", "acha|accha|achha|अच्छा", "nahi|nhi|नहीं|नही", "lag|लग");
        C7401rX1 c7401rX1D37 = d(enumC7134qX4, "thak|थक", "gaye|gayi|gaya|gae|gai|gye|gyi|gya|गए|गई|गया|गये|गयी");
        C7401rX1 c7401rX1D38 = d(enumC7134qX4, "bura|kharab|बुरा|खराब", "din|दिन");
        C7401rX1 c7401rX1D39 = d(enumC7134qX4, "din|दिन", "kharab|bura|खराब|बुरा");
        EnumC7134qX1 enumC7134qX5 = EnumC7134qX1.S;
        a = AbstractC6820pM.i(c7401rX1D, c7401rX1D2, c7401rX1D3, c7401rX1D4, c7401rX1D5, c7401rX1D6, c7401rX1D7, c7401rX1D8, c7401rX1D9, c7401rX1D10, c7401rX1D11, c7401rX1D12, c7401rX1D13, c7401rX1D14, c7401rX1D15, c7401rX1D16, c7401rX1D17, c7401rX1D18, c7401rX1D19, c7401rX1D20, c7401rX1D21, c7401rX1D22, c7401rX1D23, c7401rX1D24, c7401rX1D25, c7401rX1D26, c7401rX1D27, c7401rX1D28, c7401rX1D29, c7401rX1D30, c7401rX1B, c7401rX1B2, c7401rX1B3, c7401rX1B4, c7401rX1B5, c7401rX1B6, c7401rX1B7, c7401rX1B8, c7401rX1B9, c7401rX1D31, c7401rX1D32, c7401rX1D33, c7401rX1D34, c7401rX1D35, c7401rX1D36, c7401rX1D37, c7401rX1D38, c7401rX1D39, b(enumC7134qX5, "tension|टेंशन"), b(enumC7134qX5, "pareshan|परेशान"), b(enumC7134qX5, "stress|stressed|स्ट्रेस"), b(enumC7134qX5, "anxiety|anxious|ghabrahat|घबराहट"), d(enumC7134qX5, "dar|darr|डर", "lag|लग"), d(enumC7134qX5, "naukri|job|नौकरी|जॉब", "chali|chut|chuti|चली|छूट|छूटी"), d(enumC7134qX5, "lost", "my", "job"), d(enumC7134qX5, "paise|paisa|पैसे|पैसा", "dub|डूब"), d(enumC7134qX5, "exam|paper|एग्जाम|पेपर", "kharab|खराब"));
        Set setI = B52.i("nahi", "nhi", "nahin", "na", "mat", "not", "free", "नहीं", "नही", "ना", "मत");
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(setI, 10));
        Iterator it = setI.iterator();
        while (it.hasNext()) {
            arrayList.add(c((String) it.next()));
        }
        b = AbstractC6552oM.t0(arrayList);
        Set setI2 = B52.i("koi", "no", "not", "bina", "कोई", "बिना");
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(setI2, 10));
        Iterator it2 = setI2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(c((String) it2.next()));
        }
        c = AbstractC6552oM.t0(arrayList2);
        Set setI3 = B52.i("tum", "tumhe", "tumko", "tu", "tujhe", "aap", "aapko", "तुम", "तुम्हें", "तुम्हे", "तू", "तुझे", "आप", "आपको");
        ArrayList arrayList3 = new ArrayList(AbstractC7088qM.r(setI3, 10));
        Iterator it3 = setI3.iterator();
        while (it3.hasNext()) {
            arrayList3.add(c((String) it3.next()));
        }
        d = AbstractC6552oM.t0(arrayList3);
        Set setI4 = B52.i("song", "songs", "gana", "gane", "geet", "music", "shayari", "movie", "film", "video", "story", "kahani", "status", "reel", "wala", "wali", "vala", "vali", "type", "bhari", "bhara", "गाना", "गाने", "गीत", "सॉन्ग", "शायरी", "मूवी", "फिल्म", "वीडियो", "स्टोरी", "कहानी", "स्टेटस", "वाला", "वाली", "भरी", "भरा");
        ArrayList arrayList4 = new ArrayList(AbstractC7088qM.r(setI4, 10));
        Iterator it4 = setI4.iterator();
        while (it4.hasNext()) {
            arrayList4.add(c((String) it4.next()));
        }
        e = AbstractC6552oM.t0(arrayList4);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0064  */
    /* JADX WARN: Code duplicated, block: B:39:0x00af  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:54:0x00dc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x00d8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x00c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:? A[LOOP:2: B:40:0x00b3->B:65:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public static EnumC7134qX1 a(String str) {
        String str2;
        String str3;
        ArrayList arrayListA;
        String str4;
        Iterator it;
        ArrayList arrayListE = e(str);
        if (arrayListE.isEmpty()) {
            return null;
        }
        for (C7401rX1 c7401rX1 : a) {
            for (int i = 0; c7401rX1.b.size() + i <= arrayListE.size(); i++) {
                List list = c7401rX1.b;
                Iterable iterableE = AbstractC6820pM.e(list);
                if ((iterableE instanceof Collection) && ((Collection) iterableE).isEmpty()) {
                    if (c7401rX1.c) {
                        str2 = (String) AbstractC6552oM.L(i - 1, arrayListE);
                        Set set = d;
                        if (str2 != null) {
                        }
                        int i2 = i + 1;
                        arrayListA = AbstractC0450Ei.A(new String[]{AbstractC6552oM.L(i2, arrayListE), AbstractC6552oM.L(i + 2, arrayListE)});
                        if (!arrayListA.isEmpty()) {
                            it = arrayListA.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (b.contains((String) it.next())) {
                                    }
                                }
                            }
                        }
                        str4 = (String) AbstractC6552oM.L(i2, arrayListE);
                        if (str4 != null) {
                        }
                    }
                    return c7401rX1.a;
                }
                YB0 it2 = iterableE.iterator();
                while (true) {
                    if (!it2.Q) {
                        if (c7401rX1.c) {
                            str2 = (String) AbstractC6552oM.L(i - 1, arrayListE);
                            Set set2 = d;
                            if ((str2 != null || (!c.contains(str2) && !set2.contains(str2))) && ((str3 = (String) AbstractC6552oM.L(i - 2, arrayListE)) == null || !set2.contains(str3))) {
                                int i3 = i + 1;
                                arrayListA = AbstractC0450Ei.A(new String[]{AbstractC6552oM.L(i3, arrayListE), AbstractC6552oM.L(i + 2, arrayListE)});
                                if (!arrayListA.isEmpty()) {
                                    it = arrayListA.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            if (b.contains((String) it.next())) {
                                            }
                                        }
                                    }
                                }
                                str4 = (String) AbstractC6552oM.L(i3, arrayListE);
                                if (str4 != null || !e.contains(str4)) {
                                }
                            }
                        }
                        return c7401rX1.a;
                    }
                    int iA = it2.a();
                    if (!((Set) list.get(iA)).contains(arrayListE.get(iA + i))) {
                    }
                }
            }
        }
        return null;
    }

    public static C7401rX1 b(EnumC7134qX1 enumC7134qX1, String str) {
        List listD0 = AbstractC5868ln2.d0(str, new char[]{'|'}, 0, 6);
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(listD0, 10));
        Iterator it = listD0.iterator();
        while (it.hasNext()) {
            arrayList.add(c((String) it.next()));
        }
        return new C7401rX1(enumC7134qX1, Collections.singletonList(AbstractC6552oM.t0(arrayList)), true);
    }

    public static String c(String str) {
        String strReplace = AbstractC8011tn2.r(str.toLowerCase(Locale.ROOT), "़", "", false).replace((char) 2305, (char) 2306);
        for (int i = 0; i < strReplace.length(); i++) {
            char cCharAt = strReplace.charAt(i);
            if ('a' <= cCharAt && cCharAt < '{') {
                return AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(strReplace, "chh", "ch", false), "aa", "a", false), "ee", "i", false), "oo", "u", false), "nn", "n", false);
            }
        }
        return strReplace;
    }

    public static C7401rX1 d(EnumC7134qX1 enumC7134qX1, String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            List listD0 = AbstractC5868ln2.d0(str, new char[]{'|'}, 0, 6);
            ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(listD0, 10));
            Iterator it = listD0.iterator();
            while (it.hasNext()) {
                arrayList2.add(c((String) it.next()));
            }
            arrayList.add(AbstractC6552oM.t0(arrayList2));
        }
        return new C7401rX1(enumC7134qX1, arrayList, false);
    }

    public static ArrayList e(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        String lowerCase = str.toLowerCase(Locale.ROOT);
        int length = lowerCase.length();
        int i = 0;
        while (true) {
            char c2 = ' ';
            if (i >= length) {
                break;
            }
            char cCharAt = lowerCase.charAt(i);
            if (Character.isLetter(cCharAt) || Character.isDigit(cCharAt) || Character.getType(cCharAt) == 6 || Character.getType(cCharAt) == 8) {
                c2 = cCharAt;
            }
            sb.append(c2);
            i++;
        }
        List listD0 = AbstractC5868ln2.d0(sb, new char[]{' '}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listD0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(c((String) it.next()));
        }
        return arrayList2;
    }
}
