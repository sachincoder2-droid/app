package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: renamed from: uP1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8173uP1 {
    public static final Set a = B52.i("latest", "newest", "last", "recent", "new", "naya", "nayi", "nai", "nya", "sabse", "abhi", "abhi-abhi", "aakhri", "akhri", "pichhli", "pichli");
    public static final Set b = B52.i("video", "videos", "reel", "clip", "wali", "wala", "waali", "waala", "the", "my", "meri", "mera", "most", "one", "jo", "bani", "banayi", "hai", "ko", "ki", "ka");
    public static final Set c = Collections.singleton("clip");

    /* JADX WARN: Code duplicated, block: B:35:0x0088  */
    /* JADX WARN: Code duplicated, block: B:38:0x0092  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:? A[LOOP:3: B:36:0x008c->B:59:?, LOOP_END, SYNTHETIC] */
    public static boolean a(String str) {
        Iterator it;
        List listD0 = AbstractC5868ln2.d0(str.toLowerCase(Locale.ROOT), new char[]{' ', '\t', ',', '.'}, 0, 6);
        ArrayList<String> arrayList = new ArrayList();
        for (Object obj : listD0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return true;
        }
        boolean zIsEmpty = arrayList.isEmpty();
        Set set = a;
        if (!zIsEmpty) {
            for (String str2 : arrayList) {
                if (!set.contains(str2) && !b.contains(str2)) {
                    return false;
                }
            }
        }
        if (!arrayList.isEmpty()) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (set.contains((String) it2.next())) {
                }
            }
            if (!arrayList.isEmpty()) {
                it = arrayList.iterator();
                while (it.hasNext()) {
                    if (c.contains((String) it.next())) {
                        return false;
                    }
                }
            }
        } else if (!arrayList.isEmpty()) {
            it = arrayList.iterator();
            while (it.hasNext()) {
                if (c.contains((String) it.next())) {
                    return false;
                }
            }
        }
        return true;
    }
}
