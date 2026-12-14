package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: renamed from: gh3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4505gh3 {
    public static final List a(SJ0 sj0, ZJ0 zj0, RF0 rf0) {
        ZB0 zb0;
        if (!((C8266uk1) rf0.P).m() && zj0.O.isEmpty()) {
            return Q50.O;
        }
        ArrayList arrayList = new ArrayList();
        C8266uk1 c8266uk1 = (C8266uk1) rf0.P;
        if (!c8266uk1.m()) {
            zb0 = ZB0.R;
        } else {
            if (c8266uk1.l()) {
                throw new NoSuchElementException("MutableVector is empty.");
            }
            Object[] objArr = c8266uk1.O;
            int i = ((HJ0) objArr[0]).a;
            int i2 = c8266uk1.Q;
            if (i2 > 0) {
                int i3 = 0;
                do {
                    int i4 = ((HJ0) objArr[i3]).a;
                    if (i4 < i) {
                        i = i4;
                    }
                    i3++;
                } while (i3 < i2);
            }
            if (i < 0) {
                throw new IllegalArgumentException("negative minIndex".toString());
            }
            if (c8266uk1.l()) {
                throw new NoSuchElementException("MutableVector is empty.");
            }
            Object[] objArr2 = c8266uk1.O;
            int i5 = ((HJ0) objArr2[0]).b;
            int i6 = c8266uk1.Q;
            if (i6 > 0) {
                int i7 = 0;
                do {
                    int i8 = ((HJ0) objArr2[i7]).b;
                    if (i8 > i5) {
                        i5 = i8;
                    }
                    i7++;
                } while (i7 < i6);
            }
            zb0 = new ZB0(i, Math.min(i5, sj0.a() - 1), 1);
        }
        int size = zj0.O.size();
        for (int i9 = 0; i9 < size; i9++) {
            YJ0 yj0 = (YJ0) zj0.get(i9);
            int iB = AbstractC5575kh3.b(yj0.c.h(), sj0, yj0.a);
            int i10 = zb0.O;
            if ((iB > zb0.P || i10 > iB) && iB >= 0 && iB < sj0.a()) {
                arrayList.add(Integer.valueOf(iB));
            }
        }
        int i11 = zb0.O;
        int i12 = zb0.P;
        if (i11 <= i12) {
            while (true) {
                arrayList.add(Integer.valueOf(i11));
                if (i11 == i12) {
                    break;
                }
                i11++;
            }
        }
        return arrayList;
    }

    public static RX1 b(Bundle bundle, Bundle bundle2) {
        if (bundle == null) {
            if (bundle2 == null) {
                return new RX1();
            }
            HashMap map = new HashMap();
            for (String str : bundle2.keySet()) {
                map.put(str, bundle2.get(str));
            }
            return new RX1(map);
        }
        bundle.setClassLoader(RX1.class.getClassLoader());
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("keys");
        ArrayList parcelableArrayList2 = bundle.getParcelableArrayList("values");
        if (parcelableArrayList == null || parcelableArrayList2 == null || parcelableArrayList.size() != parcelableArrayList2.size()) {
            throw new IllegalStateException("Invalid bundle passed as restored state".toString());
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = parcelableArrayList.size();
        for (int i = 0; i < size; i++) {
            linkedHashMap.put((String) parcelableArrayList.get(i), parcelableArrayList2.get(i));
        }
        return new RX1(linkedHashMap);
    }

    public static C4513gj1 c(C5850lj0 c5850lj0, String str) {
        String str2;
        int iF = c5850lj0.f();
        switch (AbstractC0094Ax.C(iF)) {
            case 0:
            case 6:
                str2 = null;
                break;
            case 1:
                str2 = "checkmate";
                break;
            case 2:
                str2 = "stalemate";
                break;
            case 3:
                str2 = "fifty_moves";
                break;
            case 4:
                str2 = "repetition";
                break;
            case 5:
                str2 = "insufficient_material";
                break;
            default:
                throw new C6288nN();
        }
        if (str2 == null) {
            return null;
        }
        if (iF != 2) {
            str = null;
        }
        return new C4513gj1(str, str2);
    }

    public static int d(FW1 fw1, String str) {
        if (fw1 == null || !AbstractC2894ag3.b(fw1.b, "chess")) {
            return 1;
        }
        String strJ = fw1.j(str);
        if (strJ == null) {
            return 2;
        }
        if (fw1.h != GW1.PLAYING) {
            return 3;
        }
        String str2 = fw1.e;
        return (str2.length() <= 0 || str2.equals(strJ)) ? 0 : 4;
    }

    public static C2780aG e(List list) {
        VI1 vi1C;
        C5850lj0 c5850lj0 = new C5850lj0();
        ArrayList arrayList = new ArrayList(list.size());
        for (C7397rW1 c7397rW1 : AbstractC6552oM.k0(list, new C8751wa(20))) {
            String strD = AbstractC5575kh3.d(c7397rW1.c);
            if (strD != null && (vi1C = c5850lj0.c(strD)) != null) {
                arrayList.add(new C7933tW1(vi1C, c7397rW1.a, c7397rW1.b, c7397rW1.e));
            }
            return new C2780aG(c5850lj0, false, arrayList);
        }
        return new C2780aG(c5850lj0, true, arrayList);
    }

    public static int f(Set set) {
        Iterator it = set.iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            Object next = it.next();
            iHashCode += next != null ? next.hashCode() : 0;
        }
        return iHashCode;
    }

    public static boolean g(Set set, Collection collection) {
        collection.getClass();
        if (collection instanceof InterfaceC2993b33) {
            collection = ((InterfaceC2993b33) collection).a();
        }
        boolean zRemove = false;
        if (!(collection instanceof Set) || collection.size() <= set.size()) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                zRemove |= set.remove(it.next());
            }
            return zRemove;
        }
        Iterator it2 = set.iterator();
        collection.getClass();
        while (it2.hasNext()) {
            if (collection.contains(it2.next())) {
                it2.remove();
                zRemove = true;
            }
        }
        return zRemove;
    }
}
