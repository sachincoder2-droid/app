package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: renamed from: Rm2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1820Rm2 {
    public static final Set a = B52.i("maya", "mayaa", "maaya", "mia", "status", "post", "posts", "share", "upload", "lagao", "lagade", "lagado", "lagana", "lagani", "lagaye", "lagaiye", "lagaa", "daal", "daalo", "daldo", "daaldo", "daalna", "dalna", "daale", "dale", "daalde", "dalde", "karo", "kardo", "karde", "kar", "banao", "banade", "banado", "banana", "bnao", "please", "plz", "pls", "yaar", "yar", "jaldi", "abhi", "zara", "jara", "thoda", "bhai", "babu", "jaan", "boss", "mere", "mera", "meri", "liye", "apna", "hai", "hain", "hey", "hello", "okay", "haan", "acha", "chalo", "phir", "fir", "bhi", "waala", "waali", "one", "put", "add", "make", "create", "new", "naya", "nayi", "pic", "text", "line", "likh", "likho", "likhke", "likhkar", "per", "mein", "main", "profile", "account", "page", "feed", "reel", "dono", "teeno", "tino", "teenon", "sab", "sabhi", "sabpe", "jagah", "har", "all", "everywhere", "app", "apps", "meta", "tum", "tumhe", "mujhe", "kya", "koi", "kuchh", "wahan", "yahan", "usme", "isme", "ismein", "usmein", "try", "dobara", "again", "wahi", "vahi", "same", "rakho", "rakh", "chahiye", "kijiye", "karna", "karni", "dena", "dedo", "dijiye", "jee", "apne", "apni", "taraf", "tarf", "khud", "badhiya", "sundar", "mast", "nice", "good", "best", "pyara", "pyaara", "achhi", "acchi", "aisa", "waisa", "kuchh", "wali");
    public static final Set b = B52.i("माया", "स्टोरी", "स्टेटस", "लगा", "लगाओ", "लगादो", "लगादे", "डाल", "डालो", "डालदो", "करो", "करदो", "बनाओ", "बना", "में", "यार", "जल्दी", "अभी", "पोस्ट", "वाला", "वाली", "मेरा", "मेरी", "मेरे", "लिए", "प्लीज", "प्लीज़", "कुछ", "फिर", "दोबारा", "ट्राई", "हैं");
    public static final List c = AbstractC6820pM.i("कुछ भी", "कोई भी");
    public static final List d = AbstractC6820pM.i("अपने बारे", "तुम्हारे बारे", "खुद के बारे");
    public static final Set e = B52.i("teeno", "tino", "teenon", "sab", "sabhi", "sabpe", "all", "everywhere");
    public static final List f = AbstractC6820pM.i("kuch bhi", "kuchh bhi", "kuchbhi", "koi bhi", "anything", "apni marzi", "tumhari marzi", "jo tumhe", "jo achha lage", "jo accha lage", "jo mann kare", "khud socho", "tum socho");
    public static final List g = AbstractC6820pM.i("apne baare", "apne bare", "apne barey", "tumhare baare", "tumhare bare", "khud ke baare", "khud ke bare", "about you", "yourself", "apne upar", "tumhare upar", "apni baat");
    public static final Set h = B52.i("story", "status", "stori", "post", "facebook", "instagram", "insta", "whatsapp", "image", "photo", "poster", "quote", "quotes", "wala", "wali", "baare", "bare", "about", "daalo", "dalo", "lagao", "laga", "banao", "bana", "achha", "accha", "kuch", "ek", "the", "and", "for", "aur", "par", "pe", "ki", "ka", "ke");
    public static final Set i = B52.i("image", "images", "photo", "photos", "picture", "pic", "tasveer", "tasvir", "poster", "chatgpt", "real", "generate", "generated");
    public static final List j = AbstractC6820pM.i("फोटो", "तस्वीर", "इमेज");

    /* JADX WARN: Code duplicated, block: B:104:0x0108 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x0065  */
    /* JADX WARN: Code duplicated, block: B:31:0x006f  */
    /* JADX WARN: Code duplicated, block: B:38:0x008e  */
    /* JADX WARN: Code duplicated, block: B:40:0x0094  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:47:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:61:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:70:0x0108  */
    /* JADX WARN: Code duplicated, block: B:72:0x010e  */
    /* JADX WARN: Code duplicated, block: B:76:0x011a  */
    /* JADX WARN: Code duplicated, block: B:79:0x0124  */
    /* JADX WARN: Code duplicated, block: B:85:0x0141 A[EDGE_INSN: B:85:0x0141->B:86:0x014b BREAK  A[LOOP:4: B:77:0x011e->B:110:?]] */
    /* JADX WARN: Code duplicated, block: B:95:0x008e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x00c1 A[SYNTHETIC] */
    public static Set a(String str) {
        Iterator it;
        String str2;
        Iterator it2;
        String str3;
        Iterator it3;
        String str4;
        String lowerCase = str != null ? str.toLowerCase(Locale.ROOT) : null;
        if (lowerCase == null) {
            lowerCase = "";
        }
        ArrayList<String> arrayListB = b(lowerCase);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (!arrayListB.isEmpty()) {
            Iterator it4 = arrayListB.iterator();
            while (it4.hasNext()) {
                if (e.contains((String) it4.next())) {
                }
            }
            if (!AbstractC5868ln2.x(lowerCase, "har jagah", false)) {
                if (arrayListB.isEmpty()) {
                    it3 = arrayListB.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            str4 = (String) it3.next();
                            if (!AbstractC2894ag3.b(str4, "facebook")) {
                            }
                        } else if (AbstractC5868ln2.x(lowerCase, "फेसबुक", false)) {
                        }
                        linkedHashSet.add(EnumC1612Pm2.O);
                    }
                } else if (AbstractC5868ln2.x(lowerCase, "फेसबुक", false)) {
                    linkedHashSet.add(EnumC1612Pm2.O);
                }
                if (arrayListB.isEmpty()) {
                    it2 = arrayListB.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            str3 = (String) it2.next();
                            if (!AbstractC8011tn2.u(str3, "insta", false)) {
                            }
                        } else if (AbstractC5868ln2.x(lowerCase, "इंस्टा", false)) {
                        }
                        linkedHashSet.add(EnumC1612Pm2.P);
                    }
                } else if (AbstractC5868ln2.x(lowerCase, "इंस्टा", false)) {
                    linkedHashSet.add(EnumC1612Pm2.P);
                }
                if (arrayListB.isEmpty()) {
                    it = arrayListB.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            str2 = (String) it.next();
                            if (!AbstractC8011tn2.u(str2, "whatsapp", false)) {
                            }
                        } else if (AbstractC5868ln2.x(lowerCase, "व्हाट्स", false)) {
                        }
                        linkedHashSet.add(EnumC1612Pm2.Q);
                    }
                } else if (AbstractC5868ln2.x(lowerCase, "व्हाट्स", false)) {
                    linkedHashSet.add(EnumC1612Pm2.Q);
                }
                if (!arrayListB.isEmpty()) {
                    for (String str5 : arrayListB) {
                        if (!AbstractC2894ag3.b(str5, "dono")) {
                        }
                        if (linkedHashSet.size() < 2) {
                            break;
                        }
                        linkedHashSet.add(EnumC1612Pm2.O);
                        linkedHashSet.add(EnumC1612Pm2.P);
                        break;
                    }
                }
                return linkedHashSet;
            }
        } else if (!AbstractC5868ln2.x(lowerCase, "har jagah", false) && (!AbstractC5868ln2.x(lowerCase, "फेसबुक", false) || !AbstractC5868ln2.x(lowerCase, "इंस्टा", false) || !AbstractC5868ln2.x(lowerCase, "व्हाट्स", false))) {
            if (arrayListB.isEmpty()) {
                it3 = arrayListB.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        str4 = (String) it3.next();
                        if (!AbstractC2894ag3.b(str4, "facebook") || AbstractC2894ag3.b(str4, "fb") || AbstractC2894ag3.b(str4, "face")) {
                        }
                    } else if (AbstractC5868ln2.x(lowerCase, "फेसबुक", false)) {
                    }
                    linkedHashSet.add(EnumC1612Pm2.O);
                }
            } else if (AbstractC5868ln2.x(lowerCase, "फेसबुक", false)) {
                linkedHashSet.add(EnumC1612Pm2.O);
            }
            if (arrayListB.isEmpty()) {
                it2 = arrayListB.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        str3 = (String) it2.next();
                        if (!AbstractC8011tn2.u(str3, "insta", false) || str3.equals("ig")) {
                        }
                    } else if (AbstractC5868ln2.x(lowerCase, "इंस्टा", false)) {
                    }
                    linkedHashSet.add(EnumC1612Pm2.P);
                }
            } else if (AbstractC5868ln2.x(lowerCase, "इंस्टा", false)) {
                linkedHashSet.add(EnumC1612Pm2.P);
            }
            if (arrayListB.isEmpty()) {
                it = arrayListB.iterator();
                while (true) {
                    if (it.hasNext()) {
                        str2 = (String) it.next();
                        if (!AbstractC8011tn2.u(str2, "whatsapp", false) || str2.equals("wa") || AbstractC8011tn2.u(str2, "watsapp", false) || str2.equals("whats")) {
                        }
                    } else if (AbstractC5868ln2.x(lowerCase, "व्हाट्स", false)) {
                    }
                    linkedHashSet.add(EnumC1612Pm2.Q);
                }
            } else if (AbstractC5868ln2.x(lowerCase, "व्हाट्स", false)) {
                linkedHashSet.add(EnumC1612Pm2.Q);
            }
            if (!arrayListB.isEmpty()) {
                while (r9.hasNext()) {
                    if (!AbstractC2894ag3.b(str5, "dono") || AbstractC2894ag3.b(str5, "both")) {
                        if (linkedHashSet.size() < 2) {
                            break;
                        }
                        linkedHashSet.add(EnumC1612Pm2.O);
                        linkedHashSet.add(EnumC1612Pm2.P);
                        break;
                    }
                }
            }
            return linkedHashSet;
        }
        return AbstractC6552oM.t0(EnumC1612Pm2.S);
    }

    public static ArrayList b(String str) {
        List listD0 = AbstractC5868ln2.d0(str, new char[]{' ', ',', '.', '!', '?', '\n', '-', '/', ':', 2404}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listD0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static ArrayList c(String str) {
        ArrayList arrayListB = b(str);
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(arrayListB, 10));
        Iterator it = arrayListB.iterator();
        while (it.hasNext()) {
            arrayList.add(AbstractC5868ln2.t0((String) it.next(), '\"', '\'', 8217, '(', ')'));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }
}
