package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class RE extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public Object S;
    public Long T;
    public int U;
    public int V;
    public /* synthetic */ Object W;
    public final /* synthetic */ Long X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RE(Long l, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.X = l;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((RE) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        RE re = new RE(this.X, interfaceC4174fU);
        re.W = obj;
        return re;
    }

    /* JADX WARN: Code duplicated, block: B:113:0x0248  */
    /* JADX WARN: Code duplicated, block: B:116:0x0264 A[LOOP:0: B:111:0x0242->B:116:0x0264, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:120:0x028c A[LOOP:1: B:119:0x028a->B:120:0x028c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:124:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:126:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:130:0x02da  */
    /* JADX WARN: Code duplicated, block: B:132:0x02de  */
    /* JADX WARN: Code duplicated, block: B:133:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:138:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:148:0x0353 A[LOOP:5: B:146:0x034d->B:148:0x0353, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:151:0x0372 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:169:0x0284 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:170:0x0260 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:174:0x02ca A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:179:0x0309 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:181:0x02f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x00cb A[PHI: r17
  0x00cb: PHI (r17v1 XU) = (r17v0 XU), (r17v0 XU), (r17v0 XU), (r17v0 XU), (r17v4 XU), (r17v4 XU) binds: [B:87:0x0190, B:97:0x01b3, B:80:0x0171, B:58:0x0114, B:30:0x0098, B:40:0x00bb] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        WU wu;
        Long l;
        InterfaceC0460Ek1 interfaceC0460Ek1;
        XU xu;
        C5850lj0 c5850lj0;
        C5911ly1 c5911ly1;
        C5850lj0 c5850lj1;
        C5911ly1 c5911ly2;
        C5850lj0 c5850lj2;
        C5850lj0 c5850lj3;
        int iIntValue;
        Object next;
        C5850lj0 c5850lj4;
        SD0 sd0;
        C3036bD c3036bD;
        C8864x c8864x;
        int size;
        ArrayList<C4781hj1> arrayList;
        String str;
        OJ1 oj1A;
        Iterator it;
        int i;
        int i2;
        boolean z;
        int[][] iArr;
        int i3;
        int[] iArr2;
        int[] iArr3;
        int i4;
        int[] iArr4;
        int i5;
        ArrayList arrayList2;
        C4625h9 c4625h9;
        ArrayList arrayList3;
        Iterator it2;
        IE ie;
        int i6;
        int i7;
        int i8;
        int i9;
        VI1 vi1;
        XU xu2 = XU.O;
        int i10 = this.V;
        UG2 ug2 = UG2.a;
        int i11 = 2;
        int i12 = 4;
        try {
            if (i10 == 0) {
                Gg3.i(obj);
                WU wu2 = (WU) this.W;
                C0772Hk1 c0772Hk1 = C9203yF.c;
                this.W = wu2;
                this.S = c0772Hk1;
                Long l2 = this.X;
                this.T = l2;
                this.V = 1;
                if (c0772Hk1.d(this, null) == xu2) {
                    return xu2;
                }
                wu = wu2;
                l = l2;
                interfaceC0460Ek1 = c0772Hk1;
            } else {
                if (i10 != 1) {
                    if (i10 == 2) {
                        Gg3.i(obj);
                    }
                    if (i10 == 3) {
                        iIntValue = this.U;
                        c5850lj3 = (C5850lj0) this.S;
                        wu = (WU) this.W;
                        Gg3.i(obj);
                        sd0 = (SD0) wu.i().N(Rg3.X);
                        c3036bD = new C3036bD(40000L, new C0340Dg1(16), i12);
                        c8864x = new C8864x(sd0, 10);
                        ArrayList arrayList4 = c5850lj3.c;
                        size = arrayList4.size();
                        arrayList = new ArrayList(size);
                        str = c5850lj3.a;
                        oj1A = AbstractC7163qd3.a(str);
                        it = arrayList4.iterator();
                        i = 0;
                        while (true) {
                            if (it.hasNext()) {
                                i2 = i11;
                                z = true;
                                break;
                            }
                            i9 = i + 1;
                            vi1 = (VI1) it.next();
                            if (((Boolean) c8864x.a()).booleanValue()) {
                                i2 = 2;
                                z = false;
                                break;
                            }
                            arrayList.add(c3036bD.a(oj1A, vi1.a, i, c8864x));
                            oj1A.h(vi1.a);
                            C9203yF.a.B(new KE(i9, size));
                            it = it;
                            i = i9;
                            i11 = 2;
                        }
                        iArr = new int[i2][];
                        for (i3 = 0; i3 < i2; i3++) {
                            iArr[i3] = new int[EnumC4245fj1.V.d()];
                        }
                        iArr2 = new int[i2];
                        iArr3 = new int[i2];
                        for (C4781hj1 c4781hj1 : arrayList) {
                            int[] iArr5 = iArr[c4781hj1.b];
                            int iOrdinal = c4781hj1.d.ordinal();
                            iArr5[iOrdinal] = iArr5[iOrdinal] + 1;
                            int i13 = c4781hj1.b;
                            int i14 = iArr2[i13];
                            i8 = c4781hj1.e;
                            if (i8 > 1000) {
                                i8 = 1000;
                            }
                            iArr2[i13] = i14 + i8;
                            iArr3[i13] = iArr3[i13] + 1;
                        }
                        iArr4 = new int[2];
                        i5 = 0;
                        for (i4 = 2; i5 < i4; i4 = 2) {
                            i6 = iArr3[i5];
                            if (i6 == 0) {
                                i7 = 0;
                            } else {
                                i7 = iArr2[i5] / i6;
                            }
                            iArr4[i5] = i7;
                            i5++;
                        }
                        arrayList2 = new ArrayList();
                        for (Object obj2 : arrayList) {
                            if (((C4781hj1) obj2).d.compareTo(EnumC4245fj1.R) >= 0) {
                                arrayList2.add(obj2);
                            }
                        }
                        c4625h9 = new C4625h9(arrayList, AbstractC6552oM.l0(AbstractC6552oM.k0(arrayList2, new C0002Aa(new C6793pF0(23), 19)), 3), iArr4, iArr, z);
                        if (sd0 != null && sd0.c()) {
                            C9203yF c9203yF = C9203yF.a;
                            ArrayList arrayList5 = c5850lj3.c;
                            arrayList3 = new ArrayList(AbstractC7088qM.r(arrayList5, 10));
                            it2 = arrayList5.iterator();
                            while (it2.hasNext()) {
                                arrayList3.add(((VI1) it2.next()).c);
                            }
                            ie = new IE(c4625h9, iIntValue, str, arrayList3);
                            this.W = null;
                            this.S = null;
                            this.V = 4;
                            if (C9203yF.a(ie, this) == xu2) {
                                return xu2;
                            }
                        }
                    } else {
                        if (i10 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Gg3.i(obj);
                    }
                    return ug2;
                }
                l = this.T;
                InterfaceC0460Ek1 interfaceC0460Ek2 = (InterfaceC0460Ek1) this.S;
                wu = (WU) this.W;
                Gg3.i(obj);
                interfaceC0460Ek1 = interfaceC0460Ek2;
            }
            if (l != null) {
                Iterator it3 = C9203yF.i.c.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        xu = xu2;
                        next = null;
                        break;
                    }
                    next = it3.next();
                    xu = xu2;
                    if (((C1159Ld0) next).a == l.longValue()) {
                        break;
                    }
                    xu2 = xu;
                }
                C1159Ld0 c1159Ld0 = (C1159Ld0) next;
                if (c1159Ld0 != null) {
                    String str2 = c1159Ld0.d;
                    List list = c1159Ld0.c;
                    try {
                        c5850lj4 = new C5850lj0(str2);
                        Iterator it4 = list.iterator();
                        while (it4.hasNext() && c5850lj4.c((String) it4.next()) != null) {
                        }
                    } catch (Exception unused) {
                        c5850lj4 = null;
                    }
                    if (c5850lj4 != null) {
                        c5911ly1 = new C5911ly1(c5850lj4, new Integer(c1159Ld0.h));
                    } else {
                        c5911ly1 = null;
                    }
                } else {
                    c5911ly1 = null;
                }
            } else {
                xu = xu2;
                C5850lj0 c5850lj5 = C9203yF.j;
                if (c5850lj5 != null) {
                    String str3 = c5850lj5.a;
                    ArrayList arrayList6 = c5850lj5.c;
                    ArrayList arrayList7 = new ArrayList(AbstractC7088qM.r(arrayList6, 10));
                    Iterator it5 = arrayList6.iterator();
                    while (it5.hasNext()) {
                        arrayList7.add(((VI1) it5.next()).c);
                    }
                    try {
                        c5850lj2 = new C5850lj0(str3);
                        Iterator it6 = arrayList7.iterator();
                        while (it6.hasNext() && c5850lj2.c((String) it6.next()) != null) {
                        }
                    } catch (Exception unused2) {
                        c5850lj2 = null;
                    }
                    if (c5850lj2 != null) {
                        PX1 px1 = C9203yF.i.b;
                        c5911ly2 = new C5911ly1(c5850lj2, new Integer(px1 != null ? px1.c : 0));
                        c5911ly1 = c5911ly2;
                    } else {
                        c5911ly1 = null;
                    }
                } else {
                    C5850lj0 c5850lj6 = C9203yF.k;
                    if (c5850lj6 != null) {
                        String str4 = c5850lj6.a;
                        ArrayList arrayList8 = c5850lj6.c;
                        ArrayList arrayList9 = new ArrayList(AbstractC7088qM.r(arrayList8, 10));
                        Iterator it7 = arrayList8.iterator();
                        while (it7.hasNext()) {
                            arrayList9.add(((VI1) it7.next()).c);
                        }
                        try {
                            c5850lj1 = new C5850lj0(str4);
                            Iterator it8 = arrayList9.iterator();
                            while (it8.hasNext() && c5850lj1.c((String) it8.next()) != null) {
                            }
                        } catch (Exception unused3) {
                            c5850lj1 = null;
                        }
                        if (c5850lj1 != null) {
                            ME me = C9203yF.n;
                            c5911ly2 = new C5911ly1(c5850lj1, new Integer(me != null ? me.c : 0));
                            c5911ly1 = c5911ly2;
                        }
                    } else {
                        C1159Ld0 c1159Ld1 = (C1159Ld0) AbstractC6552oM.S(C9203yF.i.c);
                        if (c1159Ld1 != null) {
                            String str5 = c1159Ld1.d;
                            List list2 = c1159Ld1.c;
                            try {
                                c5850lj0 = new C5850lj0(str5);
                                Iterator it9 = list2.iterator();
                                while (it9.hasNext() && c5850lj0.c((String) it9.next()) != null) {
                                }
                            } catch (Exception unused4) {
                                c5850lj0 = null;
                            }
                            if (c5850lj0 != null) {
                                c5911ly1 = new C5911ly1(c5850lj0, new Integer(c1159Ld1.h));
                            }
                        }
                    }
                    c5911ly1 = null;
                }
            }
            if (c5911ly1 == null) {
                c5911ly1 = new C5911ly1(null, new Integer(0));
            }
            ((C0772Hk1) interfaceC0460Ek1).f(null);
            c5850lj3 = (C5850lj0) c5911ly1.O;
            iIntValue = ((Number) c5911ly1.P).intValue();
            if (c5850lj3 != null) {
                ArrayList arrayList10 = c5850lj3.c;
                if (!arrayList10.isEmpty()) {
                    C9203yF c9203yF2 = C9203yF.a;
                    KE ke = new KE(0, arrayList10.size());
                    this.W = wu;
                    this.S = c5850lj3;
                    this.T = null;
                    this.U = iIntValue;
                    this.V = 3;
                    Object objA = C9203yF.a(ke, this);
                    xu2 = xu;
                    if (objA == xu2) {
                        return xu2;
                    }
                    sd0 = (SD0) wu.i().N(Rg3.X);
                    c3036bD = new C3036bD(40000L, new C0340Dg1(16), i12);
                    c8864x = new C8864x(sd0, 10);
                    ArrayList arrayList11 = c5850lj3.c;
                    size = arrayList11.size();
                    arrayList = new ArrayList(size);
                    str = c5850lj3.a;
                    oj1A = AbstractC7163qd3.a(str);
                    it = arrayList11.iterator();
                    i = 0;
                    while (true) {
                        if (it.hasNext()) {
                            i2 = i11;
                            z = true;
                            break;
                        }
                        i9 = i + 1;
                        vi1 = (VI1) it.next();
                        if (((Boolean) c8864x.a()).booleanValue()) {
                            i2 = 2;
                            z = false;
                            break;
                        }
                        arrayList.add(c3036bD.a(oj1A, vi1.a, i, c8864x));
                        oj1A.h(vi1.a);
                        C9203yF.a.B(new KE(i9, size));
                        it = it;
                        i = i9;
                        i11 = 2;
                    }
                    iArr = new int[i2][];
                    while (i3 < i2) {
                        iArr[i3] = new int[EnumC4245fj1.V.d()];
                    }
                    iArr2 = new int[i2];
                    iArr3 = new int[i2];
                    while (r0.hasNext()) {
                        int[] iArr6 = iArr[c4781hj1.b];
                        int iOrdinal2 = c4781hj1.d.ordinal();
                        iArr6[iOrdinal2] = iArr6[iOrdinal2] + 1;
                        int i15 = c4781hj1.b;
                        int i16 = iArr2[i15];
                        i8 = c4781hj1.e;
                        if (i8 > 1000) {
                            i8 = 1000;
                        }
                        iArr2[i15] = i16 + i8;
                        iArr3[i15] = iArr3[i15] + 1;
                    }
                    iArr4 = new int[2];
                    i5 = 0;
                    while (i5 < i4) {
                        i6 = iArr3[i5];
                        if (i6 == 0) {
                            i7 = 0;
                        } else {
                            i7 = iArr2[i5] / i6;
                        }
                        iArr4[i5] = i7;
                        i5++;
                    }
                    arrayList2 = new ArrayList();
                    while (r10.hasNext()) {
                        if (((C4781hj1) obj2).d.compareTo(EnumC4245fj1.R) >= 0) {
                            arrayList2.add(obj2);
                        }
                    }
                    c4625h9 = new C4625h9(arrayList, AbstractC6552oM.l0(AbstractC6552oM.k0(arrayList2, new C0002Aa(new C6793pF0(23), 19)), 3), iArr4, iArr, z);
                    if (sd0 != null) {
                        C9203yF c9203yF3 = C9203yF.a;
                        ArrayList arrayList12 = c5850lj3.c;
                        arrayList3 = new ArrayList(AbstractC7088qM.r(arrayList12, 10));
                        it2 = arrayList12.iterator();
                        while (it2.hasNext()) {
                            arrayList3.add(((VI1) it2.next()).c);
                        }
                        ie = new IE(c4625h9, iIntValue, str, arrayList3);
                        this.W = null;
                        this.S = null;
                        this.V = 4;
                        if (C9203yF.a(ie, this) == xu2) {
                            return xu2;
                        }
                    }
                    return ug2;
                }
            }
            XU xu3 = xu;
            C9203yF c9203yF4 = C9203yF.a;
            JE je = JE.a;
            this.W = null;
            this.S = null;
            this.T = null;
            this.V = 2;
            return C9203yF.a(je, this) == xu3 ? xu3 : ug2;
        } catch (Throwable th) {
            ((C0772Hk1) interfaceC0460Ek1).f(null);
            throw th;
        }
    }
}
