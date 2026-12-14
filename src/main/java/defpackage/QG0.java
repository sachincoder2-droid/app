package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class QG0 {
    public static final Set a = B52.i("the", "and", "for", "service", "services", "best", "near");
    public static final Set b = B52.i("how", "what", "why", "when", "which", "can", "is", "does", "kya", "kaise", "kyu", "kyun", "kab", "kaun");
    public static final Set c = B52.i("kaise", "tips", "guide", "meaning", "matlab", "process", "steps", "benefits", "fayde", "side", "effects", "diy");
    public static final Set d = B52.i("vs", "versus", "review", "reviews", "comparison", "compare", "alternative", "alternatives", "rating");
    public static final Set e = B52.i("best", "top", "price", "cost", "charges", "charge", "rate", "rates", "fees", "fee", "quote", "quotation", "book", "booking", "buy", "hire", "contact", "number", "dealer", "dealers", "shop", "company", "agency", "package", "packages", "kitna", "daam", "kimat", "keemat", "offer", "discount", "emi", "cheap", "affordable", "sasta");

    public static ArrayList a(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        ArrayList arrayList = new ArrayList(lowerCase.length());
        int i = 0;
        while (true) {
            char c2 = ' ';
            if (i >= lowerCase.length()) {
                break;
            }
            char cCharAt = lowerCase.charAt(i);
            if (Character.isLetterOrDigit(cCharAt)) {
                c2 = cCharAt;
            }
            arrayList.add(Character.valueOf(c2));
            i++;
        }
        List listD0 = AbstractC5868ln2.d0(AbstractC6552oM.Q(arrayList, "", null, null, null, 62), new char[]{' '}, 0, 6);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listD0) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }
}
