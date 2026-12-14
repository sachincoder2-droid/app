package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: renamed from: eW, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3914eW {
    public static final List a = AbstractC6820pM.i("said the way you would tell a younger brother", "from the morning after a bad day", "about doing the work when nobody is watching", "with a little dry humour", "about one small step today rather than the big dream", "as a question the reader asks himself", "about patience when the result is late", "about self-respect and not explaining yourself to everyone", "through one everyday picture such as chai, a train, rain or a road", "about starting again without shame", "as a quiet promise made to yourself");
    public static final Set b = B52.i('\"', '\'', 8220, 8221, 8216, 8217, '`', '*');
    public static final Set c = B52.i("hai", "hain", "ho", "hota", "hoti", "hote", "tha", "thi", "the", "hi", "bhi", "to", "toh", "na", "nahi", "nahin", "mat", "ka", "ki", "ke", "ko", "se", "me", "mein", "par", "pe", "aur", "ya", "jo", "wo", "woh", "ye", "yeh", "kya", "ek", "tu", "tum", "aap", "main", "mai", "hum", "apna", "apni", "apne", "kar", "karo", "a", "an", "is", "are", "of", "in", "on", "and", "or", "it", "you", "your", "be", "not", "that", "this");

    public static double a(String str, String str2) {
        Set set;
        ArrayList arrayListB = b(str);
        ArrayList arrayListB2 = b(str2);
        if (!arrayListB.isEmpty() && !arrayListB2.isEmpty()) {
            if (arrayListB.equals(arrayListB2)) {
                return 1.0d;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = arrayListB.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                set = c;
                if (!zHasNext) {
                    break;
                }
                Object next = it.next();
                if (!set.contains((String) next)) {
                    arrayList.add(next);
                }
            }
            Set setT0 = AbstractC6552oM.t0(arrayList);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayListB2) {
                if (!set.contains((String) obj)) {
                    arrayList2.add(obj);
                }
            }
            Set setT1 = AbstractC6552oM.t0(arrayList2);
            if (!setT0.isEmpty() && !setT1.isEmpty()) {
                double size = AbstractC6552oM.N(setT0, setT1).size();
                return size / (((double) (setT1.size() + setT0.size())) - size);
            }
        }
        return 0.0d;
    }

    public static ArrayList b(String str) {
        List listO = AbstractC0094Ax.o("[^\\p{L}\\p{Nd}]+", 0, str.toLowerCase(Locale.ROOT));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listO) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
