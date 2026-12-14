package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: Hw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0818Hw {
    public static final List a = AbstractC6820pM.i("speaker", "spikar", "spiker", "speakar", "spikr", "speeker", "speekar", "speker", "spekar", "sipikar", "handsfree", "स्पीकर", "स्पिकर", "सपीकर");
    public static final Set b = B52.i("loud", "लाउड");
    public static final Set c = B52.i("normal", "normally", "earpiece", "नॉर्मल");
    public static final Set d = B52.i("kaan", "kan", "कान");
    public static final Set e = B52.i("pe", "par", "per", "pr", "se", "पर", "पे", "से");
    public static final Set f;
    public static final LinkedHashSet g;
    public static final Set h;
    public static final LinkedHashSet i;
    public static final Set j;
    public static final LinkedHashSet k;
    public static final Set l;

    static {
        Set setI = B52.i("pe", "par", "per", "pr", "p", "se", "me", "mein", "ko", "ke", "on", "पर", "पे", "से", "में", "को", "के");
        Set setI2 = B52.i("na", "naa", "ना", "न");
        f = setI2;
        LinkedHashSet linkedHashSetG = B52.g(setI2, B52.i("mat", "nahi", "nahin", "nhi", "off", "band", "bina", "मत", "नहीं", "ऑफ", "ऑफ़", "बंद", "बिना"));
        g = linkedHashSetG;
        Set setI3 = B52.i("bina", "binaa", "bagair", "without", "no", "not", "बिना");
        h = setI3;
        i = B52.g(setI3, B52.i("on", "the", "to", "in", "open"));
        Set setI4 = B52.i("kar", "karo", "karna", "karke", "kardo", "karde", "kardena", "kariye", "kijiye", "karen", "do", "de", "dena", "dedo", "dijiye", "daal", "dal", "dalo", "daalo", "dalna", "daalna", "daaldo", "daldo", "daalde", "dalde", "daliye", "daaliye", "daalke", "dalke", "rakh", "rakho", "rakhna", "rakhdo", "rakhde", "rakhiye", "rakhke", "laga", "lagao", "lagana", "lagado", "lagade", "lagaiye", "lagake", "khol", "kholo", "kholna", "kholdo", "कर", "करो", "करना", "करके", "करें", "कीजिए", "दो", "दे", "देना", "दीजिए", "डाल", "डालो", "डालना", "डालदो", "डालिए", "रख", "रखो", "रखना", "रखिए", "लगा", "लगाओ", "लगाना", "लगाइए", "खोल", "खोलो");
        j = setI4;
        k = B52.g(B52.g(B52.g(setI, linkedHashSetG), setI4), B52.i("mode", "phone", "wala", "wale", "chalu", "chaalu", "open", "hi", "bhi", "मोड", "ऑन", "चालू", "ही", "भी"));
        l = B52.i("isko", "ise", "isse", "usko", "use", "ye", "yeh", "wo", "woh", "it", "this", "that", "call", "phone", "fone", "put", "please", "pls", "plz", "aur", "or", "and", "then", "phir", "fir", "to", "toh", "bhi", "hi", "yaar", "yar", "bhai", "boss", "maya", "ab", "jaldi", "zara", "jara", "ko", "ke", "le", "leke", "lekar", "lo", "is", "us", "ये", "यह", "वो", "इस", "उसे", "उसको", "इसको", "इसे", "कॉल", "फोन", "फ़ोन", "और", "तो", "भी", "ही", "यार", "भाई", "अब", "जल्दी", "को", "के", "ले", "लेके", "लो");
    }

    /* JADX WARN: Code duplicated, block: B:144:0x01bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:145:0x01a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:150:0x018a A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x0186  */
    /* JADX WARN: Code duplicated, block: B:87:0x018e  */
    public static C0610Fw a(String str) {
        boolean z;
        int i2;
        boolean z2;
        Iterable zb0;
        YB0 it;
        String str2;
        int i3 = 0;
        List listD0 = AbstractC5868ln2.d0(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC5868ln2.s0(Pattern.compile("\\s+").matcher(AbstractC2951au1.g("[^\\p{L}\\p{M}\\p{Nd}' ]", AbstractC8011tn2.r(AbstractC8011tn2.r(str.toLowerCase(Locale.ROOT), "\u200c", "", false), "\u200d", "", false), " ")).replaceAll(" ")).toString(), "loud speaker", "loudspeaker", false), "speaker phone", "speakerphone", false), "hands free", "handsfree", false), new char[]{' '}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listD0) {
            if (!AbstractC8011tn2.o((String) obj)) {
                arrayList.add(obj);
            }
        }
        boolean zIsEmpty = arrayList.isEmpty();
        EnumC0714Gw enumC0714Gw = EnumC0714Gw.Q;
        if (zIsEmpty) {
            return new C0610Fw(enumC0714Gw, str);
        }
        boolean[] zArr = new boolean[arrayList.size()];
        int i4 = 0;
        EnumC0714Gw enumC0714Gw2 = enumC0714Gw;
        while (i4 < arrayList.size()) {
            if (b.contains(arrayList.get(i4))) {
                z = true;
            } else {
                List list = a;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it2 = list.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (AbstractC5868ln2.x((CharSequence) arrayList.get(i4), (String) it2.next(), false)) {
                                z = true;
                            }
                        }
                    }
                }
                z = false;
            }
            boolean z3 = !z && c.contains(arrayList.get(i4));
            boolean z4 = (z || z3 || !d.contains(arrayList.get(i4))) ? false : true;
            if (z || z3 || z4) {
                int i5 = i4;
                while (true) {
                    i2 = i5 + 1;
                    if (i2 >= arrayList.size() || i5 - i4 >= 7 || !k.contains(arrayList.get(i2))) {
                        break;
                    }
                    i5 = i2;
                }
                if (!z4 || (i5 != i4 && e.contains(arrayList.get(i4 + 1)))) {
                    int i6 = i4;
                    while (true) {
                        int i7 = i6 - 1;
                        if (i7 < 0 || i4 - i6 >= 3 || zArr[i7] || !i.contains(arrayList.get(i7))) {
                            break;
                        }
                        i6--;
                    }
                    Iterable iterableO = AbstractC9316yf3.o(i6, i4);
                    if ((iterableO instanceof Collection) && ((Collection) iterableO).isEmpty()) {
                        zb0 = new ZB0(i4 + 1, i5, 1);
                        if (zb0 instanceof Collection) {
                            it = zb0.iterator();
                            while (true) {
                                if (it.Q) {
                                    int iA = it.a();
                                    str2 = (String) arrayList.get(iA);
                                    if (!g.contains(str2)) {
                                        z2 = true;
                                    }
                                } else {
                                    z2 = false;
                                }
                            }
                        } else {
                            it = zb0.iterator();
                            while (true) {
                                if (it.Q) {
                                    int iA2 = it.a();
                                    str2 = (String) arrayList.get(iA2);
                                    if (!g.contains(str2)) {
                                        z2 = true;
                                    }
                                } else {
                                    z2 = false;
                                }
                            }
                        }
                    } else {
                        YB0 it3 = iterableO.iterator();
                        while (true) {
                            if (!it3.Q) {
                                zb0 = new ZB0(i4 + 1, i5, 1);
                                if ((zb0 instanceof Collection) || !((Collection) zb0).isEmpty()) {
                                    it = zb0.iterator();
                                    while (true) {
                                        if (it.Q) {
                                            int iA3 = it.a();
                                            str2 = (String) arrayList.get(iA3);
                                            if (!g.contains(str2) && (!f.contains(str2) || iA3 <= 0 || !j.contains(arrayList.get(iA3 - 1)))) {
                                            }
                                        }
                                    }
                                }
                                z2 = false;
                            } else if (h.contains(arrayList.get(it3.a()))) {
                            }
                            z2 = true;
                        }
                    }
                    EnumC0714Gw enumC0714Gw3 = z != z2 ? EnumC0714Gw.O : EnumC0714Gw.P;
                    if (i6 <= i5) {
                        while (true) {
                            zArr[i6] = true;
                            if (i6 == i5) {
                                break;
                            }
                            i6++;
                        }
                    }
                    enumC0714Gw2 = enumC0714Gw3;
                    i4 = i2;
                }
            }
            i4++;
        }
        if (enumC0714Gw2 == enumC0714Gw) {
            return new C0610Fw(enumC0714Gw, str);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            int i8 = i3 + 1;
            if (i3 < 0) {
                AbstractC6820pM.q();
                throw null;
            }
            if (!zArr[i3]) {
                arrayList2.add(obj2);
            }
            i3 = i8;
        }
        return new C0610Fw(enumC0714Gw2, AbstractC6552oM.Q(arrayList2, " ", null, null, null, 62));
    }
}
