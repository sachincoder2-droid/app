package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;

/* JADX INFO: renamed from: sn0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7741sn0 {
    public static final List a = AbstractC6820pM.i(" guard mod", " gard mod", " gaard mod", " garde mod", " away mod", " ave mod", " awe mod", " aave mod", " awey mod", " awaaz par lock", " awaz par lock", " aawaz par lock", " aavaj par lok", " aavaaj par lok", " awaj par lock", " pehra", " pahra", " pahara", " pehara", " paharedar", " pahredar", " pehredar", " nazar rakh", " najar rakh", " nojor rakh", " chokh rakh", " keep an eye", " watch my phone", " watch the phone", " nigrani", " nigarani", " nigaranee", " nigraanee", " nigaraanee", " chowkidar", " chaukidar", " chokidar", " chaukeedar", " chowkidaar", " chaukidaar", " kisi ko phone", " kisee ko fon", " kisi ko fon", " koi phone", " koi fon", " phone mat chh", " fon mat chh", " phone na chh", " fon na chh", " fon na dhare", " phone na dhare", " ja raha hoon", " ja raha hun", " ja raha hu ", " ja rahi hoon", " ja rahi hun", " ja rahi hu ", " jaa raha", " jaa rahi", " bahar ja", " baahar ja", " going out", " leaving ", " baire yachchhi", " baire jachchhi", " baire jacchi", " baire jachhi", " baire yachhi");
    public static final List b = AbstractC6820pM.i(" so ja ", " so jaa ", " sone ja ", " sone jaa ", " soja ", " sojaa ");
    public static final List c = AbstractC6820pM.i(" guard ", " gard ", " gaard ");
    public static final List d = AbstractC6820pM.i(" nahi", " nahin", " nai ", " mat ", " na karo", " na karna", " no ", " don t ", " dont ", " off ", " of ", " af ", " aaf ", " band", " bondho", " cancel", " hatao", " hata do", " rehne do", " rahne do", " stop", " disable", " lagbe na", " dorkar nei", " korbe na", " naheen", " nahee", " nhi ");
    public static final List e = AbstractC6820pM.i(" guardian", " gardiyan", " gaardiyan", " gardian", " gaurdian", " gaardian");
    public static final Set f = B52.i("voice", "vois", "voys", "voyas", "voyes", "boys", "bois", "boy", "boyaj", "boyas", "bayej", "bhayes", "bhoyes", "bhayej", "bhoys");
    public static final List g = AbstractC6820pM.i("guard", "gard", "gaard", "garden", "gardan", "gaardan", "guidanc", "gaidens", "gaidans");
    public static final Set h = B52.i("echo", "eko", "iko", "ekko", "ecko", "eco", "ico", "ekho");
    public static final Set i = B52.i("haan", "han", "ha", "haa", "hyan", "hya", "yes", "yeah", "ya", "ok", "okay", "oke", "theek", "thik", "thek", "sahi", "karo", "kar", "kardo", "koro", "kor", "chalu", "on", "laga", "lagao", "zaroor", "jarur", "jaroor", "pakka", "bilkul", "sure", "haanji", "accha", "achha", "acha");
    public static final Set j = B52.i("do", "de", "dijiye", "hai", "he", "ji", "na", "to", "toh", "bhai", "yaar", "please", "maya", "jarvis", "friday", "venom", "dao", "diyo", "ache", "achhe", "hmm", "hm", "ho", "gaya", "chalo", "abhi", "jaldi");

    public static EnumC7473rn0 a(String str, ArrayList arrayList, boolean z) {
        String string;
        int iNextIndex;
        int iNextIndex2;
        EnumC7206qn0 enumC7206qn0;
        boolean z2 = false;
        if (str != null && (string = AbstractC5868ln2.s0(str).toString()) != null) {
            if (string.length() <= 0) {
                string = null;
            }
            if (string != null) {
                String strD = d(string);
                if (b(strD)) {
                    return EnumC7473rn0.GUARDIAN;
                }
                EnumC7206qn0 enumC7206qn0E = e(strD);
                int iOrdinal = enumC7206qn0E.ordinal();
                if (iOrdinal == 0) {
                    return EnumC7473rn0.ASKED;
                }
                EnumC7473rn0 enumC7473rn0 = EnumC7473rn0.CALLED_OFF;
                if (iOrdinal == 1) {
                    return enumC7473rn0;
                }
                if (z) {
                    List listD0 = AbstractC5868ln2.d0(AbstractC5868ln2.s0(strD).toString(), new char[]{' '}, 0, 6);
                    ArrayList<String> arrayList2 = new ArrayList();
                    for (Object obj : listD0) {
                        if (((String) obj).length() > 0) {
                            arrayList2.add(obj);
                        }
                    }
                    int size = arrayList2.size();
                    if (1 <= size && size < 6 && !arrayList2.isEmpty()) {
                        for (String str2 : arrayList2) {
                            Set set = i;
                            if (set.contains(str2)) {
                                if (!arrayList2.isEmpty()) {
                                    Iterator it = arrayList2.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            String str3 = (String) it.next();
                                            if (!set.contains(str3) && !j.contains(str3)) {
                                                break;
                                            }
                                        }
                                    }
                                }
                                return EnumC7473rn0.YES_TO_QUESTION;
                            }
                        }
                    }
                }
                ArrayList arrayList3 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    String str4 = (String) it2.next();
                    arrayList3.add(new C5911ly1(e(d(str4)), Boolean.valueOf(b(d(str4)))));
                }
                ListIterator listIterator = arrayList3.listIterator(arrayList3.size());
                while (true) {
                    iNextIndex = -1;
                    if (!listIterator.hasPrevious()) {
                        iNextIndex2 = -1;
                        break;
                    }
                    C5911ly1 c5911ly1 = (C5911ly1) listIterator.previous();
                    if (c5911ly1.O == EnumC7206qn0.O && !((Boolean) c5911ly1.P).booleanValue()) {
                        iNextIndex2 = listIterator.nextIndex();
                        break;
                    }
                }
                ListIterator listIterator2 = arrayList3.listIterator(arrayList3.size());
                while (true) {
                    boolean zHasPrevious = listIterator2.hasPrevious();
                    enumC7206qn0 = EnumC7206qn0.Q;
                    if (!zHasPrevious) {
                        break;
                    }
                    C5911ly1 c5911ly2 = (C5911ly1) listIterator2.previous();
                    Object obj2 = c5911ly2.O;
                    if (obj2 == EnumC7206qn0.P || obj2 == enumC7206qn0 || ((Boolean) c5911ly2.P).booleanValue()) {
                        iNextIndex = listIterator2.nextIndex();
                        break;
                    }
                }
                if (iNextIndex2 >= 0 && iNextIndex2 > iNextIndex) {
                    z2 = true;
                }
                if (enumC7206qn0E == enumC7206qn0 && (z || z2)) {
                    return enumC7473rn0;
                }
                return z2 ? EnumC7473rn0.ASKED_EARLIER : EnumC7473rn0.NOT_ASKED;
            }
        }
        return EnumC7473rn0.NO_WORDS;
    }

    public static boolean b(String str) {
        List list = e;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (AbstractC5868ln2.x(str, (String) it.next(), false)) {
                    return true;
                }
            }
        }
        List listD0 = AbstractC5868ln2.d0(AbstractC5868ln2.s0(str).toString(), new char[]{' '}, 0, 6);
        int size = listD0.size() - 1;
        for (int i2 = 0; i2 < size; i2++) {
            if (f.contains(listD0.get(i2))) {
                List list2 = g;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        if (AbstractC8011tn2.u((String) listD0.get(i2 + 1), (String) it2.next(), false)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public static String c(long j2, long j3, String str, String str2) {
        String string;
        String string2;
        String str3 = null;
        if (str == null || (string = AbstractC5868ln2.s0(str).toString()) == null || string.length() <= 0) {
            string = null;
        }
        if (str2 != null && (string2 = AbstractC5868ln2.s0(str2).toString()) != null && string2.length() > 0) {
            str3 = string2;
        }
        return (string != null && (str3 == null || j3 <= j2)) ? string : str3;
    }

    public static String d(String str) {
        return AbstractC6079mb1.e(" ", AbstractC6392nk2.m(AbstractC6392nk2.i(str)), " ");
    }

    public static EnumC7206qn0 e(String str) {
        Integer numValueOf;
        for (String str2 : b) {
            str = AbstractC8011tn2.r(str, str2, AbstractC6079mb1.e(" ", AbstractC8011tn2.r(str2, " ", "", false), " "), false);
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = a.iterator();
        while (it.hasNext()) {
            AbstractC8159uM.u(f(str, (String) it.next()), arrayList);
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        if (!b(str)) {
            ArrayList arrayList3 = new ArrayList();
            Iterator it2 = c.iterator();
            while (it2.hasNext()) {
                AbstractC8159uM.u(f(str, (String) it2.next()), arrayList3);
            }
            ArrayList arrayList4 = new ArrayList();
            for (Object obj : arrayList3) {
                String string = AbstractC5868ln2.u0(str.substring(0, ((ZB0) obj).O)).toString();
                if (!h.contains(AbstractC5868ln2.j0(string, ' ', string))) {
                    arrayList4.add(obj);
                }
            }
            AbstractC8159uM.u(arrayList4, arrayList2);
        }
        ArrayList arrayList5 = new ArrayList();
        Iterator it3 = d.iterator();
        while (it3.hasNext()) {
            AbstractC8159uM.u(f(str, (String) it3.next()), arrayList5);
        }
        ArrayList arrayList6 = new ArrayList();
        for (Object obj2 : arrayList5) {
            ZB0 zb0 = (ZB0) obj2;
            if (!arrayList2.isEmpty()) {
                Iterator it4 = arrayList2.iterator();
                while (true) {
                    if (it4.hasNext()) {
                        ZB0 zb1 = (ZB0) it4.next();
                        int i2 = zb1.O;
                        int i3 = zb0.O;
                        if (i2 <= i3 && i3 <= zb1.P) {
                            break;
                        }
                    }
                }
            }
            arrayList6.add(obj2);
        }
        Iterator it5 = arrayList2.iterator();
        Integer numValueOf2 = null;
        if (it5.hasNext()) {
            numValueOf = Integer.valueOf(((ZB0) it5.next()).O);
            while (it5.hasNext()) {
                Integer numValueOf3 = Integer.valueOf(((ZB0) it5.next()).O);
                if (numValueOf.compareTo(numValueOf3) < 0) {
                    numValueOf = numValueOf3;
                }
            }
        } else {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : -1;
        Iterator it6 = arrayList6.iterator();
        if (it6.hasNext()) {
            numValueOf2 = Integer.valueOf(((ZB0) it6.next()).O);
            while (it6.hasNext()) {
                Integer numValueOf4 = Integer.valueOf(((ZB0) it6.next()).O);
                if (numValueOf2.compareTo(numValueOf4) < 0) {
                    numValueOf2 = numValueOf4;
                }
            }
        }
        int iIntValue2 = numValueOf2 != null ? numValueOf2.intValue() : -1;
        if (iIntValue < 0) {
            return iIntValue2 >= 0 ? EnumC7206qn0.Q : EnumC7206qn0.R;
        }
        return iIntValue2 > iIntValue ? EnumC7206qn0.P : EnumC7206qn0.O;
    }

    public static ArrayList f(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        int iL = AbstractC5868ln2.L(str, str2, 0, false, 6);
        while (iL >= 0) {
            arrayList.add(AbstractC9316yf3.o(iL, str2.length() + iL));
            iL = AbstractC5868ln2.L(str, str2, iL + 1, false, 4);
        }
        return arrayList;
    }
}
