package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: Vh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2213Vh {
    public static final Map a = PU0.g(new C5911ly1("yt music", Collections.singletonList("com.google.android.apps.youtube.music")), new C5911ly1("youtube music", Collections.singletonList("com.google.android.apps.youtube.music")), new C5911ly1("ytmusic", Collections.singletonList("com.google.android.apps.youtube.music")), new C5911ly1("youtube", Collections.singletonList("com.google.android.youtube")), new C5911ly1("yt", Collections.singletonList("com.google.android.youtube")), new C5911ly1("spotify", Collections.singletonList("com.spotify.music")), new C5911ly1("gaana", Collections.singletonList("com.gaana")), new C5911ly1("jiosaavn", Collections.singletonList("com.jio.media.jiobeats")), new C5911ly1("saavn", Collections.singletonList("com.jio.media.jiobeats")), new C5911ly1("wynk", Collections.singletonList("com.bsbportal.music")), new C5911ly1("amazon music", Collections.singletonList("com.amazon.mp3")), new C5911ly1("whatsapp", AbstractC6820pM.i("com.whatsapp", "com.whatsapp.w4b")), new C5911ly1("whats app", AbstractC6820pM.i("com.whatsapp", "com.whatsapp.w4b")), new C5911ly1("whatsapp business", AbstractC6820pM.i("com.whatsapp.w4b", "com.whatsapp")), new C5911ly1("business whatsapp", AbstractC6820pM.i("com.whatsapp.w4b", "com.whatsapp")), new C5911ly1("wa business", AbstractC6820pM.i("com.whatsapp.w4b", "com.whatsapp")), new C5911ly1("instagram", Collections.singletonList("com.instagram.android")), new C5911ly1("insta", Collections.singletonList("com.instagram.android")), new C5911ly1("facebook", Collections.singletonList("com.facebook.katana")), new C5911ly1("fb", Collections.singletonList("com.facebook.katana")), new C5911ly1("messenger", Collections.singletonList("com.facebook.orca")), new C5911ly1("telegram", Collections.singletonList("org.telegram.messenger")), new C5911ly1("snapchat", Collections.singletonList("com.snapchat.android")), new C5911ly1("twitter", Collections.singletonList("com.twitter.android")), new C5911ly1("x", Collections.singletonList("com.twitter.android")), new C5911ly1("chrome", Collections.singletonList("com.android.chrome")), new C5911ly1("maps", Collections.singletonList("com.google.android.apps.maps")), new C5911ly1("google maps", Collections.singletonList("com.google.android.apps.maps")), new C5911ly1("gmail", Collections.singletonList("com.google.android.gm")), new C5911ly1("play store", Collections.singletonList("com.android.vending")), new C5911ly1("netflix", Collections.singletonList("com.netflix.mediaclient")), new C5911ly1("hotstar", AbstractC6820pM.i("in.startv.hotstar", "in.startv.hotstar.dplus")), new C5911ly1("prime video", Collections.singletonList("com.amazon.avod.thirdpartyclient")), new C5911ly1("paytm", Collections.singletonList("net.one97.paytm")), new C5911ly1("phonepe", Collections.singletonList("com.phonepe.app")), new C5911ly1("gpay", Collections.singletonList("com.google.android.apps.nbu.paisa.user")), new C5911ly1("google pay", Collections.singletonList("com.google.android.apps.nbu.paisa.user")), new C5911ly1("google play store", Collections.singletonList("com.android.vending")), new C5911ly1("google play", Collections.singletonList("com.android.vending")), new C5911ly1("playstore", Collections.singletonList("com.android.vending")), new C5911ly1("google chrome", Collections.singletonList("com.android.chrome")), new C5911ly1("google photos", Collections.singletonList("com.google.android.apps.photos")), new C5911ly1("google drive", Collections.singletonList("com.google.android.apps.docs")), new C5911ly1("google", Collections.singletonList("com.google.android.googlequicksearchbox")));
    public static final FU0 b;
    public static final Map c;
    public static final Set d;
    public static final LQ1 e;
    public static final Set f;
    public static final Map g;

    static {
        EnumC3703di enumC3703di;
        EnumC3703di enumC3703di2;
        EnumC3703di enumC3703di3;
        EnumC3703di enumC3703di4;
        EnumC3703di enumC3703di5;
        EnumC3703di enumC3703di6;
        EnumC3703di enumC3703di7;
        EnumC3703di enumC3703di8;
        EnumC3703di enumC3703di9;
        FU0 fu0 = new FU0();
        Iterator it = AbstractC6820pM.i("gallery", "gallary", "galery", "gallerry", "photos", "photo", "photoes", "photo gallery", "gallery app", "photo app", "album", "albums", "images", "image gallery", "pictures", "picture gallery", "photu", "photos app").iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            enumC3703di = EnumC3703di.O;
            if (!zHasNext) {
                break;
            } else {
                fu0.put((String) it.next(), enumC3703di);
            }
        }
        Iterator it2 = AbstractC6820pM.i("camera", "kamera", "camera app", "kaimra").iterator();
        while (true) {
            boolean zHasNext2 = it2.hasNext();
            enumC3703di2 = EnumC3703di.P;
            if (!zHasNext2) {
                break;
            } else {
                fu0.put((String) it2.next(), enumC3703di2);
            }
        }
        Iterator it3 = AbstractC6820pM.i("settings", "setting", "settings app", "phone settings", "system settings", "mobile settings", "sattings", "setings").iterator();
        while (true) {
            boolean zHasNext3 = it3.hasNext();
            enumC3703di3 = EnumC3703di.Q;
            if (!zHasNext3) {
                break;
            } else {
                fu0.put((String) it3.next(), enumC3703di3);
            }
        }
        Iterator it4 = AbstractC6820pM.i("phone", "dialer", "dialler", "phone app", "dial pad", "dialpad", "keypad", "call app", "phone dialer", "caller").iterator();
        while (true) {
            boolean zHasNext4 = it4.hasNext();
            enumC3703di4 = EnumC3703di.R;
            if (!zHasNext4) {
                break;
            } else {
                fu0.put((String) it4.next(), enumC3703di4);
            }
        }
        Iterator it5 = AbstractC6820pM.i("contacts", "contact", "contacts app", "contact app", "phonebook", "phone book", "address book").iterator();
        while (true) {
            boolean zHasNext5 = it5.hasNext();
            enumC3703di5 = EnumC3703di.S;
            if (!zHasNext5) {
                break;
            } else {
                fu0.put((String) it5.next(), enumC3703di5);
            }
        }
        Iterator it6 = AbstractC6820pM.i("messages", "message", "messages app", "message app", "sms", "sms app", "messaging", "text messages", "texts").iterator();
        while (true) {
            boolean zHasNext6 = it6.hasNext();
            enumC3703di6 = EnumC3703di.T;
            if (!zHasNext6) {
                break;
            } else {
                fu0.put((String) it6.next(), enumC3703di6);
            }
        }
        Iterator it7 = AbstractC6820pM.i("browser", "web browser", "internet browser", "internet").iterator();
        while (true) {
            boolean zHasNext7 = it7.hasNext();
            enumC3703di7 = EnumC3703di.U;
            if (!zHasNext7) {
                break;
            } else {
                fu0.put((String) it7.next(), enumC3703di7);
            }
        }
        Iterator it8 = AbstractC6820pM.i("clock", "alarm", "alarms", "alarm clock", "timer", "stopwatch").iterator();
        while (true) {
            boolean zHasNext8 = it8.hasNext();
            enumC3703di8 = EnumC3703di.V;
            if (!zHasNext8) {
                break;
            } else {
                fu0.put((String) it8.next(), enumC3703di8);
            }
        }
        Iterator it9 = AbstractC6820pM.i("email", "e mail", "mail", "email app", "mail app").iterator();
        while (true) {
            boolean zHasNext9 = it9.hasNext();
            enumC3703di9 = EnumC3703di.W;
            if (!zHasNext9) {
                break;
            } else {
                fu0.put((String) it9.next(), enumC3703di9);
            }
        }
        for (Iterator it10 = AbstractC6820pM.i("calendar", "calender", "calendar app").iterator(); it10.hasNext(); it10 = it10) {
            fu0.put((String) it10.next(), EnumC3703di.X);
        }
        Iterator it11 = AbstractC6820pM.i("gailari", "gaileri", "fotos", "foto").iterator();
        while (it11.hasNext()) {
            fu0.put((String) it11.next(), enumC3703di);
        }
        fu0.put("kaimara", enumC3703di2);
        Iterator it12 = AbstractC6820pM.i("seting", "setings").iterator();
        while (it12.hasNext()) {
            fu0.put((String) it12.next(), enumC3703di3);
        }
        b = fu0.b();
        c = PU0.g(new C5911ly1("face book", "facebook"), new C5911ly1("facebuk", "facebook"), new C5911ly1("you tube", "youtube"), new C5911ly1("utube", "youtube"), new C5911ly1("insta gram", "instagram"), new C5911ly1("what s app", "whatsapp"), new C5911ly1("whats app", "whatsapp"), new C5911ly1("watsapp", "whatsapp"), new C5911ly1("whatsap", "whatsapp"), new C5911ly1("watsap", "whatsapp"), new C5911ly1("fesabuk", "facebook"), new C5911ly1("fesbuk", "facebook"), new C5911ly1("yutyub", "youtube"), new C5911ly1("yutub", "youtube"), new C5911ly1("vhatsep", "whatsapp"), new C5911ly1("vhatsaip", "whatsapp"), new C5911ly1("vhatsap", "whatsapp"), new C5911ly1("votsaip", "whatsapp"), new C5911ly1("votsep", "whatsapp"), new C5911ly1("votsap", "whatsapp"), new C5911ly1("krom", "chrome"), new C5911ly1("gugal", "google"), new C5911ly1("jimel", "gmail"), new C5911ly1("teligram", "telegram"), new C5911ly1("snaipachait", "snapchat"), new C5911ly1("netafliks", "netflix"), new C5911ly1("ple stor", "play store"), new C5911ly1("plestor", "play store"), new C5911ly1("maips", "maps"), new C5911ly1("fonape", "phonepe"), new C5911ly1("petiem", "paytm"), new C5911ly1("tvitar", "twitter"), new C5911ly1("spotifai", "spotify"), new C5911ly1("hotastar", "hotstar"), new C5911ly1("yutyub myujik", "youtube music"));
        d = B52.i("app", "apps", "application", "wala", "wali", "waala", "waali", "khol", "kholo", "kholna", "open", "the", "my", "mera", "meri", "vo", "wo", "ye");
        e = new LQ1("\\s+");
        f = B52.i("aip", "ep", "kholo", "khol", "opan");
        g = PU0.g(new C5911ly1(enumC3703di, "gallery"), new C5911ly1(enumC3703di2, "camera"), new C5911ly1(enumC3703di3, "settings"), new C5911ly1(enumC3703di4, "phone"), new C5911ly1(enumC3703di5, "contacts"), new C5911ly1(enumC3703di6, "messages"), new C5911ly1(enumC3703di7, "browser"), new C5911ly1(enumC3703di8, "clock"), new C5911ly1(enumC3703di9, "email"), new C5911ly1(EnumC3703di.X, "calendar"));
    }

    public static String a(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        String lowerCase = str.toLowerCase(Locale.ROOT);
        int length = lowerCase.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = lowerCase.charAt(i);
            if (!Character.isLetterOrDigit(cCharAt)) {
                cCharAt = ' ';
            }
            sb.append(cCharAt);
        }
        return e.g(AbstractC6494o8.l(sb), " ");
    }

    public static C7866tF2 b(C0854If c0854If, String str) {
        boolean z = false;
        String strA = a(c0854If.b);
        List listD0 = AbstractC5868ln2.d0(strA, new char[]{' '}, 0, 6);
        ArrayList<String> arrayList = new ArrayList();
        for (Object obj : listD0) {
            if (!AbstractC8011tn2.o((String) obj)) {
                arrayList.add(obj);
            }
        }
        Integer numValueOf = Integer.valueOf(arrayList.size());
        if (!arrayList.isEmpty()) {
            for (String str2 : arrayList) {
                if (AbstractC2894ag3.b(str2, str) || (str.length() >= 3 && AbstractC8011tn2.u(str2, str, false))) {
                    z = true;
                    break;
                }
            }
        }
        return new C7866tF2(numValueOf, Boolean.valueOf(z), Integer.valueOf(strA.length()));
    }

    /* JADX WARN: Code duplicated, block: B:167:0x0314  */
    public static AbstractC1901Sh c(String str, List list, LinkedHashMap linkedHashMap) {
        int i;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i2;
        C0854If c0854If;
        C0854If c0854If2;
        int i3 = 10;
        int i4 = 0;
        String strA = a(str);
        if (strA.length() == 0) {
            return new C1797Rh(Q50.O);
        }
        int iF = PU0.f(AbstractC7088qM.r(list, 10));
        if (iF < 16) {
            iF = 16;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iF);
        for (Object obj : list) {
            linkedHashMap2.put(((C0854If) obj).a, obj);
        }
        String str2 = (String) linkedHashMap.get(strA);
        if (str2 != null && (c0854If2 = (C0854If) linkedHashMap2.get(str2)) != null) {
            return new C1589Ph(c0854If2, EnumC1693Qh.O);
        }
        List list2 = (List) a.get(strA);
        if (list2 != null) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                C0854If c0854If3 = (C0854If) linkedHashMap2.get((String) it.next());
                if (c0854If3 != null) {
                    return new C1589Ph(c0854If3, EnumC1693Qh.P);
                }
            }
        }
        String string = AbstractC5868ln2.s0(str).toString();
        char c2 = ' ';
        if (AbstractC5868ln2.y(string, '.') && !AbstractC5868ln2.y(string, ' ') && string.length() > 3 && (c0854If = (C0854If) linkedHashMap2.get(AbstractC5868ln2.s0(str).toString())) != null) {
            return new C1589Ph(c0854If, EnumC1693Qh.Q);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (a(((C0854If) obj2).b).equals(strA)) {
                arrayList.add(obj2);
            }
        }
        if (arrayList.size() == 1) {
            return new C1589Ph((C0854If) arrayList.get(0), EnumC1693Qh.R);
        }
        if (arrayList.size() > 1) {
            return new C1485Oh(AbstractC6552oM.l0(arrayList, 4));
        }
        int i5 = 6;
        List listD0 = AbstractC5868ln2.d0(strA, new char[]{' '}, 0, 6);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : listD0) {
            if (!AbstractC8011tn2.o((String) obj3)) {
                arrayList2.add(obj3);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj4 : list) {
            List listD1 = AbstractC5868ln2.d0(a(((C0854If) obj4).b), new char[]{' '}, 0, 6);
            ArrayList arrayList4 = new ArrayList();
            for (Object obj5 : listD1) {
                if (!AbstractC8011tn2.o((String) obj5)) {
                    arrayList4.add(obj5);
                }
            }
            if (arrayList2.isEmpty()) {
                arrayList3.add(obj4);
                break;
            }
            Iterator it2 = arrayList2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    arrayList3.add(obj4);
                    break;
                    break;
                }
                String str3 = (String) it2.next();
                if (arrayList4.isEmpty()) {
                    break;
                }
                Iterator it3 = arrayList4.iterator();
                do {
                    if (!it3.hasNext()) {
                        break;
                    }
                } while (!AbstractC8011tn2.u((String) it3.next(), str3, false));
            }
        }
        int size = arrayList3.size();
        EnumC1693Qh enumC1693Qh = EnumC1693Qh.S;
        if (size == 1) {
            return new C1589Ph((C0854If) arrayList3.get(0), enumC1693Qh);
        }
        if (arrayList3.size() > 1) {
            List listK0 = AbstractC6552oM.k0(arrayList3, new C8751wa(i3));
            int length = a(((C0854If) listK0.get(0)).b).length();
            if (listK0.isEmpty()) {
                i2 = 0;
            } else {
                Iterator it4 = listK0.iterator();
                i2 = 0;
                while (it4.hasNext()) {
                    if (a(((C0854If) it4.next()).b).length() == length && (i2 = i2 + 1) < 0) {
                        AbstractC6820pM.p();
                        throw null;
                    }
                }
            }
            return i2 == 1 ? new C1589Ph((C0854If) listK0.get(0), enumC1693Qh) : new C1485Oh(AbstractC6552oM.l0(listK0, 4));
        }
        if (arrayList2.size() >= 2) {
            ArrayList arrayList5 = new ArrayList();
            for (Object obj6 : list) {
                List listD2 = AbstractC5868ln2.d0(a(((C0854If) obj6).b), new char[]{c2}, 0, i5);
                ArrayList arrayList6 = new ArrayList();
                for (Object obj7 : listD2) {
                    if (!AbstractC8011tn2.o((String) obj7)) {
                        arrayList6.add(obj7);
                    }
                }
                if (!arrayList6.isEmpty()) {
                    if (arrayList6.isEmpty()) {
                        z2 = false;
                        break;
                    }
                    Iterator it5 = arrayList6.iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            z2 = false;
                            break;
                        }
                        if (((String) it5.next()).length() >= 3) {
                            z2 = true;
                            break;
                        }
                    }
                    if (z2) {
                        if (!arrayList6.isEmpty()) {
                            Iterator it6 = arrayList6.iterator();
                            while (true) {
                                if (!it6.hasNext()) {
                                    z3 = true;
                                    break;
                                }
                                String str4 = (String) it6.next();
                                if (!arrayList2.isEmpty()) {
                                    Iterator it7 = arrayList2.iterator();
                                    while (true) {
                                        if (!it7.hasNext()) {
                                            z4 = false;
                                            break;
                                        }
                                        String str5 = (String) it7.next();
                                        if (AbstractC2894ag3.b(str4, str5) || (str5.length() >= 3 && AbstractC8011tn2.u(str4, str5, false))) {
                                            z4 = true;
                                            break;
                                        }
                                    }
                                } else {
                                    z4 = false;
                                }
                                if (!z4) {
                                    z3 = false;
                                    break;
                                }
                            }
                        } else {
                            z3 = true;
                        }
                        z = z3;
                    }
                }
                if (z) {
                    arrayList5.add(obj6);
                }
                i5 = 6;
                c2 = ' ';
            }
            if (!arrayList5.isEmpty()) {
                String str6 = (String) AbstractC6552oM.R(arrayList2);
                List listK1 = AbstractC6552oM.k0(arrayList5, new C2109Uh(new C2109Uh(new C2005Th(str6, i4), str6, 1), str6, 0));
                C7866tF2 c7866tF2B = b((C0854If) listK1.get(0), str6);
                if (listK1.isEmpty()) {
                    i = 0;
                } else {
                    Iterator it8 = listK1.iterator();
                    i = 0;
                    while (it8.hasNext()) {
                        if (b((C0854If) it8.next(), str6).equals(c7866tF2B) && (i = i + 1) < 0) {
                            AbstractC6820pM.p();
                            throw null;
                        }
                    }
                }
                return i == 1 ? new C1589Ph((C0854If) listK1.get(0), EnumC1693Qh.T) : new C1485Oh(AbstractC6552oM.l0(listK1, 4));
            }
        }
        List listJ = Z93.j(strA, list, 0.4f, C3673dc.c0);
        ArrayList arrayList7 = new ArrayList();
        for (Object obj8 : listJ) {
            if (((Number) ((C5911ly1) obj8).P).floatValue() >= 0.62f) {
                arrayList7.add(obj8);
            }
        }
        if (arrayList7.isEmpty()) {
            List listL0 = AbstractC6552oM.l0(listJ, 4);
            ArrayList arrayList8 = new ArrayList(AbstractC7088qM.r(listL0, 10));
            Iterator it9 = listL0.iterator();
            while (it9.hasNext()) {
                arrayList8.add((C0854If) ((C5911ly1) it9.next()).O);
            }
            return new C1797Rh(arrayList8);
        }
        int size2 = arrayList7.size();
        EnumC1693Qh enumC1693Qh2 = EnumC1693Qh.V;
        if (size2 != 1 && ((Number) ((C5911ly1) arrayList7.get(0)).P).floatValue() - ((Number) ((C5911ly1) arrayList7.get(1)).P).floatValue() < 0.08f) {
            List listL1 = AbstractC6552oM.l0(arrayList7, 4);
            ArrayList arrayList9 = new ArrayList(AbstractC7088qM.r(listL1, 10));
            Iterator it10 = listL1.iterator();
            while (it10.hasNext()) {
                arrayList9.add((C0854If) ((C5911ly1) it10.next()).O);
            }
            return new C1485Oh(arrayList9);
        }
        return new C1589Ph((C0854If) ((C5911ly1) arrayList7.get(0)).O, enumC1693Qh2);
    }

    public static String d(String str) {
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) >= 128) {
                String strR = AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC6392nk2.m(AbstractC6392nk2.i(str)), "aa", "a", false), "ee", "i", false), "oo", "u", false);
                if (!AbstractC8011tn2.o(strR)) {
                    return strR;
                }
                return null;
            }
        }
        return null;
    }

    public static Set e(LinkedHashMap linkedHashMap, List list) {
        HashSet hashSet = new HashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            hashSet.add(((C0854If) it.next()).a);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (!hashSet.contains((String) entry.getValue())) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        return AbstractC6552oM.t0(linkedHashMap2.keySet());
    }
}
