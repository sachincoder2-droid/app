package defpackage;

import android.content.Context;
import android.util.ArrayMap;
import android.util.Range;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Map;

/* JADX INFO: renamed from: ey, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4035ey implements TI2 {
    public final C6723p00 b;

    public C4035ey(Context context) {
        this.b = C6723p00.b(context);
    }

    @Override // defpackage.TI2
    public final LQ a(SI2 si2, int i) {
        C2911ak1 c2911ak1G = C2911ak1.g();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        HashSet hashSet = new HashSet();
        C2911ak1 c2911ak1G2 = C2911ak1.g();
        Range range = C8540vm.e;
        ArrayList arrayList = new ArrayList();
        C6927pk1 c6927pk1A = C6927pk1.a();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        int iOrdinal = si2.ordinal();
        int i2 = iOrdinal != 0 ? (iOrdinal == 3 || iOrdinal == 4) ? 3 : 1 : i == 2 ? 5 : 1;
        C0358Dl c0358Dl = QI2.D;
        ArrayList arrayList6 = new ArrayList(linkedHashSet);
        ArrayList arrayList7 = new ArrayList(arrayList2);
        ArrayList arrayList8 = new ArrayList(arrayList3);
        ArrayList arrayList9 = new ArrayList(arrayList5);
        ArrayList arrayList10 = new ArrayList(arrayList4);
        ArrayList arrayList11 = new ArrayList(hashSet);
        C7239qv1 c7239qv1E = C7239qv1.e(c2911ak1G2);
        ArrayList arrayList12 = new ArrayList(arrayList);
        C2464Xr2 c2464Xr2 = C2464Xr2.b;
        ArrayMap arrayMap = new ArrayMap();
        Map map = c6927pk1A.a;
        for (String str : map.keySet()) {
            arrayMap.put(str, map.get(str));
            arrayList9 = arrayList9;
            arrayList8 = arrayList8;
        }
        c2911ak1G.p(c0358Dl, new C6750p52(arrayList6, arrayList7, arrayList8, arrayList9, arrayList10, new C6504oA(arrayList11, c7239qv1E, i2, range, arrayList12, false, new C2464Xr2(arrayMap), null), null));
        c2911ak1G.p(QI2.F, C3767dy.a);
        HashSet hashSet2 = new HashSet();
        C2911ak1 c2911ak1G3 = C2911ak1.g();
        Range range2 = C8540vm.e;
        ArrayList arrayList13 = new ArrayList();
        C6927pk1 c6927pk1A2 = C6927pk1.a();
        int iOrdinal2 = si2.ordinal();
        int i3 = iOrdinal2 != 0 ? (iOrdinal2 == 3 || iOrdinal2 == 4) ? 3 : 1 : i == 2 ? 5 : 2;
        C0358Dl c0358Dl2 = QI2.E;
        ArrayList arrayList14 = new ArrayList(hashSet2);
        C7239qv1 c7239qv1E2 = C7239qv1.e(c2911ak1G3);
        ArrayList arrayList15 = new ArrayList(arrayList13);
        C2464Xr2 c2464Xr3 = C2464Xr2.b;
        ArrayMap arrayMap2 = new ArrayMap();
        Map map2 = c6927pk1A2.a;
        for (String str2 : map2.keySet()) {
            arrayMap2.put(str2, map2.get(str2));
        }
        c2911ak1G.p(c0358Dl2, new C6504oA(arrayList14, c7239qv1E2, i3, range2, arrayList15, false, new C2464Xr2(arrayMap2), null));
        c2911ak1G.p(QI2.G, si2 == SI2.O ? C0611Fw0.c : C0926Ix.a);
        SI2 si3 = SI2.P;
        C6723p00 c6723p00 = this.b;
        if (si2 == si3) {
            c2911ak1G.p(InterfaceC0199Bx0.s, c6723p00.e());
        }
        c2911ak1G.p(InterfaceC0199Bx0.n, Integer.valueOf(c6723p00.c(true).getRotation()));
        if (si2 == SI2.R || si2 == SI2.S) {
            c2911ak1G.p(QI2.K, Boolean.TRUE);
        }
        return C7239qv1.e(c2911ak1G);
    }
}
