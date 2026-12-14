package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: Ov, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1541Ov {
    public static final LinkedHashSet a = B52.g(B52.i("hello", "helo", "hallo", "halo", "haylo", "kaun", "koun", "kon", "kaunhai", "hai", "hain", "kya", "kiya", "phone", "fone", "call", "colle", "ringing"), B52.i("karo", "kar", "karna", "karke", "kardo", "karde", "karen", "kariye", "karta", "karti", "karte", "batao", "bata", "batana", "batado", "jana", "jaana", "jao", "aana", "aao", "khana", "khaana", "gana", "gaana", "bolo", "chalo", "dekho", "suno", "ruko", "baitho", "khelo", "pelo", "pehlo", "lao", "lena", "dena", "manao", "maano", "mano", "manna", "katora", "bandar", "bhandar", "select", "respect", "project", "subject", "recline", "shaant", "shant", "utna", "utni", "uthna", "utar", "uttar", "recipe", "except", "collect", "correct", "maya", "maaya", "mayaa", "hey", "heymaya", "माया"));
    public static final List b = AbstractC6820pM.i("रिजेक्ट", "अस्वीकार", "मना", "छोड़", "मत उठा", "बाद में", "kato", "kaato", "kat do", "katdo", "cut kar", "cut do", "cut the", "reject", "riject", "decline", "cancel", "disconnect", "hang up", "hangup", "band kar", "ignore", "mat utha", "nahi uthana", "nahi utha", "mana kar", "baad me", "baad mein", "busy hoon", "do not pick", "don't pick", "dont pick", "no no", "rehne do", "rahne do", "jaane do", "jane do", "chhod do", "chod do", "abhi nahi", "abhi mat", "silent kar", "kaat de", "kat de", "रहने दो");
    public static final List c = AbstractC6820pM.i("उठा", "रिसीव", "रिसिव", "स्वीकार", "ले लो", "हाँ", "हां", "अटेंड", "uthao", "utha", "utaho", "utalo", "uta lo", "utha lo", "receive", "resiv", "pick up", "pickup", "pick it up", "answer", "accept", "attend", "connect", "le lo", "lelo", "le le", "haan", "han ji", "haanji", "yes", "okay", "ok", "karo baat", "baat karo", "baat kara", "pick kar", "ha", "haa", "hn", "ji", "ji haan", "bilkul", "sure", "utha do", "uthado", "receive kar", "resiv kar");
    public static final Set d = B52.i("haan", "kato", "हाँ", "हां");
    public static final Set e = B52.i("kaat", "kat", "cut", "काट", "कट");
    public static final Set f = B52.i("kaato", "kato", "kaatiye", "katiye", "kaatdo", "katdo", "kaatde", "katde", "cutdo", "काटो", "काटिए", "काटिये");
    public static final Set g = B52.i("do", "de", "dena", "dedo", "den", "dijiye", "dijie", "kar", "karo", "kardo", "karde", "दो", "दे", "देना", "दें", "दीजिए", "दीजिये", "कर", "करो");
    public static final Set h = B52.i("call", "phone", "fone", "isko", "ise", "isse", "usko", "use", "ye", "yeh", "abhi", "yaar", "bhai", "boss", "maya", "to", "ko", "jaldi", "कॉल", "फोन", "फ़ोन", "इसे", "इसको", "ये", "अभी");
    public static final Set i = B52.i("mat", "dont", "don't", "मत");
    public static final Set j = B52.i("yaar", "yar", "bhai", "boss", "maya", "abhi", "jaldi", "please", "plz", "यार", "अभी");
    public static final Set k = B52.i("mat", "nahi", "nahin", "na", "no", "dont", "don't", "मत", "नहीं", "ना", "nope", "nai", "naa");
    public static final Set l = B52.i("yaar", "yar", "boss", "abhi", "maya", "arre", "are", "bhai", "ji", "ok", "उह", "अरे", "अभी");
    public static final List m = AbstractC6820pM.i("uthao", "utha", "uthalo", "utalo", "utao", "othao", "receive", "resiv", "pickup", "pikap", "answer", "anser", "accept", "attend", "lelo", "haan", "connect", "swikar");
    public static final List n = AbstractC6820pM.i("kaat", "kaato", "kato", "kaatdo", "katdo", "cut", "cutdo", "reject", "rijekt", "decline", "cancel", "kansal", "mana", "hatao", "ignore", "disconnect", "band", "chhodo", "chodo", "chhod");
    public static final Set o = B52.i("na", "naa", "ना", "न");

    /* JADX WARN: Code duplicated, block: B:223:0x015a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:224:? A[LOOP:11: B:67:0x0146->B:224:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x0142  */
    /* JADX WARN: Code duplicated, block: B:69:0x014c  */
    public static EnumC4827hv a(String str) {
        boolean z;
        Set set;
        List listSubList;
        Iterator it;
        boolean z2;
        LinkedHashSet linkedHashSet;
        boolean z3;
        EnumC4827hv enumC4827hvA;
        boolean zB = true;
        String string = AbstractC5868ln2.s0(Pattern.compile("\\s+").matcher(AbstractC2951au1.g("[^\\p{L}\\p{M}\\p{Nd}' ]", str.toLowerCase(Locale.ROOT), " ")).replaceAll(" ")).toString();
        if (string.length() == 0) {
            return null;
        }
        List listD0 = AbstractC5868ln2.d0(string, new char[]{' '}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listD0) {
            if (!AbstractC8011tn2.o((String) obj)) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        Set set2 = k;
        if (size >= 2 && o.contains(AbstractC6552oM.R(arrayList)) && !set2.contains(arrayList.get(arrayList.size() - 2)) && (enumC4827hvA = a(AbstractC6552oM.Q(AbstractC6552oM.E(arrayList), " ", null, null, null, 62))) != null) {
            return enumC4827hvA;
        }
        if (arrayList.isEmpty()) {
            z = false;
            break;
        }
        Iterator it2 = arrayList.iterator();
        while (true) {
            if (!it2.hasNext()) {
                z = false;
                break;
            }
            if (set2.contains((String) it2.next())) {
                z = true;
                break;
            }
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (true) {
            set = g;
            Set set3 = e;
            if (i2 >= size2) {
                Iterator it3 = arrayList.iterator();
                i2 = 0;
                while (true) {
                    if (!it3.hasNext()) {
                        i2 = -1;
                        break;
                    }
                    if (set3.contains((String) it3.next())) {
                        break;
                    }
                    i2++;
                }
                if (i2 < 0) {
                    i2 = -1;
                    break;
                }
                List listSubList2 = arrayList.subList(0, i2);
                if (!(listSubList2 instanceof Collection) || !listSubList2.isEmpty()) {
                    Iterator it4 = listSubList2.iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            listSubList = arrayList.subList(i2 + 1, arrayList.size());
                            if ((listSubList instanceof Collection) && listSubList.isEmpty()) {
                                break;
                            }
                            it = listSubList.iterator();
                            while (it.hasNext()) {
                                if (!j.contains((String) it.next())) {
                                }
                            }
                            break;
                        }
                        if (!h.contains((String) it4.next())) {
                        }
                        i2 = -1;
                        break;
                    }
                }
                listSubList = arrayList.subList(i2 + 1, arrayList.size());
                if (listSubList instanceof Collection) {
                    it = listSubList.iterator();
                    while (it.hasNext()) {
                        if (!j.contains((String) it.next())) {
                            i2 = -1;
                            break;
                        }
                    }
                    break;
                    break;
                }
                it = listSubList.iterator();
                while (it.hasNext()) {
                    if (!j.contains((String) it.next())) {
                        i2 = -1;
                        break;
                    }
                }
                break;
                break;
            }
            String str2 = (String) arrayList.get(i2);
            if (f.contains(str2) || (set3.contains(str2) && AbstractC6552oM.B(set, AbstractC6552oM.L(i2 + 1, arrayList)))) {
                break;
            }
            i2++;
        }
        EnumC4827hv enumC4827hv = EnumC4827hv.P;
        if (i2 >= 0) {
            Set set4 = i;
            if (!AbstractC6552oM.B(set4, AbstractC6552oM.L(i2 - 1, arrayList))) {
                int i3 = i2 + 1;
                Set set5 = set;
                if (AbstractC6552oM.B(set5, AbstractC6552oM.L(i3, arrayList))) {
                    i3 = i2 + 2;
                }
                if (AbstractC6552oM.B(set5, AbstractC6552oM.L(i3, arrayList))) {
                    i3++;
                }
                zB = AbstractC6552oM.B(set4, AbstractC6552oM.L(i3, arrayList));
            }
            if (zB) {
                return null;
            }
            return enumC4827hv;
        }
        if (b(string, arrayList, b)) {
            return enumC4827hv;
        }
        boolean zB2 = b(string, arrayList, c);
        EnumC4827hv enumC4827hv2 = EnumC4827hv.O;
        if (zB2) {
            return z ? enumC4827hv : enumC4827hv2;
        }
        if (arrayList.isEmpty()) {
            z2 = false;
            break;
        }
        Iterator it5 = arrayList.iterator();
        while (true) {
            if (!it5.hasNext()) {
                z2 = false;
                break;
            }
            if (set2.contains((String) it5.next())) {
                z2 = true;
                break;
            }
        }
        if (z2) {
            if (arrayList.isEmpty()) {
                z3 = true;
                break;
            }
            Iterator it6 = arrayList.iterator();
            while (true) {
                if (!it6.hasNext()) {
                    z3 = true;
                    break;
                }
                String str3 = (String) it6.next();
                if (!(set2.contains(str3) || l.contains(str3))) {
                    z3 = false;
                    break;
                }
            }
            if (z3) {
                return enumC4827hv;
            }
        }
        List listX0 = AbstractC6552oM.x0(arrayList);
        ArrayList<C5911ly1> arrayList2 = new ArrayList();
        Iterator it7 = listX0.iterator();
        while (true) {
            boolean zHasNext = it7.hasNext();
            linkedHashSet = a;
            if (!zHasNext) {
                break;
            }
            Object next = it7.next();
            C5911ly1 c5911ly1 = (C5911ly1) next;
            if ((linkedHashSet.contains((String) c5911ly1.O) || linkedHashSet.contains((String) c5911ly1.P)) ? false : true) {
                arrayList2.add(next);
            }
        }
        ArrayList arrayList3 = new ArrayList(AbstractC7088qM.r(arrayList2, 10));
        for (C5911ly1 c5911ly2 : arrayList2) {
            arrayList3.add(((String) c5911ly2.O) + ((String) c5911ly2.P));
        }
        ArrayList arrayListC0 = AbstractC6552oM.c0(arrayList3, arrayList);
        ArrayList<String> arrayList4 = new ArrayList();
        for (Object obj2 : arrayListC0) {
            String str4 = (String) obj2;
            if (!linkedHashSet.contains(str4) && Z93.i(str4).length() >= 4) {
                arrayList4.add(obj2);
            }
        }
        float fMax = 0.0f;
        float fMax2 = 0.0f;
        for (String str5 : arrayList4) {
            float f2 = Z93.i(str5).length() <= 5 ? 0.95f : 0.8f;
            Iterator it8 = m.iterator();
            while (it8.hasNext()) {
                float fM = Z93.m(Z93.i(str5), Z93.i((String) it8.next()));
                if (fM >= f2) {
                    fMax2 = Math.max(fMax2, fM);
                }
            }
            Iterator it9 = n.iterator();
            while (it9.hasNext()) {
                float fM2 = Z93.m(Z93.i(str5), Z93.i((String) it9.next()));
                if (fM2 >= f2) {
                    fMax = Math.max(fMax, fM2);
                }
            }
        }
        if (fMax <= 0.0f || fMax < fMax2) {
            if (fMax2 <= 0.0f) {
                return null;
            }
            if (!z) {
                return enumC4827hv2;
            }
        }
        return enumC4827hv;
    }

    public static final boolean b(String str, ArrayList arrayList, List list) {
        boolean zX;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (!d.contains(str2)) {
                if (!AbstractC5868ln2.y(str2, ' ') && str2.length() < 4) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= str2.length()) {
                            zX = arrayList.contains(str2);
                            break;
                        }
                        if (str2.charAt(i2) > 127) {
                            zX = AbstractC5868ln2.x(str, str2, false);
                            break;
                            break;
                        }
                        i2++;
                    }
                } else {
                    zX = AbstractC5868ln2.x(str, str2, false);
                    break;
                }
            } else {
                zX = arrayList.contains(str2);
            }
            if (zX) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0067  */
    /* JADX WARN: Code duplicated, block: B:23:0x006a  */
    public static C1437Nv c(String str) {
        EnumC4827hv enumC4827hvA;
        C0610Fw c0610FwA = AbstractC0818Hw.a(str);
        EnumC0714Gw enumC0714Gw = EnumC0714Gw.Q;
        EnumC0714Gw enumC0714Gw2 = c0610FwA.a;
        if (enumC0714Gw2 == enumC0714Gw) {
            enumC4827hvA = a(str);
        } else {
            String str2 = c0610FwA.b;
            List listD0 = AbstractC5868ln2.d0(str2, new char[]{' '}, 0, 6);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listD0) {
                if (!AbstractC8011tn2.o((String) obj)) {
                    arrayList.add(obj);
                }
            }
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (!AbstractC0818Hw.l.contains((String) it.next())) {
                        enumC4827hvA = a(str2);
                    }
                }
                if (enumC0714Gw2 == EnumC0714Gw.O) {
                    enumC4827hvA = EnumC4827hv.O;
                } else {
                    enumC4827hvA = null;
                }
            } else if (enumC0714Gw2 == EnumC0714Gw.O) {
                enumC4827hvA = EnumC4827hv.O;
            } else {
                enumC4827hvA = null;
            }
        }
        return new C1437Nv(enumC4827hvA, enumC0714Gw2);
    }
}
