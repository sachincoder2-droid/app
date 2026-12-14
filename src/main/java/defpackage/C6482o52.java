package defpackage;

import android.hardware.camera2.params.InputConfiguration;
import android.util.Range;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: o52, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6482o52 extends AbstractC5678l52 {
    public static final List k = Arrays.asList(1, 5, 3);
    public final C5597kn h = new C5597kn(6);
    public boolean i = true;
    public boolean j = false;

    public final void a(C6750p52 c6750p52) {
        Map map;
        Object objH;
        C6504oA c6504oA = c6750p52.f;
        int i = c6504oA.c;
        C6236nA c6236nA = this.b;
        if (i != -1) {
            this.j = true;
            int i2 = c6236nA.c;
            Integer numValueOf = Integer.valueOf(i);
            List list = k;
            if (list.indexOf(numValueOf) < list.indexOf(Integer.valueOf(i2))) {
                i = i2;
            }
            c6236nA.c = i;
        }
        C0358Dl c0358Dl = C6504oA.k;
        Range range = C8540vm.e;
        LQ lq = c6504oA.b;
        Range range2 = (Range) lq.d(c0358Dl, range);
        Objects.requireNonNull(range2);
        if (!range2.equals(range)) {
            C2911ak1 c2911ak1 = c6236nA.b;
            c2911ak1.getClass();
            try {
                objH = c2911ak1.h(c0358Dl);
            } catch (IllegalArgumentException unused) {
                objH = range;
            }
            if (((Range) objH).equals(range)) {
                c6236nA.b.p(C6504oA.k, range2);
            } else {
                C2911ak1 c2911ak2 = c6236nA.b;
                C0358Dl c0358Dl2 = C6504oA.k;
                Object objH2 = C8540vm.e;
                c2911ak2.getClass();
                try {
                    objH2 = c2911ak2.h(c0358Dl2);
                } catch (IllegalArgumentException unused2) {
                }
                if (!((Range) objH2).equals(range2)) {
                    this.i = false;
                }
            }
        }
        C6504oA c6504oA2 = c6750p52.f;
        C2464Xr2 c2464Xr2 = c6504oA2.g;
        Map map2 = c6236nA.g.a;
        if (map2 != null && (map = c2464Xr2.a) != null) {
            map2.putAll(map);
        }
        this.c.addAll(c6750p52.b);
        this.d.addAll(c6750p52.c);
        c6236nA.a(c6504oA2.e);
        this.f.addAll(c6750p52.d);
        this.e.addAll(c6750p52.e);
        InputConfiguration inputConfiguration = c6750p52.g;
        if (inputConfiguration != null) {
            this.g = inputConfiguration;
        }
        LinkedHashSet<C7468rm> linkedHashSet = this.a;
        linkedHashSet.addAll(c6750p52.a);
        HashSet hashSet = c6236nA.a;
        hashSet.addAll(Collections.unmodifiableList(c6504oA.a));
        ArrayList arrayList = new ArrayList();
        for (C7468rm c7468rm : linkedHashSet) {
            arrayList.add(c7468rm.a);
            Iterator it = c7468rm.b.iterator();
            while (it.hasNext()) {
                arrayList.add((SX) it.next());
            }
        }
        if (!arrayList.containsAll(hashSet)) {
            this.i = false;
        }
        c6236nA.c(lq);
    }

    public final C6750p52 b() {
        if (!this.i) {
            throw new IllegalArgumentException("Unsupported session configuration combination");
        }
        ArrayList arrayList = new ArrayList(this.a);
        C5597kn c5597kn = this.h;
        if (c5597kn.a) {
            Collections.sort(arrayList, new C3878eN(c5597kn, 2));
        }
        return new C6750p52(arrayList, new ArrayList(this.c), new ArrayList(this.d), new ArrayList(this.f), new ArrayList(this.e), this.b.d(), this.g);
    }
}
