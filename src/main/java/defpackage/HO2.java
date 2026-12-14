package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class HO2 {
    public static final List a = AbstractC6820pM.i(" kya bol", " kya keh", " kya kah", " kya likh", " kya bhej", " kya message", " kya msg", " kya sun", " kya kehna", " message kya", " kya hai message", " what should i say", " what to say", " what should it say", " what do you want to say", " what message", " ki bolbo", " ki bolte", " ki likh", " ki pathab");
    public static final List b = AbstractC6820pM.i(" dobara ", " dubara ", " dobaara ", " phir se ", " fir se ", " phirse ", " firse ", " ek baar aur ", " ek bar aur ", " ek baar phir ", " ek bar phir ", " ek baar fir ", " ek bar fir ", " try again ", " try kar", " try kor", " trai kar", " trai kor", " retry", " again ", " aabar try", " abar try", " aabar trai", " abar trai", " aabar kar", " abar kar", " aabar kor", " abar kor", " aar ekabar", " ar ekbar", " aar ekbar", " ar ekabar", " ekbar try", " ekabar trai");
    public static final List c = AbstractC6820pM.i(" mat bhej", " na bhej", " nahi bhejna", " nahin bhejna", " rehne do", " rahne do", " rehne de", " rahne de", " rahane do", " rahane de", " cancel", " mat pathao", " pathiyo na", " pathabe na", " naheen bhej", " nahee bhej", " nhi bhej");
    public static final List d = AbstractC6820pM.i("voice", "vois", "voys", "voyas", "bhayes", "bhoyes", "awaaz", "aawaz", "awaz", "aavaaj", "aavaj", "awaj", "audio", "record", " bhej", " send", " pathao", " pathiye", " note", " not ");
    public static final List e = AbstractC6820pM.i("voice", "vois", "voys", "voyas", "voyes", "bhayes", "bhoyes", "bhayej", "bhoys", "awaaz", "aawaz", "awaz", "aawaaz", "aavaaj", "aavaj", "avaaj", "avaj", "awaj", "aawaj", "aavaz", "aoyaj", "oyaj", "audio", "odio", "aadiyo", "audiyo", "record", "rikord", "recod", "rekord", " bol ke", " bolke", " bol kar", " bolkar", " sunake", " suna ke", " sunaa ke");
    public static final List f = AbstractC6820pM.i(" taraf se ", " tarf se ", " pokkho theke", " pakkho theke", " bol rahi hoon", " bol rahi hun", " bol rahi hu ");
    public static final Set g = B52.i("maya", "maaya", "jarvis", "jervis", "jarbhis", "jarvish", "friday", "fraide", "fraaide", "venom", "venam", "bhenam", "bhenom");
    public static final Set h = B52.i("hey", "hi", "hello", "o", "oh", "are", "arre", "arey", "suno", "sun", "bhai", "sir", "na", "to", "ji", "haa", "ok", "okay", "kya", "hua", "hui", "acha", "achha", "accha", "yaar", "boss", "please", "ae", "e");

    public static ArrayList a(String str) {
        List listD0 = AbstractC5868ln2.d0(AbstractC5868ln2.s0(c(str)).toString(), new char[]{' '}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listD0) {
            if (((String) obj).length() >= 2) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r((String) it.next(), "aa", "a", false), "ee", "i", false), "oo", "u", false));
        }
        return arrayList2;
    }

    public static BO2 b(String str) {
        String strC = c(str);
        int i = -1;
        int length = -1;
        for (String str2 : c) {
            int iO = AbstractC5868ln2.O(6, strC, str2, false);
            if (iO > i) {
                length = str2.length() + iO;
                i = iO;
            }
        }
        if (i >= 0) {
            List list = d;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                do {
                    if (it.hasNext()) {
                    }
                } while (AbstractC5868ln2.L(strC, (String) it.next(), length, false, 4) < 0);
            }
            return BO2.P;
        }
        return AbstractC6392nk2.n(str, AbstractC6392nk2.k0) == 1 ? BO2.O : BO2.Q;
    }

    public static String c(String str) {
        return AbstractC6079mb1.e(" ", AbstractC6392nk2.m(AbstractC6392nk2.i(str)), " ");
    }

    public static boolean d(String str, String str2) {
        List listD0 = AbstractC5868ln2.d0(AbstractC5868ln2.s0(c(str)).toString(), new char[]{' '}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listD0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        List listD1 = AbstractC5868ln2.d0(AbstractC5868ln2.s0(c(str2)).toString(), new char[]{' '}, 0, 6);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listD1) {
            if (((String) obj2).length() > 0) {
                arrayList2.add(obj2);
            }
        }
        return AbstractC6392nk2.h(str2, arrayList) || AbstractC6392nk2.h(str, arrayList2);
    }
}
