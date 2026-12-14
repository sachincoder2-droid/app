package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: dO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3616dO0 extends AbstractC4151fO0 {
    public static final Class c = Collections.unmodifiableList(Collections.emptyList()).getClass();

    public static List d(Object obj, long j, int i) {
        List list;
        List list2 = (List) YH2.c.i(obj, j);
        if (list2.isEmpty()) {
            List gk0 = list2 instanceof HK0 ? new GK0(i) : new ArrayList(i);
            YH2.s(obj, j, gk0);
            return gk0;
        }
        if (c.isAssignableFrom(list2.getClass())) {
            ArrayList arrayList = new ArrayList(list2.size() + i);
            arrayList.addAll(list2);
            YH2.s(obj, j, arrayList);
            list = arrayList;
        } else {
            if (!(list2 instanceof NH2)) {
                return list2;
            }
            GK0 gk1 = new GK0(list2.size() + i);
            gk1.addAll((NH2) list2);
            YH2.s(obj, j, gk1);
            list = gk1;
        }
        return list;
    }

    @Override // defpackage.AbstractC4151fO0
    public final void a(Object obj, long j) {
        Object objUnmodifiableList;
        List list = (List) YH2.c.i(obj, j);
        if (list instanceof HK0) {
            objUnmodifiableList = ((HK0) list).getUnmodifiableView();
        } else {
            if (c.isAssignableFrom(list.getClass())) {
                return;
            } else {
                objUnmodifiableList = Collections.unmodifiableList(list);
            }
        }
        YH2.s(obj, j, objUnmodifiableList);
    }

    @Override // defpackage.AbstractC4151fO0
    public final void b(Object obj, Object obj2, long j) {
        List list = (List) YH2.c.i(obj2, j);
        List listD = d(obj, j, list.size());
        int size = listD.size();
        int size2 = list.size();
        if (size > 0 && size2 > 0) {
            listD.addAll(list);
        }
        if (size > 0) {
            list = listD;
        }
        YH2.s(obj, j, list);
    }

    @Override // defpackage.AbstractC4151fO0
    public final List c(Object obj, long j) {
        return d(obj, j, 10);
    }
}
