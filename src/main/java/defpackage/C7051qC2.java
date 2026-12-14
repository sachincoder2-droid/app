package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;

/* JADX INFO: renamed from: qC2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7051qC2 {
    public static final C7051qC2 a = new C7051qC2();
    public static final ArrayList b = new ArrayList();
    public static final ArrayList c = new ArrayList();
    public static final ArrayList d = new ArrayList();
    public static final Set e = B52.i("find_tool", "run_tool");

    public static void a(List list) {
        C7051qC2 c7051qC2 = a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (c7051qC2) {
            try {
                Iterator it = new C6333nY0(list).iterator();
                while (((ListIterator) ((XU1) it).P).hasPrevious()) {
                    String str = (String) ((ListIterator) ((XU1) it).P).previous();
                    ArrayList arrayList = c;
                    AbstractC8159uM.w(arrayList, new C7419rb2(str, 17), true);
                    arrayList.add(0, new C5911ly1(str, Long.valueOf(jCurrentTimeMillis)));
                }
                while (true) {
                    ArrayList arrayList2 = c;
                    if (arrayList2.size() > 6) {
                        arrayList2.remove(arrayList2.size() - 1);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static List b(List list, List list2, Set set, int i) {
        ArrayList arrayListC0 = AbstractC6552oM.c0(list2, list);
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListC0) {
            String str = (String) obj;
            if ((!AbstractC8011tn2.o(str)) && !set.contains(str) && !e.contains(str)) {
                arrayList.add(obj);
            }
        }
        return AbstractC6552oM.l0(AbstractC6552oM.C(arrayList), i);
    }
}
