package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: k2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5392k2 {
    public static volatile boolean a;
    public static volatile long b;
    public static final List c = AbstractC6820pM.i("reel", "shoot", "camera", "video", "record", "scene", "shooting");
    public static final List d = AbstractC6820pM.i("pack up", "packup", "acting khatam", "acting band", "shoot khatam", "shooting khatam", "shoot ho gaya", "shooting ho gayi", "acting ho gayi", "normal ho jao", "acting mode band");
    public static final List e = AbstractC6820pM.i("meri acting", "mera acting", "acting kaisi", "acting kaisa", "kaisi lagi meri", "kaisa laga meri", "kaisa laga mera", "kaisa tha mera", "kaisi thi meri", "ye take kaisa");

    public static boolean a() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (a && jCurrentTimeMillis - b > 900000) {
            a = false;
        }
        return a;
    }

    public static boolean b(String str) {
        String string = AbstractC5868ln2.s0(str.toLowerCase(Locale.ROOT)).toString();
        List list = d;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (AbstractC5868ln2.x(string, (String) it.next(), false)) {
                    return true;
                }
            }
        }
        List listD0 = AbstractC5868ln2.d0(string, new char[]{' ', ',', '.', '!', '?'}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listD0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        if (arrayList.size() <= 4 && !arrayList.isEmpty()) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (AbstractC2894ag3.b((String) it2.next(), "cut")) {
                    return true;
                }
            }
        }
        return false;
    }
}
