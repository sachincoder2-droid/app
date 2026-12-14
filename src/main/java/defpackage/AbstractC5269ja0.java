package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: renamed from: ja0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5269ja0 {
    public static final LQ1 a = new LQ1("[\\s,.?!;:\"'()\\[\\]।]+");
    public static final Set b = B52.i("kaun", "kon", "koun", "kaon", "who", "whom", "whose");
    public static final Set c = B52.i("sa", "si", "se", "saa", "sii");
    public static final Set d = B52.i("kaunsa", "konsa", "kaunsi", "konsi", "kaunse", "konse", "which");
    public static final List e = AbstractC6820pM.i("pehchan", "pahchan", "pehchaan", "pahchaan", "pechan", "pehechan", "recogni", "identif", "पहचान");
    public static final List f = AbstractC6820pM.i("face", "facial", "chehr", "chehar", "shakal", "shakl");
    public static final Set g = B52.i("banda", "bande", "bandi", "aadmi", "admi", "aurat", "insaan", "insan", "vyakti", "log", "logon", "ladka", "ladki", "larka", "larki", "ladke", "ladkiyan", "person", "people", "man", "woman", "guy", "girl", "boy", "uncle", "aunty", "aunti", "bhaiya", "didi", "sir", "madam", "baba", "dada", "dadi", "nana", "nani");
    public static final Set h = B52.i("cheez", "chiz", "cheezein", "vastu", "saman", "samaan", "object", "item", "product", "thing", "bill", "price", "daam", "rate", "menu", "document", "page", "qr", "barcode", "phone", "mobile", "brand", "model", "plant", "paudha", "ped", "phool", "janwar", "animal", "saanp", "khana", "dawai", "medicine", "rang", "color", "colour", "book", "kitab", "board", "sign", "label", "packet", "bottle", "car", "gaadi", "bike");
    public static final List i = AbstractC6820pM.i("padh", "read", "likh", "text", "translat");
    public static final Set j = B52.i("mujhe", "mujhko", "myself");
    public static final Set k = B52.i("mera", "meri", "mere", "my");
    public static final Set l = B52.i("ye", "yeh", "is", "iska", "iski", "iske", "isko", "isse", "us", "uska", "uski", "usko", "wo", "woh", "this", "that", "him", "her", "inka", "inko", "unka", "unko");
    public static final Set m = B52.i("nahi", "nahin", "nai", "na", "mat", "not", "no");
    public static final Set n = B52.i("bhi", "zara", "jara", "thoda", "to", "ek", "ab");
    public static final Set o = B52.i("band", "bandh", "bnd", "off", "stop", "roko", "rok", "disable", "remove", "delete", "hatao", "hata", "mitao", "mita", "udao", "uda");
    public static final List p = AbstractC6820pM.i("bhool", "bhul", "bhoolo", "bhulo", "delet", "hataa", "hatad", "hatan", "hatw", "mitad", "mitan");
    public static final Set q = B52.i("lock", "unlock", "facelock", "applock", "pehchaan", "pehchan", "recognition", "recognise", "recognize");
    public static final Set r = B52.i("band", "bandh", "bnd");
    public static final Set s = B52.i("hai", "he", "h", "hain", "tha", "thi", "the");
    public static final List t = AbstractC6820pM.i("gaya", "gayi", "gaye", "gai", "gae", "gya", "gyi", "gye");
    public static final List u = AbstractC6820pM.i("ho", "hua", "hui", "hue", "हो", "हु");
    public static final Set v = B52.i("बंद", "ऑफ", "ओफ", "हटाओ", "हटा", "डिलीट", "भूल", "भूलो", "मिटाओ", "मिटा");
    public static final Set w = B52.i("लॉक", "लोक", "पहचान");
    public static final Set x = Collections.singleton("बंद");
    public static final Set y = B52.i("है", "हैं", "था", "थी");
    public static final Set z = B52.i("गया", "गयी", "गई", "गए");
    public static final Set A = B52.i("apna", "apni", "apne");
    public static final List B = AbstractC6820pM.i("save", "sev", "yaad", "yad");
    public static final Set C = B52.i("सेव", "याद");
    public static final Set D = B52.i("md", "mohd", "mohammad", "mohammed", "muhammad", "sk", "sri", "shri", "shree", "smt", "dr", "mr", "mrs", "ms", "er");
    public static final Set E = B52.i("dost", "friend", "yaar", "mummy", "mumma", "mom", "maa", "ammi", "papa", "pappa", "abbu", "dad", "daddy", "bhai", "bhaiya", "behen", "bahen", "didi", "sister", "brother", "wife", "husband", "biwi", "patni", "pati", "beta", "beti", "bachcha", "bachchi", "baccha", "bacchi", "chacha", "chachi", "mama", "mami", "mausi", "nana", "nani", "dada", "dadi", "bua", "uncle", "aunty");
    public static final List F = AbstractC6820pM.i("photo", "foto", "pic", "tasveer", "tasvir", "image", "selfie");
    public static final List G = AbstractC6820pM.i("फोटो", "फ़ोटो", "तस्वीर", "पिक", "सेल्फी");
    public static final Set H = B52.i("lock", "unlock", "lok", "lockk");
    public static final Set I = B52.i("लॉक", "लोक");
    public static final Set J = B52.i("naam", "nam", "name");
    public static final Set K = Collections.singleton("नाम");
    public static final Set L = B52.i("नहीं", "नही", "ना", "मत");
    public static final Set M = B52.i("भी", "ज़रा", "जरा", "तो");
    public static final Set N = B52.i("front", "selfie");
    public static final Set O = B52.i("back", "peeche", "pichhe", "piche", "peechhe", "rear");
    public static final Set P = B52.i("कौन", "कोन");
    public static final Set Q = B52.i("सा", "सी", "से");
    public static final Set R = B52.i("कौनसा", "कौनसी");
    public static final Set S = Collections.singleton("क्या");
    public static final Set T = B52.i("चेहरा", "चेहरे", "फेस", "शक्ल");
    public static final Set U = B52.i("बंदा", "आदमी", "लड़का", "लड़की", "इंसान", "लोग", "औरत");
    public static final Set V = B52.i("चीज़", "चीज", "सामान");
    public static final Set W = B52.i("पढ़ो", "लिखा");
    public static final Set X = B52.i("मुझे", "मुझको");
    public static final Set Y = Collections.singleton("मैं");
    public static final Set Z = B52.i("मेरा", "मेरी");
    public static final Set a0 = B52.i("अपना", "अपनी");
    public static final Set b0 = B52.i("ये", "यह", "इस", "इसका", "इसको");
    public static final Set c0 = B52.i("फ्रंट", "सेल्फी");
    public static final Set d0 = B52.i("बैक", "पीछे");

    /* JADX WARN: Code duplicated, block: B:44:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:47:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d2 A[LOOP:2: B:28:0x007c->B:51:0x00d2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:64:0x00cf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x00d5 A[EDGE_INSN: B:67:0x00d5->B:52:0x00d5 BREAK  A[LOOP:2: B:28:0x007c->B:51:0x00d2], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:? A[LOOP:3: B:45:0x00b7->B:69:?, LOOP_END, SYNTHETIC] */
    public static boolean a(String str, String str2, Set set) {
        int iMin;
        List list;
        Iterator it;
        ArrayList<String> arrayListG = g(str2);
        ArrayList arrayListG2 = g(str);
        ArrayList arrayList = new ArrayList();
        boolean z2 = false;
        for (Object obj : arrayListG2) {
            if (z2) {
                arrayList.add(obj);
            } else if (!D.contains((String) obj)) {
                arrayList.add(obj);
                z2 = true;
            }
        }
        if (e(arrayListG, arrayList, set)) {
            return false;
        }
        int i2 = 0;
        for (String str3 : arrayListG) {
            int i3 = i2 + 1;
            if ((k.contains(str3) || Z.contains(str3) || A.contains(str3) || a0.contains(str3)) && i3 <= (iMin = Math.min(i2 + 2, arrayListG.size() - 1))) {
                int i4 = i3;
                while (true) {
                    List list2 = F;
                    if ((list2 instanceof Collection) && list2.isEmpty()) {
                        list = G;
                        if (list instanceof Collection) {
                            it = list.iterator();
                            while (it.hasNext()) {
                                if (AbstractC8011tn2.u((String) arrayListG.get(i4), (String) it.next(), false)) {
                                }
                            }
                        } else {
                            it = list.iterator();
                            while (it.hasNext()) {
                                if (AbstractC8011tn2.u((String) arrayListG.get(i4), (String) it.next(), false)) {
                                }
                            }
                        }
                        if (i4 != iMin) {
                            break;
                            break;
                        }
                        i4++;
                    } else {
                        Iterator it2 = list2.iterator();
                        while (it2.hasNext()) {
                            if (AbstractC8011tn2.u((String) arrayListG.get(i4), (String) it2.next(), false)) {
                            }
                        }
                        list = G;
                        if ((list instanceof Collection) || !list.isEmpty()) {
                            it = list.iterator();
                            while (it.hasNext()) {
                                if (AbstractC8011tn2.u((String) arrayListG.get(i4), (String) it.next(), false)) {
                                }
                            }
                        }
                        if (i4 != iMin) {
                            break;
                        }
                        i4++;
                    }
                    return true;
                }
            }
            i2 = i3;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x004e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:107:0x009e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x0093 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x00ee A[SYNTHETIC] */
    public static int b(String str) {
        ArrayList arrayListG = g(str);
        if (arrayListG.isEmpty()) {
            return 3;
        }
        Iterator it = arrayListG.iterator();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            boolean z2 = true;
            if (!it.hasNext()) {
                break;
            }
            i2++;
            String str2 = (String) it.next();
            String str3 = (String) AbstractC6552oM.L(i2, arrayListG);
            if (str3 == null || (!c.contains(str3) && !Q.contains(str3))) {
                z2 = false;
            }
            Set set = b;
            boolean zContains = set.contains(str2);
            Set set2 = P;
            if ((!zContains && !set2.contains(str2)) || !z2) {
                if (!set.contains(str2) && !set2.contains(str2)) {
                    if (!d.contains(str2) && !R.contains(str2)) {
                        List list = e;
                        if (!(list instanceof Collection) || !list.isEmpty()) {
                            Iterator it2 = list.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    if (AbstractC8011tn2.u(str2, (String) it2.next(), false)) {
                                    }
                                } else if (!c(str2)) {
                                    if (g.contains(str2) && !U.contains(str2)) {
                                        if (!h.contains(str2) && !V.contains(str2)) {
                                            List list2 = i;
                                            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                                                Iterator it3 = list2.iterator();
                                                while (true) {
                                                    if (it3.hasNext()) {
                                                        if (AbstractC8011tn2.u(str2, (String) it3.next(), false)) {
                                                        }
                                                    } else if (W.contains(str2)) {
                                                        if (!AbstractC2894ag3.b(str2, "kya") || AbstractC2894ag3.b(str2, "what") || S.contains(str2)) {
                                                            i4++;
                                                        }
                                                    }
                                                }
                                            } else if (W.contains(str2)) {
                                                if (!AbstractC2894ag3.b(str2, "kya")) {
                                                }
                                                i4++;
                                            }
                                        }
                                    }
                                }
                                i3 += 3;
                            }
                        } else if (!c(str2)) {
                            i3 += 3;
                        } else if (g.contains(str2)) {
                        }
                    }
                }
                i3 += 2;
            }
            i4 += 2;
        }
        if (f(arrayListG)) {
            i3 += 3;
        }
        if (i3 <= i4 || i3 < 2) {
            return i4 > i3 ? 2 : 3;
        }
        return 1;
    }

    /* JADX WARN: Code duplicated, block: B:20:? A[RETURN, SYNTHETIC] */
    public static boolean c(String str) {
        List list = f;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (AbstractC8011tn2.u(str, (String) it.next(), false)) {
                }
            }
            if (T.contains(str)) {
                return false;
            }
        } else if (T.contains(str)) {
            return false;
        }
        return true;
    }

    public static String d(String str, String str2) {
        int iMax;
        int iMin;
        ArrayList<String> arrayListG = g(str);
        Iterator it = arrayListG.iterator();
        int i2 = 0;
        while (true) {
            String str3 = "back";
            if (it.hasNext()) {
                int i3 = i2 + 1;
                String str4 = (String) it.next();
                Set set = N;
                boolean zContains = set.contains(str4);
                Set set2 = d0;
                Set set3 = O;
                Set set4 = c0;
                if (zContains || set4.contains(str4)) {
                    str3 = "front";
                } else {
                    if (set3.contains(str4) || set2.contains(str4)) {
                    }
                    i2 = i3;
                }
                int iMin2 = Math.min(i2 + 3, arrayListG.size() - 1);
                if (i3 <= iMin2) {
                    int i4 = i3;
                    while (true) {
                        String str5 = (String) arrayListG.get(i4);
                        if (!set.contains(str5) && !set4.contains(str5) && !set3.contains(str5) && !set2.contains(str5)) {
                            if (m.contains(str5) || L.contains(str5)) {
                                break;
                            }
                            if (i4 != iMin2) {
                                i4++;
                            }
                        }
                    }
                    i2 = i3;
                }
                return str3;
            }
            if (f(arrayListG)) {
                return "front";
            }
            int i5 = 0;
            for (String str6 : arrayListG) {
                int i6 = i5 + 1;
                if ((l.contains(str6) || b0.contains(str6)) && (iMax = Math.max(0, i5 - 2)) <= (iMin = Math.min(arrayListG.size() - 1, i5 + 2))) {
                    while (true) {
                        if (iMax != i5) {
                            String str7 = (String) arrayListG.get(iMax);
                            if (!b.contains(str7) && !P.contains(str7) && !g.contains(str7) && !U.contains(str7) && !c(str7)) {
                                List list = e;
                                if (!(list instanceof Collection) || !list.isEmpty()) {
                                    Iterator it2 = list.iterator();
                                    while (it2.hasNext()) {
                                        if (AbstractC8011tn2.u(str7, (String) it2.next(), false)) {
                                        }
                                    }
                                }
                            }
                            return "back";
                        }
                        if (iMax == iMin) {
                            break;
                        }
                        iMax++;
                    }
                }
                i5 = i6;
            }
            if (!arrayListG.isEmpty()) {
                Iterator it3 = arrayListG.iterator();
                while (it3.hasNext()) {
                    if (c((String) it3.next())) {
                        return "front";
                    }
                }
            }
            return AbstractC8011tn2.u(str2, "front", false) ? "front" : "back";
        }
    }

    public static boolean e(ArrayList arrayList, ArrayList arrayList2, Set set) {
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : arrayList2) {
            String str = (String) obj;
            if (str.length() >= 3 && !set.contains(str) && !k.contains(str) && !j.contains(str) && !A.contains(str) && !c(str) && !str.equals("maya")) {
                arrayList3.add(obj);
            }
        }
        if (arrayList3.isEmpty()) {
            return false;
        }
        Iterator it = arrayList.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            int i3 = i2 + 1;
            if (arrayList3.contains((String) it.next())) {
                List<String> listSubList = arrayList.subList(Math.max(0, i2 - 2), i2);
                if ((listSubList instanceof Collection) && listSubList.isEmpty()) {
                    return true;
                }
                for (String str2 : listSubList) {
                    if (J.contains(str2) || K.contains(str2)) {
                    }
                }
                return true;
            }
            i2 = i3;
        }
        return false;
    }

    public static boolean f(ArrayList arrayList) {
        int size = arrayList.size() - 1;
        int i2 = 0;
        while (i2 < size) {
            String str = (String) arrayList.get(i2);
            int i3 = i2 + 1;
            String str2 = (String) arrayList.get(i3);
            String str3 = (n.contains(str2) || M.contains(str2) || m.contains(str2) || L.contains(str2)) ? (String) AbstractC6552oM.L(i2 + 2, arrayList) : null;
            if (j.contains(str) || X.contains(str)) {
                List list = e;
                boolean z2 = list instanceof Collection;
                if (!z2 || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (AbstractC8011tn2.u(str2, (String) it.next(), false)) {
                            return true;
                        }
                    }
                }
                if (str3 != null && (!z2 || !list.isEmpty())) {
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        if (AbstractC8011tn2.u(str3, (String) it2.next(), false)) {
                            return true;
                        }
                    }
                }
            }
            if ((AbstractC2894ag3.b(str, "main") || AbstractC2894ag3.b(str, "mai") || Y.contains(str)) && (b.contains(str2) || P.contains(str2))) {
                return true;
            }
            if ((AbstractC8011tn2.u(str, "recogni", false) || AbstractC8011tn2.u(str, "identif", false) || str.equals("scan")) && AbstractC2894ag3.b(str2, "me")) {
                return true;
            }
            if (str.equals("who") && AbstractC2894ag3.b(str2, "am")) {
                return true;
            }
            if ((k.contains(str) || Z.contains(str)) && c(str2)) {
                return true;
            }
            i2 = i3;
        }
        return false;
    }

    public static ArrayList g(String str) {
        List listH = a.h(0, str.toLowerCase(Locale.ROOT));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listH) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
