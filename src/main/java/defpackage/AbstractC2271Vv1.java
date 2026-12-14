package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: Vv1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2271Vv1 {
    public static final List a = AbstractC6820pM.i("sahi hai", "sahi kiya", "bilkul sahi", "ekdum sahi", "perfect hai", "badhiya", "bahut badhiya", "shabash", "wah", "mast", "zabardast", "thank you", "thanks", "shukriya", "dhanyavaad", "ho gaya", "hogaya", "mil gaya", "milgaya", "kaam ho gaya", "kaam hogaya", "yes", "yep", "yeah", "haan", "haa", "hanji", "haanji", "ji haan", "theek hai", "thik hai", "ok", "okay", "achha", "acha", "great", "good", "sahi", "correct", "nice", "हाँ", "हां", "सही", "ठीक है", "बढ़िया", "धन्यवाद", "शुक्रिया");
    public static final List b = AbstractC6820pM.i("nahi chahiye", "nahi karna", "mat karo", "rehne do", "rahne do", "chhodo", "chodo", "band karo", "ruko", "ruk jao", "stop", "kaun bola", "maine nahi bola", "kisne bola", "no", "nope", "dont", "don't", "cancel", "forget it", "never mind", "nahi", "nah", "na", "नहीं", "मत करो", "रहने दो", "बंद करो", "रुको");
    public static final List c = AbstractC6820pM.i("galat", "galat hai", "wrong", "not that", "wo nahi", "ye nahi", "dobara", "phir se", "fir se", "again", "retry", "maine kaha tha", "maine bola tha", "i said", "matlab", "actually", "arre nahi", "गलत", "दोबारा", "फिर से", "वो नहीं");
    public static final List d = AbstractC6820pM.i("undo", "wapas", "wapas karo", "vapas", "revert", "hata do", "hatado", "delete karo", "cancel karo", "ulta karo", "वापस", "हटा दो", "रद्द");
    public static final Set e = B52.i("nahi", "nahin", "na", "mat", "no", "not", "dont", "don't", "never", "नहीं", "मत", "ना");
    public static final List f = AbstractC6820pM.i(" ab ", " aur ", " phir ", " fir ", " next ", " now ", " then ", " अब ", " और ", " फिर ");

    public static boolean a(String str, ArrayList arrayList, List list) {
        boolean zX;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (!AbstractC5868ln2.y(str2, ' ') && str2.length() < 5) {
                int i = 0;
                while (true) {
                    if (i >= str2.length()) {
                        zX = arrayList.contains(str2);
                        break;
                    }
                    if (str2.charAt(i) > 127) {
                        zX = AbstractC5868ln2.x(str, str2, false);
                        break;
                        break;
                    }
                    i++;
                }
            } else {
                zX = AbstractC5868ln2.x(str, str2, false);
                break;
            }
            if (zX) {
                return true;
            }
        }
        return false;
    }
}
