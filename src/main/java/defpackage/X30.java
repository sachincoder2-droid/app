package defpackage;

import android.hardware.camera2.params.DynamicRangeProfiles;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class X30 {
    public static final HashMap a;
    public static final HashMap b;

    static {
        W30 w30;
        HashMap map = new HashMap();
        a = map;
        HashMap map2 = new HashMap();
        b = map2;
        W30 w31 = W30.d;
        map.put(1L, w31);
        map2.put(w31, Collections.singletonList(1L));
        map.put(2L, W30.e);
        map2.put((W30) map.get(2L), Collections.singletonList(2L));
        W30 w32 = W30.f;
        map.put(4L, w32);
        map2.put(w32, Collections.singletonList(4L));
        W30 w33 = W30.g;
        map.put(8L, w33);
        map2.put(w33, Collections.singletonList(8L));
        List listAsList = Arrays.asList(64L, 128L, 16L, 32L);
        Iterator it = listAsList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            w30 = W30.h;
            if (!zHasNext) {
                break;
            }
            a.put((Long) it.next(), w30);
        }
        b.put(w30, listAsList);
        List listAsList2 = Arrays.asList(1024L, 2048L, 256L, 512L);
        Iterator it2 = listAsList2.iterator();
        while (true) {
            boolean zHasNext2 = it2.hasNext();
            W30 w34 = W30.i;
            if (!zHasNext2) {
                b.put(w34, listAsList2);
                return;
            } else {
                a.put((Long) it2.next(), w34);
            }
        }
    }

    public static Long a(W30 w30, DynamicRangeProfiles dynamicRangeProfiles) {
        List<Long> list = (List) b.get(w30);
        if (list == null) {
            return null;
        }
        Set supportedProfiles = dynamicRangeProfiles.getSupportedProfiles();
        for (Long l : list) {
            if (supportedProfiles.contains(l)) {
                return l;
            }
        }
        return null;
    }

    public static W30 b(long j) {
        return (W30) a.get(Long.valueOf(j));
    }
}
