package defpackage;

import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class KB2 {
    public static final Set a = B52.i("india", "bharat", "hindustan", "yahan", "yaha", "idhar", "ghar", "bangladesh", "nepal");
    public static final List b = AbstractC6820pM.i("baj ke", "baj kar", "bajkar", "bajke", "baje ke", "बज के", "बजकर", "बज कर");
    public static final List c = AbstractC6820pM.i("minute", "minat", "min", "मिनट");
    public static final List d = AbstractC6820pM.i("utc", "gmt", "london", "america", "new york", "dubai", "pakistan", "saudi", "canada", "australia", "japan", "europe", "usa", "uk ", "wahan", "vahan", "waha ", "us time", "timezone", "time zone");

    public static int a(int i, String str) {
        while (i < str.length() && str.charAt(i) == ' ') {
            i++;
        }
        return i;
    }
}
