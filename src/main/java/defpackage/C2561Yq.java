package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;

/* JADX INFO: renamed from: Yq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2561Yq {
    public int l;
    public int m;
    public long o;
    public final double a = 1.2d;
    public final double b = 0.75d;
    public final HashMap c = new HashMap();
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public final C2457Xq f = new C2457Xq();
    public long[] g = new long[64];
    public int[] h = new int[64];
    public int[][] i = new int[64][];
    public int[][] j = new int[64][];
    public boolean[] k = new boolean[64];
    public final HashMap n = new HashMap();

    public final void a() {
        ZB0 zb0O = AbstractC9316yf3.o(0, this.l);
        ArrayList arrayList = new ArrayList();
        Iterator it = zb0O.iterator();
        while (((YB0) it).Q) {
            Object next = ((TB0) it).next();
            if (this.k[((Number) next).intValue()]) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(Long.valueOf(this.g[((Number) it2.next()).intValue()]));
        }
        ArrayList arrayList3 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            int iIntValue = ((Number) it3.next()).intValue();
            arrayList3.add(new C5911ly1(this.i[iIntValue], this.j[iIntValue]));
        }
        HashMap map = this.c;
        String[] strArr = new String[map.size()];
        for (Map.Entry entry : map.entrySet()) {
            strArr[((Number) entry.getValue()).intValue()] = (String) entry.getKey();
        }
        map.clear();
        this.d.clear();
        this.e.clear();
        this.f.b = 0;
        this.l = 0;
        this.m = 0;
        this.n.clear();
        this.o = 0L;
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            C5911ly1 c5911ly1 = (C5911ly1) arrayList3.get(i);
            int[] iArr = (int[]) c5911ly1.O;
            int[] iArr2 = (int[]) c5911ly1.P;
            ArrayList arrayList4 = new ArrayList();
            int length = iArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                int i3 = iArr2[i2];
                for (int i4 = 0; i4 < i3; i4++) {
                    arrayList4.add(strArr[iArr[i2]]);
                }
            }
            b(((Number) arrayList2.get(i)).longValue(), arrayList4);
        }
    }

    public final void b(long j, ArrayList arrayList) {
        ArrayList arrayList2;
        ArrayList arrayList3;
        C2457Xq c2457Xq;
        int i;
        c(j);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            arrayList2 = this.e;
            arrayList3 = this.d;
            c2457Xq = this.f;
            i = 0;
            if (!zHasNext) {
                break;
            }
            String str = (String) it.next();
            HashMap map = this.c;
            Object objValueOf = map.get(str);
            if (objValueOf == null) {
                arrayList3.add(new C2457Xq());
                arrayList2.add(new C2457Xq());
                c2457Xq.a(0);
                objValueOf = Integer.valueOf(map.size());
                map.put(str, objValueOf);
            }
            int iIntValue = ((Number) objValueOf).intValue();
            Integer numValueOf = Integer.valueOf(iIntValue);
            Integer num = (Integer) linkedHashMap.get(Integer.valueOf(iIntValue));
            if (num == null) {
                num = 0;
            }
            linkedHashMap.put(numValueOf, Integer.valueOf(num.intValue() + 1));
        }
        int i2 = this.l;
        long[] jArr = this.g;
        if (i2 == jArr.length) {
            int length = jArr.length * 2;
            this.g = Arrays.copyOf(jArr, length);
            this.h = Arrays.copyOf(this.h, length);
            this.i = (int[][]) Arrays.copyOf(this.i, length);
            this.j = (int[][]) Arrays.copyOf(this.j, length);
            this.k = Arrays.copyOf(this.k, length);
        }
        int i3 = this.l;
        this.l = i3 + 1;
        this.g[i3] = j;
        this.h[i3] = arrayList.size();
        int[] iArr = new int[linkedHashMap.size()];
        int[] iArr2 = new int[linkedHashMap.size()];
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            int iIntValue2 = ((Number) entry.getKey()).intValue();
            int iIntValue3 = ((Number) entry.getValue()).intValue();
            iArr[i] = iIntValue2;
            iArr2[i] = iIntValue3;
            i++;
            ((C2457Xq) arrayList3.get(iIntValue2)).a(i3);
            ((C2457Xq) arrayList2.get(iIntValue2)).a(iIntValue3);
            int[] iArr3 = c2457Xq.a;
            iArr3[iIntValue2] = iArr3[iIntValue2] + 1;
        }
        this.i[i3] = iArr;
        this.j[i3] = iArr2;
        this.k[i3] = true;
        this.n.put(Long.valueOf(j), Integer.valueOf(i3));
        this.o += (long) arrayList.size();
    }

    public final void c(long j) {
        Integer num = (Integer) this.n.remove(Long.valueOf(j));
        if (num == null) {
            return;
        }
        int iIntValue = num.intValue();
        this.k[iIntValue] = false;
        for (int i : this.i[iIntValue]) {
            int[] iArr = this.f.a;
            iArr[i] = iArr[i] - 1;
        }
        this.o -= (long) this.h[iIntValue];
        this.i[iIntValue] = null;
        this.j[iIntValue] = null;
        int i2 = this.m + 1;
        this.m = i2;
        if (i2 < 64 || i2 * 4 < this.l) {
            return;
        }
        a();
    }

    public final Map d(ArrayList arrayList) {
        int iIntValue;
        int i;
        HashMap map;
        int size = this.n.size();
        if (size == 0) {
            return R50.O;
        }
        int i2 = 1;
        double dMax = this.o / ((double) Math.max(1, size));
        HashMap map2 = new HashMap();
        Iterator it = new LinkedHashSet(arrayList).iterator();
        while (it.hasNext()) {
            Integer num = (Integer) this.c.get((String) it.next());
            if (num != null && (i = this.f.a[(iIntValue = num.intValue())]) > 0) {
                double dLog = Math.log(((((double) (size - i)) + 0.5d) / (((double) i) + 0.5d)) + 1.0d);
                C2457Xq c2457Xq = (C2457Xq) this.d.get(iIntValue);
                C2457Xq c2457Xq2 = (C2457Xq) this.e.get(iIntValue);
                int i3 = c2457Xq.b;
                int i4 = 0;
                while (i4 < i3) {
                    int i5 = c2457Xq.a[i4];
                    if (this.k[i5]) {
                        double d = c2457Xq2.a[i4];
                        double d2 = i2;
                        double d3 = this.b;
                        double d4 = ((d3 * ((double) this.h[i5])) / dMax) + (d2 - d3);
                        double d5 = this.a;
                        double d6 = (d4 * d5) + d;
                        Integer numValueOf = Integer.valueOf(i5);
                        map = map2;
                        Double dValueOf = (Double) map.get(Integer.valueOf(i5));
                        if (dValueOf == null) {
                            dValueOf = Double.valueOf(0.0d);
                        }
                        map.put(numValueOf, Double.valueOf((((d5 + d2) * (d * dLog)) / d6) + dValueOf.doubleValue()));
                    } else {
                        map = map2;
                    }
                    i4++;
                    it = it;
                    map2 = map;
                    c2457Xq2 = c2457Xq2;
                    dMax = dMax;
                    size = size;
                    c2457Xq = c2457Xq;
                    i3 = i3;
                    i2 = 1;
                }
            }
        }
        HashMap map3 = map2;
        HashMap map4 = new HashMap(map3.size() * 2);
        for (Map.Entry entry : map3.entrySet()) {
            map4.put(Long.valueOf(this.g[((Number) entry.getKey()).intValue()]), Double.valueOf(((Number) entry.getValue()).doubleValue()));
        }
        return map4;
    }
}
