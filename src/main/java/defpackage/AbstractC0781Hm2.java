package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: Hm2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0781Hm2 {
    public static final Set a = B52.i("app", "apps", "aip", "application", "applications", "download", "install", "apk", "ka", "ki", "ke", "wala", "wali", "wale", "from", "se", "the", "on", "in");
    public static final LQ1 b = new LQ1("\\b(from |on |in )?(the )?(google )?play ?store\\b( se| par| pe| me| mein)?", MQ1.IGNORE_CASE);

    public static String a(String str) {
        Set set;
        String string = AbstractC5868ln2.s0(str).toString();
        String string2 = AbstractC5868ln2.s0(b.g(string, " ")).toString();
        if (string2.length() == 0) {
            string2 = string;
        }
        int i = 0;
        List listO = AbstractC0094Ax.o("\\s+", 0, string2);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listO) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        while (true) {
            set = a;
            if (i >= size || !set.contains(b((String) arrayList.get(i)))) {
                break;
            }
            i++;
        }
        while (size > i && set.contains(b((String) arrayList.get(size - 1)))) {
            size--;
        }
        return size - i <= 0 ? string : AbstractC6552oM.Q(arrayList.subList(i, size), " ", null, null, null, 62);
    }

    public static String b(String str) {
        return AbstractC5868ln2.s0(Pattern.compile("[^\\p{L}\\p{N} ]+").matcher(str.toLowerCase(Locale.ROOT)).replaceAll("")).toString();
    }

    public static String c(String str) {
        return AbstractC8011tn2.r(b(a(str)), " ", "", false);
    }
}
