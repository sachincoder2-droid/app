package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: c42, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3264c42 {
    public final long a;
    public long b;
    public long c;
    public final HashMap d;
    public Object e;

    public C3264c42(long j) {
        this.a = j;
        this.b = Long.MIN_VALUE;
        this.d = new HashMap();
    }

    public Z32 a(ArrayList arrayList, int i, int i2, float f, float f2, long j) {
        Object next;
        if (j - this.a >= 20000) {
            return X32.a;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((N90) obj).a >= 0.8f) {
                arrayList2.add(obj);
            }
        }
        boolean zIsEmpty = arrayList2.isEmpty();
        EnumC2997b42 enumC2997b42 = EnumC2997b42.P;
        if (zIsEmpty) {
            if (f >= 40.0f) {
                enumC2997b42 = EnumC2997b42.O;
            }
            return c(enumC2997b42, null);
        }
        Iterator it = arrayList2.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                N90 n90 = (N90) next;
                float f3 = n90.d * n90.e;
                do {
                    Object next2 = it.next();
                    N90 n91 = (N90) next2;
                    float f4 = n91.d * n91.e;
                    if (Float.compare(f3, f4) < 0) {
                        next = next2;
                        f3 = f4;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        N90 n92 = (N90) next;
        Iterator it2 = arrayList2.iterator();
        if (!it2.hasNext()) {
            throw new NoSuchElementException();
        }
        float fMin = ((N90) it2.next()).b;
        while (it2.hasNext()) {
            fMin = Math.min(fMin, ((N90) it2.next()).b);
        }
        Iterator it3 = arrayList2.iterator();
        if (!it3.hasNext()) {
            throw new NoSuchElementException();
        }
        float fMin2 = ((N90) it3.next()).c;
        while (it3.hasNext()) {
            fMin2 = Math.min(fMin2, ((N90) it3.next()).c);
        }
        Iterator it4 = arrayList2.iterator();
        if (!it4.hasNext()) {
            throw new NoSuchElementException();
        }
        N90 n93 = (N90) it4.next();
        float fMax = n93.b + n93.d;
        while (it4.hasNext()) {
            N90 n94 = (N90) it4.next();
            fMax = Math.max(fMax, n94.b + n94.d);
        }
        Iterator it5 = arrayList2.iterator();
        if (!it5.hasNext()) {
            throw new NoSuchElementException();
        }
        N90 n95 = (N90) it5.next();
        float fMax2 = n95.c + n95.e;
        while (it5.hasNext()) {
            N90 n96 = (N90) it5.next();
            fMax2 = Math.max(fMax2, n96.c + n96.e);
        }
        float f5 = i;
        float f6 = ((fMin + fMax) / 2.0f) / f5;
        float f7 = i2;
        float f8 = ((fMin2 + fMax2) / 2.0f) / f7;
        float f9 = fMax - fMin;
        float f10 = f9 / f5;
        float f11 = (fMax2 - fMin2) / f7;
        C2729a42 c2729a42 = new C2729a42(f6, f8, f10, f11);
        float fMin3 = Math.min(i, i2);
        if (f2 >= 55.0f) {
            float f12 = 0.2f * fMin3;
            float f13 = n92.d;
            if (f13 < f12) {
                enumC2997b42 = EnumC2997b42.Q;
            } else if (f13 > fMin3 * 0.9f || f9 > f5 * 0.92f) {
                enumC2997b42 = EnumC2997b42.R;
            } else if (f8 < 0.24f) {
                enumC2997b42 = EnumC2997b42.T;
            } else if (f8 > 0.64f) {
                enumC2997b42 = EnumC2997b42.S;
            } else if (f6 < 0.32f || f6 > 0.68f) {
                enumC2997b42 = EnumC2997b42.U;
            } else {
                int i3 = W90.j;
                if (Math.abs(AbstractC9172y73.c(n92).a) > 0.18f) {
                    enumC2997b42 = EnumC2997b42.V;
                } else {
                    float[] fArr = n92.f;
                    enumC2997b42 = Math.abs((float) Math.toDegrees((double) ((float) Math.atan2((double) (fArr[3] - fArr[1]), (double) (fArr[2] - fArr[0]))))) > 12.0f ? EnumC2997b42.W : null;
                }
            }
        }
        if (enumC2997b42 != null) {
            return c(enumC2997b42, c2729a42);
        }
        C2729a42 c2729a43 = (C2729a42) this.e;
        boolean z = c2729a43 == null || j - this.c > 1000 || Math.abs(f6 - c2729a43.a) > f10 * 0.08f || Math.abs(f8 - c2729a43.b) > f11 * 0.08f || Math.abs(f10 - c2729a43.c) > f10 * 0.12f;
        this.e = c2729a42;
        this.c = j;
        if (z || this.b == Long.MIN_VALUE) {
            this.b = j;
        }
        float fH = AbstractC9316yf3.h((j - this.b) / 700, 0.0f, 1.0f);
        return fH >= 1.0f ? new Y32(c2729a42) : new W32(fH, c2729a42);
    }

    public IR2 b(ArrayList arrayList, long j, boolean z) {
        int i;
        int i2;
        int i3;
        C8791wi<List> c8791wi = (C8791wi) this.e;
        c8791wi.h(arrayList);
        while (true) {
            i = c8791wi.Q;
            if (i <= 3) {
                break;
            }
            c8791wi.o();
        }
        int i4 = 2;
        if (i < 2) {
            return null;
        }
        if (c8791wi.isEmpty()) {
            i2 = 0;
        } else {
            i2 = 0;
            for (List list : c8791wi) {
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (((KR2) it.next()).a == EnumC2866ab0.Q) {
                            i2++;
                            if (i2 >= 0) {
                                break;
                            }
                            AbstractC6820pM.p();
                            throw null;
                        }
                    }
                }
            }
        }
        boolean z2 = i2 >= 2 && j - this.c >= this.a;
        ArrayList arrayList2 = new ArrayList();
        if (z) {
            ArrayList arrayList3 = new ArrayList();
            for (List list2 : c8791wi) {
                ArrayList<KR2> arrayList4 = new ArrayList();
                for (Object obj : list2) {
                    KR2 kr2 = (KR2) obj;
                    if (kr2.a == EnumC2866ab0.O && kr2.b != null && !AbstractC2894ag3.b(kr2.d, "boss")) {
                        arrayList4.add(obj);
                    }
                }
                ArrayList arrayList5 = new ArrayList(AbstractC7088qM.r(arrayList4, 10));
                for (KR2 kr3 : arrayList4) {
                    arrayList5.add(new C5911ly1(kr3.b, kr3.c));
                }
                AbstractC8159uM.u(AbstractC6552oM.C(arrayList5), arrayList3);
            }
            for (C5911ly1 c5911ly1 : AbstractC6552oM.C(arrayList3)) {
                String str = (String) c5911ly1.O;
                String str2 = (String) c5911ly1.P;
                if (arrayList3.isEmpty()) {
                    i3 = 0;
                } else {
                    Iterator it2 = arrayList3.iterator();
                    i3 = 0;
                    while (it2.hasNext()) {
                        if (AbstractC2894ag3.b(((C5911ly1) it2.next()).O, str) && (i3 = i3 + 1) < 0) {
                            AbstractC6820pM.p();
                            throw null;
                        }
                    }
                }
                if (i3 >= i4) {
                    HashMap map = this.d;
                    Long l = (Long) map.get(str);
                    if (l == null) {
                        l = -4611686018427387904L;
                    }
                    if (j - l.longValue() >= this.b) {
                        arrayList2.add(str2);
                        map.put(str, Long.valueOf(j));
                    }
                    i4 = 2;
                }
            }
        }
        if (!z2 && arrayList2.isEmpty()) {
            return null;
        }
        if (z2) {
            this.c = j;
        }
        return new IR2(arrayList2, z2);
    }

    public V32 c(EnumC2997b42 enumC2997b42, C2729a42 c2729a42) {
        HashMap map = this.d;
        Integer num = (Integer) map.get(enumC2997b42);
        if (num == null) {
            num = 0;
        }
        map.put(enumC2997b42, Integer.valueOf(num.intValue() + 1));
        this.b = Long.MIN_VALUE;
        this.e = null;
        return new V32(enumC2997b42, c2729a42);
    }

    public EnumC2997b42 d() {
        Object next;
        Iterator it = this.d.entrySet().iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                int iIntValue = ((Number) ((Map.Entry) next).getValue()).intValue();
                do {
                    Object next2 = it.next();
                    int iIntValue2 = ((Number) ((Map.Entry) next2).getValue()).intValue();
                    if (iIntValue < iIntValue2) {
                        next = next2;
                        iIntValue = iIntValue2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            return (EnumC2997b42) entry.getKey();
        }
        return null;
    }

    public C3264c42() {
        this.a = 60000L;
        this.b = 600000L;
        this.e = new C8791wi();
        this.c = -4611686018427387904L;
        this.d = new HashMap();
    }
}
