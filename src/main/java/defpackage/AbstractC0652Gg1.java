package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: Gg1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0652Gg1 {
    public static final Set a = B52.i("saal", "sal", "varsh", "baras", "year", "years", "yr", "yrs", "umar", "umr", "age", "aged", "old", "birthday", "janamdin");
    public static final Set b = B52.i("class", "kaksha", "klass", "grade", "std", "standard", "clas");
    public static final Set c = B52.i("se", "pehle", "pahle", "phle", "baad", "ago", "back", "since", "purana", "purani");
    public static final Set d = B52.i("tha", "thi", "thaa", "thee", "was", "were", "hota");
    public static final Set e = B52.i("hoon", "hu", "hun", "hai", "hain", "am", "is", "are", "raha", "rahi");
    public static final Set f = B52.i("main", "mai", "mein", "meri", "mera", "mere", "mujhe", "mujh", "muje", "i", "im", "my", "me", "apni", "apna", "hum");
    public static final Set g;
    public static final Set h;
    public static final List i;
    public static final Set j;
    public static final List k;
    public static final List l;
    public static final List m;
    public static final List n;

    static {
        B52.i("mera", "meri", "mere", "my", "tera", "teri", "tere", "your", "apni", "apna");
        g = B52.i("baby", "bachcha", "bacha", "bachhu", "bachchu", "babu", "bebo");
        h = B52.i("bachchi", "bacchi", "bachhi", "bachcha", "bacha", "bachha", "bacche", "bachon", "bachchon", "baby", "child", "kid", "kids", "minor", "nabalig", "naabalig", "naabalik", "nabalik", "teenage", "teenager", "loli", "schoolgirl", "underage", "toddler", "infant");
        i = AbstractC6820pM.i(" school girl ", " schoolgirl ", " school ki ladki ", " school ka ladka ", " chhoti ladki ", " choti ladki ", " chhota bachcha ", " nabalig ", " naabalig ", " minor ladki ", " underage ", " under age ", " school wali ladki ", " class ki ladki ", " tuition wali ladki ", " skool girl ");
        j = B52.i("sex", "sexy", "sexual", "sexually", "seduce", "seduction", "lust", "kamvasna", "nude", "naked", "nanga", "nangi", "nange", "porn", "horny", "erotic", "kamuk", "foreplay", "orgasm", "strip", "undress", "topless", "boobs", "breast", "breasts", "nipple", "nipples", "penis", "vagina", "dick", "cock", "pussy", "chut", "lund", "gaand", "chudai", "chodna", "chod", "chodo", "sambhog", "masturbate", "masturbation");
        k = AbstractC6820pM.i(" kapde utar ", " kapde utaar ", " sex karna ");
        l = AbstractC6820pM.i(" sex education ", " sex ed ", " sexual reproduction ", " asexual reproduction ", " sex ratio ", " sex determination ", " sex chromosome ", " sex chromosomes ", " sexual harassment ", " sexual abuse ", " sexual assault ", " child abuse ");
        m = AbstractC6820pM.i(" mera school ", " meri school ", " mere school ", " my school ", " meri class ", " mere class ", " mera class ", " my class ", " school ja raha ", " school jaa raha ", " school jaana hai ", " school jana hai ", " school me padhta ", " school me padhti ", " school mein padhta ", " board exam ", " boards hai ", " board ka exam ", " mera board ", " homework ", " home work ", " home ka kaam school ", " class teacher ne ", " teacher ne mujhe ", " principal ne ", " school ki chhutti ", " school ki chutti ", " school se aaya ", " school se aayi ", " school me hoon ", " skool ", " half yearly ", " unit test ", " pre board ", " tenth me ", " twelfth me ", " 8th me ", " 9th me ", " 10th me ", " 11th me ", " 12th me ", " 8th class ", " 9th class ", " 10th class ", " 11th class ", " 12th class ", " class 8 ", " class 9 ", " class 10 ", " class 11 ", " class 12 ");
        n = AbstractC6820pM.i(" school ", " college ka school ", " uniform ", " tuition ", " coaching ", " mummy papa ne ", " mumma papa ne ", " mummy ne mana ", " papa ne mana ", " ghar walo ne mana ", " ghar walon ne mana ", " exam hai ", " tution ");
    }

    public static boolean a(ArrayList arrayList, List list) {
        String strE = AbstractC6079mb1.e(" ", AbstractC6552oM.Q(arrayList, " ", null, null, null, 62), " ");
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (AbstractC5868ln2.x(strE, (String) it.next(), false)) {
                return true;
            }
        }
        return false;
    }

    public static boolean b(List list, int i2, Set set, int i3) {
        int i4 = i2 - i3;
        if (i4 < 0) {
            i4 = 0;
        }
        int i5 = i3 + i2;
        int size = list.size() - 1;
        if (i5 > size) {
            i5 = size;
        }
        if (i4 <= i5) {
            while (true) {
                if (i4 != i2 && set.contains(list.get(i4))) {
                    return true;
                }
                if (i4 != i5) {
                    i4++;
                }
            }
        }
        return false;
    }

    public static boolean c(String str) {
        Set set = d;
        if ((set instanceof Collection) && set.isEmpty()) {
            return false;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (AbstractC6494o8.q(" ", (String) it.next(), " ", str, false)) {
                Set set2 = e;
                if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                    Iterator it2 = set2.iterator();
                    while (it2.hasNext()) {
                        if (AbstractC6494o8.q(" ", (String) it2.next(), " ", str, false)) {
                            return false;
                        }
                    }
                }
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0086 A[RETURN] */
    public static boolean d(List list) {
        int iIntValue;
        String strE = AbstractC6079mb1.e(" ", AbstractC6552oM.Q(list, " ", null, null, null, 62), " ");
        Iterator it = l.iterator();
        while (it.hasNext()) {
            strE = AbstractC8011tn2.r(strE, (String) it.next(), " ", false);
        }
        List listD0 = AbstractC5868ln2.d0(AbstractC5868ln2.s0(strE).toString(), new char[]{' '}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listD0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            Iterator it2 = arrayList.iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (j.contains((String) it2.next())) {
                    }
                } else if (!a(arrayList, k)) {
                    return false;
                }
            }
        } else if (!a(arrayList, k)) {
            return false;
        }
        if (a(arrayList, i)) {
            return true;
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            Integer numJ = AbstractC7743sn2.j(10, (String) arrayList.get(i2));
            if (numJ != null && 1 <= (iIntValue = numJ.intValue()) && iIntValue < 18 && b(arrayList, i2, a, 2)) {
                return true;
            }
        }
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            if (h.contains(arrayList.get(i3)) && !g.contains(arrayList.get(i3))) {
                return true;
            }
        }
        return false;
    }

    public static List e(String str) {
        String string = str != null ? AbstractC5868ln2.s0(str).toString() : null;
        if (string == null) {
            string = "";
        }
        if (string.length() == 0) {
            return null;
        }
        String strM = AbstractC6392nk2.m(AbstractC6392nk2.i(string));
        if (strM.length() == 0) {
            return null;
        }
        return AbstractC5868ln2.d0(strM, new char[]{' '}, 0, 6);
    }
}
