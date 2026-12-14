package defpackage;

import android.os.Build;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: in2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5065in2 {
    public static final C0358Dl a = new C0358Dl(null, "camera2.streamSpec.streamUseCase", Long.TYPE);
    public static final HashMap b;
    public static final HashMap c;

    static {
        HashMap map = new HashMap();
        b = map;
        HashMap map2 = new HashMap();
        c = map2;
        if (Build.VERSION.SDK_INT >= 33) {
            HashSet hashSet = new HashSet();
            SI2 si2 = SI2.P;
            hashSet.add(si2);
            map.put(4L, hashSet);
            HashSet hashSet2 = new HashSet();
            hashSet2.add(si2);
            hashSet2.add(SI2.Q);
            map.put(1L, hashSet2);
            HashSet hashSet3 = new HashSet();
            SI2 si3 = SI2.O;
            hashSet3.add(si3);
            map.put(2L, hashSet3);
            HashSet hashSet4 = new HashSet();
            SI2 si4 = SI2.R;
            hashSet4.add(si4);
            map.put(3L, hashSet4);
            HashSet hashSet5 = new HashSet();
            hashSet5.add(si2);
            hashSet5.add(si3);
            hashSet5.add(si4);
            map2.put(4L, hashSet5);
            HashSet hashSet6 = new HashSet();
            hashSet6.add(si2);
            hashSet6.add(si4);
            map2.put(3L, hashSet6);
        }
    }

    public static C3500cy a(LQ lq, long j) {
        C0358Dl c0358Dl = a;
        if (lq.a(c0358Dl) && ((Long) lq.h(c0358Dl)).longValue() == j) {
            return null;
        }
        C2911ak1 c2911ak1I = C2911ak1.i(lq);
        c2911ak1I.p(c0358Dl, Long.valueOf(j));
        return new C3500cy(c2911ak1I, 14);
    }

    public static boolean b(SI2 si2, long j, List list) {
        if (Build.VERSION.SDK_INT < 33) {
            return false;
        }
        if (si2 != SI2.S) {
            HashMap map = b;
            return map.containsKey(Long.valueOf(j)) && ((Set) map.get(Long.valueOf(j))).contains(si2);
        }
        HashMap map2 = c;
        if (!map2.containsKey(Long.valueOf(j))) {
            return false;
        }
        Set set = (Set) map2.get(Long.valueOf(j));
        if (list.size() != set.size()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!set.contains((SI2) it.next())) {
                return false;
            }
        }
        return true;
    }

    public static boolean c(LQ lq, SI2 si2) {
        if (((Boolean) lq.d(QI2.K, Boolean.FALSE)).booleanValue()) {
            return false;
        }
        C0358Dl c0358Dl = C0091Aw0.P;
        if (!lq.a(c0358Dl)) {
            return false;
        }
        int iIntValue = ((Integer) lq.h(c0358Dl)).intValue();
        int iOrdinal = si2.ordinal();
        if (iOrdinal != 0) {
            return iOrdinal != 3 ? false : false;
        }
        return iIntValue == 2;
    }
}
