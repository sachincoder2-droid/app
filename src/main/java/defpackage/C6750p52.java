package defpackage;

import android.hardware.camera2.params.InputConfiguration;
import android.util.ArrayMap;
import android.util.Range;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: p52, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6750p52 {
    public final List a;
    public final List b;
    public final List c;
    public final List d;
    public final List e;
    public final C6504oA f;
    public final InputConfiguration g;

    public C6750p52(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, ArrayList arrayList5, C6504oA c6504oA, InputConfiguration inputConfiguration) {
        this.a = arrayList;
        this.b = Collections.unmodifiableList(arrayList2);
        this.c = Collections.unmodifiableList(arrayList3);
        this.d = Collections.unmodifiableList(arrayList4);
        this.e = Collections.unmodifiableList(arrayList5);
        this.f = c6504oA;
        this.g = inputConfiguration;
    }

    public static C6750p52 a() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(0);
        ArrayList arrayList3 = new ArrayList(0);
        ArrayList arrayList4 = new ArrayList(0);
        ArrayList arrayList5 = new ArrayList(0);
        HashSet hashSet = new HashSet();
        C2911ak1 c2911ak1G = C2911ak1.g();
        Range range = C8540vm.e;
        ArrayList arrayList6 = new ArrayList();
        C6927pk1 c6927pk1A = C6927pk1.a();
        ArrayList arrayList7 = new ArrayList(hashSet);
        C7239qv1 c7239qv1E = C7239qv1.e(c2911ak1G);
        ArrayList arrayList8 = new ArrayList(arrayList6);
        C2464Xr2 c2464Xr2 = C2464Xr2.b;
        ArrayMap arrayMap = new ArrayMap();
        Map map = c6927pk1A.a;
        for (String str : map.keySet()) {
            arrayMap.put(str, map.get(str));
        }
        return new C6750p52(arrayList, arrayList2, arrayList3, arrayList4, arrayList5, new C6504oA(arrayList7, c7239qv1E, -1, range, arrayList8, false, new C2464Xr2(arrayMap), null), null);
    }

    public final List b() {
        ArrayList arrayList = new ArrayList();
        for (C7468rm c7468rm : this.a) {
            arrayList.add(c7468rm.a);
            Iterator it = c7468rm.b.iterator();
            while (it.hasNext()) {
                arrayList.add((SX) it.next());
            }
        }
        return Collections.unmodifiableList(arrayList);
    }
}
