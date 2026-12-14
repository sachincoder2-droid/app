package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class T82 {
    public static final List a;
    public static final Set b;
    public static final Set c;
    public static final Set d;
    public static final Set e;
    public static final Set f;
    public static final Set g;
    public static final Set h;
    public static final Set i;
    public static final Set j;
    public static final Set k;
    public static final Set l;
    public static final Set m;
    public static final Set n;
    public static final C3208br2 o;
    public static final List p;
    public static final Map q;

    static {
        R82 r82 = R82.WIFI;
        C5911ly1 c5911ly1 = new C5911ly1("wifi", r82);
        C5911ly1 c5911ly2 = new C5911ly1("wi fi", r82);
        C5911ly1 c5911ly3 = new C5911ly1("wlan", r82);
        C5911ly1 c5911ly4 = new C5911ly1("vai fai", r82);
        C5911ly1 c5911ly5 = new C5911ly1("vaifai", r82);
        C5911ly1 c5911ly6 = new C5911ly1("vaee faee", r82);
        C5911ly1 c5911ly7 = new C5911ly1("vaeefaee", r82);
        C5911ly1 c5911ly8 = new C5911ly1("vaee fai", r82);
        C5911ly1 c5911ly9 = new C5911ly1("wai fai", r82);
        C5911ly1 c5911ly10 = new C5911ly1("waifai", r82);
        C5911ly1 c5911ly11 = new C5911ly1("oyaifai", r82);
        C5911ly1 c5911ly12 = new C5911ly1("oyai fai", r82);
        R82 r83 = R82.BLUETOOTH;
        C5911ly1 c5911ly13 = new C5911ly1("bluetooth", r83);
        C5911ly1 c5911ly14 = new C5911ly1("blutooth", r83);
        C5911ly1 c5911ly15 = new C5911ly1("blue tooth", r83);
        C5911ly1 c5911ly16 = new C5911ly1("blootooth", r83);
        C5911ly1 c5911ly17 = new C5911ly1("blututh", r83);
        C5911ly1 c5911ly18 = new C5911ly1("bloo tooth", r83);
        C5911ly1 c5911ly19 = new C5911ly1("bluetuth", r83);
        R82 r84 = R82.MOBILE_DATA;
        C5911ly1 c5911ly20 = new C5911ly1("mobile data", r84);
        C5911ly1 c5911ly21 = new C5911ly1("mobail data", r84);
        C5911ly1 c5911ly22 = new C5911ly1("mobail deta", r84);
        C5911ly1 c5911ly23 = new C5911ly1("mobile deta", r84);
        C5911ly1 c5911ly24 = new C5911ly1("data", r84);
        C5911ly1 c5911ly25 = new C5911ly1("deta", r84);
        C5911ly1 c5911ly26 = new C5911ly1("net", r84);
        C5911ly1 c5911ly27 = new C5911ly1("internet", r84);
        C5911ly1 c5911ly28 = new C5911ly1("intaranet", r84);
        C5911ly1 c5911ly29 = new C5911ly1("intarnet", r84);
        R82 r85 = R82.AIRPLANE;
        C5911ly1 c5911ly30 = new C5911ly1("airplane", r85);
        C5911ly1 c5911ly31 = new C5911ly1("aeroplane", r85);
        C5911ly1 c5911ly32 = new C5911ly1("flight", r85);
        C5911ly1 c5911ly33 = new C5911ly1("flait", r85);
        C5911ly1 c5911ly34 = new C5911ly1("eroplen", r85);
        C5911ly1 c5911ly35 = new C5911ly1("eyaraplen", r85);
        C5911ly1 c5911ly36 = new C5911ly1("eyarplen", r85);
        C5911ly1 c5911ly37 = new C5911ly1("earoplen", r85);
        C5911ly1 c5911ly38 = new C5911ly1("hawai jahaz", r85);
        C5911ly1 c5911ly39 = new C5911ly1("havaee jahaj", r85);
        C5911ly1 c5911ly40 = new C5911ly1("biman mod", r85);
        R82 r86 = R82.LOCATION;
        C5911ly1 c5911ly41 = new C5911ly1("location", r86);
        C5911ly1 c5911ly42 = new C5911ly1("gps", r86);
        C5911ly1 c5911ly43 = new C5911ly1("lokeshan", r86);
        C5911ly1 c5911ly44 = new C5911ly1("jeepeees", r86);
        C5911ly1 c5911ly45 = new C5911ly1("g p s", r86);
        R82 r87 = R82.NFC;
        C5911ly1 c5911ly46 = new C5911ly1("nfc", r87);
        C5911ly1 c5911ly47 = new C5911ly1("enefasee", r87);
        C5911ly1 c5911ly48 = new C5911ly1("n f c", r87);
        R82 r88 = R82.HOTSPOT;
        C5911ly1 c5911ly49 = new C5911ly1("hotspot", r88);
        C5911ly1 c5911ly50 = new C5911ly1("hot spot", r88);
        C5911ly1 c5911ly51 = new C5911ly1("hotaspot", r88);
        C5911ly1 c5911ly52 = new C5911ly1("hataspat", r88);
        C5911ly1 c5911ly53 = new C5911ly1("hotspat", r88);
        C5911ly1 c5911ly54 = new C5911ly1("hatspat", r88);
        C5911ly1 c5911ly55 = new C5911ly1("wifi hotspot", r88);
        C5911ly1 c5911ly56 = new C5911ly1("wi fi hotspot", r88);
        C5911ly1 c5911ly57 = new C5911ly1("wi fi hotaspot", r88);
        C5911ly1 c5911ly58 = new C5911ly1("wifi hotaspot", r88);
        C5911ly1 c5911ly59 = new C5911ly1("vaee faee hotaspot", r88);
        C5911ly1 c5911ly60 = new C5911ly1("vaeefaee hotaspot", r88);
        R82 r89 = R82.DARK_MODE;
        C5911ly1 c5911ly61 = new C5911ly1("dark mode", r89);
        C5911ly1 c5911ly62 = new C5911ly1("dark mod", r89);
        C5911ly1 c5911ly63 = new C5911ly1("dark theme", r89);
        C5911ly1 c5911ly64 = new C5911ly1("dark theem", r89);
        C5911ly1 c5911ly65 = new C5911ly1("dark thim", r89);
        C5911ly1 c5911ly66 = new C5911ly1("night mode", r89);
        C5911ly1 c5911ly67 = new C5911ly1("nait mod", r89);
        C5911ly1 c5911ly68 = new C5911ly1("black mode", r89);
        C5911ly1 c5911ly69 = new C5911ly1("blaik mod", r89);
        R82 r810 = R82.AUTO_ROTATE;
        C5911ly1 c5911ly70 = new C5911ly1("auto rotate", r810);
        C5911ly1 c5911ly71 = new C5911ly1("rotate", r810);
        C5911ly1 c5911ly72 = new C5911ly1("rotation", r810);
        C5911ly1 c5911ly73 = new C5911ly1("rotet", r810);
        C5911ly1 c5911ly74 = new C5911ly1("roteshan", r810);
        R82 r811 = R82.BATTERY_SAVER;
        C5911ly1 c5911ly75 = new C5911ly1("battery saver", r811);
        C5911ly1 c5911ly76 = new C5911ly1("power saving", r811);
        C5911ly1 c5911ly77 = new C5911ly1("battery saving", r811);
        C5911ly1 c5911ly78 = new C5911ly1("power saver", r811);
        C5911ly1 c5911ly79 = new C5911ly1("baitaree sevar", r811);
        C5911ly1 c5911ly80 = new C5911ly1("battery sevar", r811);
        C5911ly1 c5911ly81 = new C5911ly1("baitaree saver", r811);
        C5911ly1 c5911ly82 = new C5911ly1("pavar seving", r811);
        C5911ly1 c5911ly83 = new C5911ly1("pavar sevar", r811);
        C5911ly1 c5911ly84 = new C5911ly1("baitaree seving", r811);
        R82 r812 = R82.DND;
        List<C5911ly1> listI = AbstractC6820pM.i(c5911ly1, c5911ly2, c5911ly3, c5911ly4, c5911ly5, c5911ly6, c5911ly7, c5911ly8, c5911ly9, c5911ly10, c5911ly11, c5911ly12, c5911ly13, c5911ly14, c5911ly15, c5911ly16, c5911ly17, c5911ly18, c5911ly19, c5911ly20, c5911ly21, c5911ly22, c5911ly23, c5911ly24, c5911ly25, c5911ly26, c5911ly27, c5911ly28, c5911ly29, c5911ly30, c5911ly31, c5911ly32, c5911ly33, c5911ly34, c5911ly35, c5911ly36, c5911ly37, c5911ly38, c5911ly39, c5911ly40, c5911ly41, c5911ly42, c5911ly43, c5911ly44, c5911ly45, c5911ly46, c5911ly47, c5911ly48, c5911ly49, c5911ly50, c5911ly51, c5911ly52, c5911ly53, c5911ly54, c5911ly55, c5911ly56, c5911ly57, c5911ly58, c5911ly59, c5911ly60, c5911ly61, c5911ly62, c5911ly63, c5911ly64, c5911ly65, c5911ly66, c5911ly67, c5911ly68, c5911ly69, c5911ly70, c5911ly71, c5911ly72, c5911ly73, c5911ly74, c5911ly75, c5911ly76, c5911ly77, c5911ly78, c5911ly79, c5911ly80, c5911ly81, c5911ly82, c5911ly83, c5911ly84, new C5911ly1("do not disturb", r812), new C5911ly1("dnd", r812), new C5911ly1("disturb", r812), new C5911ly1("distarb", r812), new C5911ly1("deeenadee", r812), new C5911ly1("d n d", r812), new C5911ly1("pareshan n karen", r812), new C5911ly1("pareshan na karen", r812), new C5911ly1("pareshan na karo", r812));
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(listI, 10));
        for (C5911ly1 c5911ly85 : listI) {
            arrayList.add(new C5911ly1(AbstractC5868ln2.d0((String) c5911ly85.O, new char[]{' '}, 0, 6), (R82) c5911ly85.P));
        }
        a = AbstractC6552oM.k0(arrayList, new C9086xo1(29));
        b = B52.i("bluetooth", "blootooth", "hotspot", "hotaspot");
        c = B52.i("torch", "flashlight", "torchlight", "flaishalait", "tarch");
        d = B52.i("saver", "roaming", "calling", "tethering", "history", "scanning", "usage", "limit", "warning", "sharing", "accuracy", "sync", "direct", "password", "paasavard", "pasavard");
        e = B52.i("on", "aun", "an", "chalu", "chaloo", "chaaloo", "shuru", "shuroo", "enable", "start");
        f = B52.i("off", "of", "af", "aaf", "band", "bandh", "bnd", "disable");
        g = B52.i("haan", "han", "ha", "haa", "hn", "yes", "ok", "okay", "theek", "thik", "bilkul", "sure", "pakka", "zaroor", "jaroor", "jarur", "hyan");
        h = B52.i("karo", "kardo", "karde", "kar", "kijiye", "keejie", "karie", "jaldi", "jaldee");
        i = B52.i("mat", "nahi", "nahin", "naheen", "nai", "no", "ruko", "rehne", "rahne", "rahane", "cancel", "not", "dont");
        j = B52.i("karo", "kardo", "karde", "kijiye", "keejie", "karie", "kariye", "karna", "karana", "karen", "rakho", "rakhna", "rakhana", "kardena", "kardijiye");
        k = B52.i("do", "de", "dena", "den", "dein", "dijiye", "deejie", "dijie", "dao", "din");
        l = B52.i("please", "plij", "pleej", "jaldi", "jaldee", "abhi", "abhee", "yaar", "yar", "bhai", "babu", "jaan", "maya", "jarvis", "friday", "venom");
        m = B52.i("ko", "ka", "ki", "bhi", "bhee", "to", "mode", "mod", "abhi", "abhee", "please", "zara", "jara", "ta", "ti");
        n = B52.i("karo", "kar", "do", "de", "kardo", "karde", "the", "my", "mera", "meri", "mere", "meraa", "apna", "phone", "ka", "ke", "ki", "turn", "switch", "please");
        o = new C3208br2(K52.T);
        p = AbstractC6820pM.i("turned off", "turned on", "disabled", "enabled", "is off", "is on", "off", "on");
        q = PU0.g(new C5911ly1((char) 2392, (char) 2325), new C5911ly1((char) 2393, (char) 2326), new C5911ly1((char) 2394, (char) 2327), new C5911ly1((char) 2395, (char) 2332), new C5911ly1((char) 2396, (char) 2337), new C5911ly1((char) 2397, (char) 2338), new C5911ly1((char) 2398, (char) 2347), new C5911ly1((char) 2399, (char) 2351), new C5911ly1((char) 2524, (char) 2465), new C5911ly1((char) 2525, (char) 2466), new C5911ly1((char) 2527, (char) 2479));
    }

    public static ArrayList a(ArrayList arrayList) {
        Object next;
        ArrayList arrayList2 = new ArrayList();
        int size = 0;
        while (size < arrayList.size()) {
            Iterator it = a.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!d(size, arrayList, (List) ((C5911ly1) next).O));
            C5911ly1 c5911ly1 = (C5911ly1) next;
            if (c5911ly1 == null) {
                size++;
            } else {
                List list = (List) c5911ly1.O;
                arrayList2.add(new C5911ly1(AbstractC9316yf3.o(size, list.size() + size), c5911ly1.P));
                size += list.size();
            }
        }
        return arrayList2;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b4  */
    public static int b(String str, R82 r82, boolean z, S82 s82, long j2, long j3) {
        ArrayList<String> arrayListG = g(str);
        if (arrayListG.isEmpty()) {
            return 1;
        }
        ArrayList arrayListA = a(arrayListG);
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListA) {
            if (((C5911ly1) obj).P == r82) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add((ZB0) ((C5911ly1) it.next()).O);
        }
        if (!arrayList2.isEmpty()) {
            return 2;
        }
        if (s82 != null && s82.a == r82 && s82.b == z && j2 > s82.c) {
            long j4 = j3 - s82.d;
            if (0 <= j4 && j4 < 90001 && arrayListG.size() <= 12) {
                if (!arrayListG.isEmpty()) {
                    Iterator it2 = arrayListG.iterator();
                    while (it2.hasNext()) {
                        if (i.contains((String) it2.next())) {
                        }
                    }
                    if (!arrayListG.isEmpty()) {
                        for (String str2 : arrayListG) {
                            if (!g.contains(str2)) {
                            }
                            return 3;
                        }
                    }
                } else if (!arrayListG.isEmpty()) {
                    while (r5.hasNext()) {
                        if (!g.contains(str2) || e.contains(str2) || f.contains(str2) || h.contains(str2)) {
                            return 3;
                        }
                    }
                }
            }
        }
        return 4;
    }

    public static String c(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        String lowerCase = str.toLowerCase(Locale.ROOT);
        int length = lowerCase.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = lowerCase.charAt(i2);
            int type = Character.getType(cCharAt);
            boolean z = type == 6 || type == 8;
            Character ch = (Character) q.get(Character.valueOf(cCharAt));
            if (ch != null) {
                cCharAt = ch.charValue();
            }
            if (cCharAt != 2364 && cCharAt != 2492 && (Character.isLetterOrDigit(cCharAt) || z)) {
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }

    public static boolean d(int i2, ArrayList arrayList, List list) {
        if (list.size() + i2 > arrayList.size()) {
            return false;
        }
        int size = list.size();
        int i3 = 0;
        while (i3 < size) {
            String str = (String) list.get(i3);
            String str2 = (String) arrayList.get(i2 + i3);
            boolean z = i3 == AbstractC6820pM.f(list);
            if (!AbstractC2894ag3.b(str2, str) && ((!z || str.length() < 5 || !AbstractC8011tn2.u(str2, str, false)) && (list.size() != 1 || !b.contains(str) || !AbstractC8011tn2.l(str2, str, false)))) {
                return false;
            }
            i3++;
        }
        return true;
    }

    public static int e(String str, R82 r82) {
        List list;
        String strSubstring;
        if (str == null) {
            str = "";
        }
        int length = str.length();
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                i2 = -1;
                break;
            }
            char cCharAt = str.charAt(i2);
            if (cCharAt == ',' || cCharAt == '\n' || cCharAt == '.' || cCharAt == ':' || cCharAt == ';' || cCharAt == '|' || cCharAt == 2404) {
                break;
            }
            i2++;
        }
        if (i2 >= 0) {
            str = str.substring(0, i2);
        }
        String string = AbstractC5868ln2.s0(str).toString();
        if (string.length() == 0 || (list = (List) ((Map) o.getValue()).get(r82)) == null) {
            return -1;
        }
        int iIndexOf = list.indexOf(c(string));
        if (iIndexOf >= 0) {
            return iIndexOf;
        }
        String lowerCase = string.toLowerCase(Locale.ROOT);
        Iterator it = p.iterator();
        while (true) {
            if (!it.hasNext()) {
                strSubstring = string;
                break;
            }
            String str2 = (String) it.next();
            if (AbstractC8011tn2.l(lowerCase, " " + str2, false)) {
                strSubstring = string.substring(0, (string.length() - str2.length()) - 1);
                break;
            }
        }
        if (strSubstring.length() == string.length()) {
            return -1;
        }
        return list.indexOf(c(strSubstring));
    }

    public static R82 f(String str) {
        ArrayList arrayListG = g(str);
        if (arrayListG.isEmpty()) {
            return null;
        }
        for (C5911ly1 c5911ly1 : a) {
            List list = (List) c5911ly1.O;
            R82 r82 = (R82) c5911ly1.P;
            int size = arrayListG.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (d(i2, arrayListG, list)) {
                    if (r82 != R82.BATTERY_SAVER && !arrayListG.isEmpty()) {
                        Iterator it = arrayListG.iterator();
                        while (it.hasNext()) {
                            if (d.contains((String) it.next())) {
                                return null;
                            }
                        }
                    }
                    return r82;
                }
            }
        }
        return null;
    }

    public static ArrayList g(String str) {
        StringBuilder sb = new StringBuilder();
        if (str == null) {
            str = "";
        }
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            Character ch = (Character) q.get(Character.valueOf(cCharAt));
            if (ch != null) {
                cCharAt = ch.charValue();
            }
            sb.append(cCharAt);
        }
        List listD0 = AbstractC5868ln2.d0(AbstractC6392nk2.m(AbstractC6392nk2.i(sb.toString())), new char[]{' '}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listD0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:60:0x0107  */
    public static Boolean h(String str, R82 r82) {
        Boolean boolValueOf;
        ArrayList arrayListG = g(str);
        ArrayList<C5911ly1> arrayListA = a(arrayListG);
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(arrayListA, 10));
        Iterator it = arrayListA.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((ZB0) ((C5911ly1) it.next()).O).P));
        }
        Set setT0 = AbstractC6552oM.t0(arrayList);
        Boolean bool = null;
        for (C5911ly1 c5911ly1 : arrayListA) {
            ZB0 zb0 = (ZB0) c5911ly1.O;
            if (((R82) c5911ly1.P) == r82) {
                int i2 = zb0.P + 1;
                int i3 = 0;
                while (true) {
                    int size = arrayListG.size();
                    Set set = m;
                    Set set2 = f;
                    Set set3 = e;
                    if (i2 >= size || i3 > 2) {
                        int i4 = zb0.O;
                        int i5 = i4 - 1;
                        while (true) {
                            if (i5 >= 0 && i4 - i5 <= 4) {
                                String str2 = (String) arrayListG.get(i5);
                                boolean zContains = set3.contains(str2);
                                Set set4 = n;
                                if (zContains || set2.contains(str2)) {
                                    int i6 = i5 - 1;
                                    while (i6 >= 0 && set.contains(arrayListG.get(i6))) {
                                        i6--;
                                    }
                                    if (!setT0.contains(Integer.valueOf(i6))) {
                                        List listSubList = arrayListG.subList(i5 + 1, i4);
                                        if (!(listSubList instanceof Collection) || !listSubList.isEmpty()) {
                                            Iterator it2 = listSubList.iterator();
                                            while (true) {
                                                if (it2.hasNext()) {
                                                    if (!set4.contains((String) it2.next())) {
                                                    }
                                                }
                                            }
                                        }
                                        boolValueOf = Boolean.valueOf(zContains);
                                    }
                                } else if (set4.contains(str2)) {
                                    i5--;
                                }
                            }
                            boolValueOf = null;
                        }
                    } else {
                        String str3 = (String) arrayListG.get(i2);
                        boolean zContains2 = set3.contains(str3);
                        if (zContains2 || set2.contains(str3)) {
                            String str4 = (String) AbstractC6552oM.L(i2 + 1, arrayListG);
                            if (str4 != null) {
                                String str5 = (String) AbstractC6552oM.L(i2 + 2, arrayListG);
                                if (!j.contains(str4)) {
                                    boolean zEquals = str4.equals("kar");
                                    Set set5 = l;
                                    if (zEquals || str4.equals("kare") || str4.equals("kore") ? !(str5 == null || k.contains(str5) || set5.contains(str5)) : !set5.contains(str4)) {
                                        boolValueOf = null;
                                    }
                                } else if (AbstractC6552oM.B(i, str5)) {
                                    boolValueOf = null;
                                }
                            }
                            boolValueOf = Boolean.valueOf(zContains2);
                        } else {
                            if (!set.contains(str3)) {
                                i3++;
                            }
                            i2++;
                        }
                    }
                    if (boolValueOf == null) {
                        continue;
                    } else {
                        if (bool != null && !bool.equals(boolValueOf)) {
                            return null;
                        }
                        bool = boolValueOf;
                    }
                }
            }
        }
        return bool;
    }
}
