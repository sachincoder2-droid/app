package defpackage;

import android.util.Range;
import android.util.Rational;
import android.util.Size;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: dN1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3613dN1 {
    public static final HashMap b;
    public static final HashMap c;
    public final HashMap a = new HashMap();

    static {
        HashMap map = new HashMap();
        b = map;
        map.put(C6129mm.f, Range.create(2160, 4319));
        map.put(C6129mm.e, Range.create(1080, 1439));
        map.put(C6129mm.d, Range.create(720, 1079));
        map.put(C6129mm.c, Range.create(241, 719));
        HashMap map2 = new HashMap();
        c = map2;
        map2.put(0, AbstractC1178Li.a);
        map2.put(1, AbstractC1178Li.c);
    }

    public C3613dN1(List list, HashMap map) {
        HashMap map2;
        Integer num;
        C6129mm c6129mm;
        HashMap map3 = b;
        Iterator it = map3.keySet().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            map2 = c;
            if (!zHasNext) {
                break;
            }
            C6129mm c6129mm2 = (C6129mm) it.next();
            this.a.put(new C5861lm(c6129mm2, -1), new ArrayList());
            Iterator it2 = map2.keySet().iterator();
            while (it2.hasNext()) {
                this.a.put(new C5861lm(c6129mm2, ((Integer) it2.next()).intValue()), new ArrayList());
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            List list2 = (List) this.a.get(new C5861lm((C6129mm) entry.getKey(), -1));
            Objects.requireNonNull(list2);
            list2.add((Size) entry.getValue());
        }
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            Size size = (Size) it3.next();
            Iterator it4 = map3.entrySet().iterator();
            while (true) {
                num = null;
                if (!it4.hasNext()) {
                    c6129mm = null;
                    break;
                }
                Map.Entry entry2 = (Map.Entry) it4.next();
                if (((Range) entry2.getValue()).contains(Integer.valueOf(size.getHeight()))) {
                    c6129mm = (C6129mm) entry2.getKey();
                    break;
                }
            }
            if (c6129mm != null) {
                for (Map.Entry entry3 : map2.entrySet()) {
                    if (AbstractC1178Li.a(size, (Rational) entry3.getValue(), AbstractC2504Yb2.b)) {
                        num = (Integer) entry3.getKey();
                        break;
                    }
                }
                if (num != null) {
                    List list3 = (List) this.a.get(new C5861lm(c6129mm, num.intValue()));
                    Objects.requireNonNull(list3);
                    list3.add(size);
                }
            }
        }
        for (Map.Entry entry4 : this.a.entrySet()) {
            Size size2 = (Size) map.get(((C5861lm) entry4.getKey()).a);
            if (size2 != null) {
                Size size3 = AbstractC2504Yb2.a;
                Collections.sort((List) entry4.getValue(), new C5849lj(size2.getHeight() * size2.getWidth(), 1));
            }
        }
    }
}
