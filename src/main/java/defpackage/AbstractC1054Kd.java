package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: Kd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1054Kd {
    public static final C0950Jd a = new C0950Jd(6, "", null);

    public static final ArrayList a(List list, int i, int i2) {
        if (i > i2) {
            throw new IllegalArgumentException(("start (" + i + ") should be less than or equal to end (" + i2 + ')').toString());
        }
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            Object obj = list.get(i3);
            C0846Id c0846Id = (C0846Id) obj;
            if (c(i, i2, c0846Id.b, c0846Id.c)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i4 = 0; i4 < size2; i4++) {
            C0846Id c0846Id2 = (C0846Id) arrayList.get(i4);
            arrayList2.add(new C0846Id(c0846Id2.a, Math.max(i, c0846Id2.b) - i, Math.min(i2, c0846Id2.c) - i, c0846Id2.d));
        }
        if (arrayList2.isEmpty()) {
            return null;
        }
        return arrayList2;
    }

    public static final List b(C0950Jd c0950Jd, int i, int i2) {
        List list;
        if (i == i2 || (list = c0950Jd.P) == null) {
            return null;
        }
        if (i == 0 && i2 >= c0950Jd.O.length()) {
            return list;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            Object obj = list.get(i3);
            C0846Id c0846Id = (C0846Id) obj;
            if (c(i, i2, c0846Id.b, c0846Id.c)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i4 = 0; i4 < size2; i4++) {
            C0846Id c0846Id2 = (C0846Id) arrayList.get(i4);
            arrayList2.add(new C0846Id(c0846Id2.a, AbstractC9316yf3.i(c0846Id2.b, i, i2) - i, AbstractC9316yf3.i(c0846Id2.c, i, i2) - i));
        }
        return arrayList2;
    }

    public static final boolean c(int i, int i2, int i3, int i4) {
        if (Math.max(i, i3) < Math.min(i2, i4)) {
            return true;
        }
        if (i <= i3 && i4 <= i2) {
            if (i2 != i4) {
                return true;
            }
            if ((i3 == i4) == (i == i2)) {
                return true;
            }
        }
        if (i3 <= i && i2 <= i4) {
            if (i4 != i2) {
                return true;
            }
            if ((i == i2) == (i3 == i4)) {
                return true;
            }
        }
        return false;
    }
}
