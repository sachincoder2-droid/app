package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: sq0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7753sq0 {
    public static volatile InterfaceC0139Bi0 a;
    public static final C6682oq0 b = new C6682oq0(0.0f, 0, 0.0f, 16383);
    public static final LQ1 c = new LQ1("^(?:h+[aeiou]+h*n?|[aeiou]h+|ह[ाेीोुैौ]?[ँं]?ह?)+$");
    public static final LQ1 d = new LQ1("h+[aeiou]+|ह");
    public static final AW2 e = new AW2(9);

    /* JADX WARN: Code duplicated, block: B:260:0x014e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:261:0x0160 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:264:0x0120 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:268:? A[LOOP:8: B:74:0x0152->B:268:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x0158  */
    public static C6950pq0 a(List list, boolean z, boolean z2, C6682oq0 c6682oq0) {
        float f;
        float f2;
        float f3;
        EnumC7218qq0 enumC7218qq0;
        float f4;
        int i;
        Iterator it;
        float f5;
        int i2;
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (true) {
            boolean zHasNext = it2.hasNext();
            f = c6682oq0.h;
            if (!zHasNext) {
                break;
            }
            Object next = it2.next();
            if (((C7485rq0) next).e >= f) {
                arrayList.add(next);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            if (((C7485rq0) obj).e >= f) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it3 = arrayList2.iterator();
        while (true) {
            boolean zHasNext2 = it3.hasNext();
            f2 = c6682oq0.a;
            if (!zHasNext2) {
                break;
            }
            Object next2 = it3.next();
            if (((C7485rq0) next2).b >= f2) {
                arrayList3.add(next2);
            }
        }
        float f6 = c6682oq0.i;
        if (!Float.isNaN(f6)) {
            List listK0 = AbstractC6552oM.k0(list, new BT(27));
            ArrayList arrayList4 = new ArrayList();
            int i3 = 0;
            while (i3 < listK0.size()) {
                C7485rq0 c7485rq0 = (C7485rq0) listK0.get(i3);
                if (c7485rq0.e < f || c7485rq0.f < f6) {
                    f5 = f;
                    i3++;
                } else {
                    int i4 = i3;
                    while (true) {
                        i2 = i4 + 1;
                        if (i2 < listK0.size()) {
                            C7485rq0 c7485rq1 = (C7485rq0) listK0.get(i2);
                            if (c7485rq1.e >= f && c7485rq1.f >= f6) {
                                f5 = f;
                                if (((C7485rq0) listK0.get(i2)).a - ((C7485rq0) listK0.get(i4)).a >= 600) {
                                    break;
                                }
                                i4 = i2;
                                f = f5;
                            }
                        }
                        f5 = f;
                        break;
                    }
                    List listSubList = listK0.subList(i3, i2);
                    if (listSubList.size() >= c6682oq0.j) {
                        arrayList4.addAll(listSubList);
                        break;
                    }
                    if (!listSubList.isEmpty()) {
                        Iterator it4 = listSubList.iterator();
                        while (it4.hasNext()) {
                            if (((C7485rq0) it4.next()).f >= c6682oq0.k) {
                                arrayList4.addAll(listSubList);
                                break;
                            }
                        }
                    }
                    i3 = i2;
                }
                f = f5;
            }
            ArrayList arrayList5 = new ArrayList();
            for (Object obj2 : arrayList2) {
                C7485rq0 c7485rq2 = (C7485rq0) obj2;
                if (!arrayList3.isEmpty()) {
                    Iterator it5 = arrayList3.iterator();
                    while (true) {
                        if (it5.hasNext()) {
                            if (((C7485rq0) it5.next()) == c7485rq2) {
                            }
                        } else if (arrayList4.isEmpty()) {
                            it = arrayList4.iterator();
                            while (it.hasNext()) {
                                if (((C7485rq0) it.next()) == c7485rq2) {
                                }
                            }
                        }
                        arrayList5.add(obj2);
                        break;
                        break;
                    }
                }
                if (arrayList4.isEmpty()) {
                    it = arrayList4.iterator();
                    while (it.hasNext()) {
                        if (((C7485rq0) it.next()) == c7485rq2) {
                            arrayList5.add(obj2);
                            break;
                        }
                    }
                }
            }
            arrayList3 = arrayList5;
        }
        Iterator it6 = arrayList.iterator();
        if (!it6.hasNext()) {
            throw new NoSuchElementException();
        }
        float fMax = ((C7485rq0) it6.next()).b;
        while (it6.hasNext()) {
            fMax = Math.max(fMax, ((C7485rq0) it6.next()).b);
        }
        boolean z3 = !arrayList3.isEmpty();
        EnumC7218qq0 enumC7218qq1 = EnumC7218qq0.P;
        EnumC7218qq0 enumC7218qq2 = EnumC7218qq0.R;
        if (!z3) {
            ArrayList arrayList6 = new ArrayList();
            for (Object obj3 : arrayList) {
                if (((C7485rq0) obj3).c >= c6682oq0.f) {
                    arrayList6.add(obj3);
                }
            }
            Iterator it7 = arrayList.iterator();
            if (!it7.hasNext()) {
                throw new NoSuchElementException();
            }
            float fMax2 = ((C7485rq0) it7.next()).c;
            while (it7.hasNext()) {
                fMax2 = Math.max(fMax2, ((C7485rq0) it7.next()).c);
            }
            if (fMax2 < c6682oq0.e || arrayList6.size() < c6682oq0.g || z2) {
                return null;
            }
            return new C6950pq0(2, z ? enumC7218qq1 : enumC7218qq2, fMax2, arrayList6.size(), false, 0, 0.0f, 112);
        }
        if (z2) {
            enumC7218qq0 = EnumC7218qq0.S;
            f3 = fMax;
        } else if (z) {
            ArrayList arrayList7 = new ArrayList();
            for (Object obj4 : arrayList) {
                C7485rq0 c7485rq3 = (C7485rq0) obj4;
                if (c7485rq3.d >= c6682oq0.l) {
                    if (!arrayList3.isEmpty()) {
                        Iterator it8 = arrayList3.iterator();
                        do {
                            if (it8.hasNext()) {
                            }
                        } while (((C7485rq0) it8.next()) != c7485rq3);
                    }
                    arrayList7.add(obj4);
                    break;
                }
            }
            if (arrayList7.isEmpty()) {
                f3 = fMax;
            } else {
                Iterator it9 = arrayList3.iterator();
                if (!it9.hasNext()) {
                    throw new NoSuchElementException();
                }
                long j = ((C7485rq0) it9.next()).a;
                while (it9.hasNext()) {
                    long j2 = ((C7485rq0) it9.next()).a;
                    if (j > j2) {
                        j = j2;
                    }
                }
                Iterator it10 = arrayList3.iterator();
                if (!it10.hasNext()) {
                    throw new NoSuchElementException();
                }
                long j3 = ((C7485rq0) it10.next()).a;
                while (it10.hasNext()) {
                    long j4 = ((C7485rq0) it10.next()).a;
                    if (j3 < j4) {
                        j3 = j4;
                    }
                }
                Iterator it11 = arrayList7.iterator();
                if (!it11.hasNext()) {
                    throw new NoSuchElementException();
                }
                long j5 = ((C7485rq0) it11.next()).a;
                while (it11.hasNext()) {
                    long j6 = j;
                    long j7 = ((C7485rq0) it11.next()).a;
                    if (j5 > j7) {
                        j5 = j7;
                    }
                    j = j6;
                }
                long j8 = j;
                Iterator it12 = arrayList7.iterator();
                if (!it12.hasNext()) {
                    throw new NoSuchElementException();
                }
                long j9 = ((C7485rq0) it12.next()).a;
                while (it12.hasNext()) {
                    float f7 = fMax;
                    long j10 = ((C7485rq0) it12.next()).a;
                    if (j9 < j10) {
                        j9 = j10;
                    }
                    fMax = f7;
                }
                f3 = fMax;
                if (j3 < j5) {
                    enumC7218qq1 = EnumC7218qq0.O;
                } else if (j8 > j9) {
                    enumC7218qq1 = EnumC7218qq0.Q;
                }
            }
            enumC7218qq0 = enumC7218qq1;
        } else {
            f3 = fMax;
            enumC7218qq0 = enumC7218qq2;
        }
        if (!Float.isNaN(f6) && !arrayList.isEmpty()) {
            Iterator it13 = arrayList.iterator();
            while (true) {
                if (!it13.hasNext()) {
                    f4 = Float.NaN;
                    break;
                }
                if (!Float.isNaN(((C7485rq0) it13.next()).f)) {
                    Iterator it14 = arrayList.iterator();
                    if (!it14.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    C7485rq0 c7485rq4 = (C7485rq0) it14.next();
                    float fMax3 = Float.isNaN(c7485rq4.f) ? 0.0f : c7485rq4.f;
                    while (it14.hasNext()) {
                        C7485rq0 c7485rq5 = (C7485rq0) it14.next();
                        fMax3 = Math.max(fMax3, Float.isNaN(c7485rq5.f) ? 0.0f : c7485rq5.f);
                    }
                    f4 = fMax3;
                    break;
                }
            }
        } else {
            f4 = Float.NaN;
            break;
        }
        int size = arrayList3.size();
        if (arrayList3.isEmpty()) {
            i = 0;
        } else {
            Iterator it15 = arrayList3.iterator();
            int i5 = 0;
            while (it15.hasNext()) {
                if (((C7485rq0) it15.next()).b < f2 && (i5 = i5 + 1) < 0) {
                    AbstractC6820pM.p();
                    throw null;
                }
            }
            i = i5;
        }
        return new C6950pq0(1, enumC7218qq0, f3, size, false, i, f4, 16);
    }
}
