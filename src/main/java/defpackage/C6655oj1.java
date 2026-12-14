package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: oj1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6655oj1 implements InterfaceC2611Zc1 {
    public final C5027if0 a;

    public C6655oj1(C5027if0 c5027if0) {
        this.a = c5027if0;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [Gi0, HH0] */
    /* JADX WARN: Type inference failed for: r3v5, types: [Gi0, HH0] */
    @Override // defpackage.InterfaceC2611Zc1
    public final int a(JC0 jc0, List list, int i) {
        ArrayList arrayListA = V03.a(jc0);
        C5027if0 c5027if0 = this.a;
        c5027if0.getClass();
        List list2 = (List) AbstractC6552oM.L(1, arrayListA);
        InterfaceC2299Wc1 interfaceC2299Wc1 = list2 != null ? (InterfaceC2299Wc1) AbstractC6552oM.K(list2) : null;
        List list3 = (List) AbstractC6552oM.L(2, arrayListA);
        c5027if0.h.b(interfaceC2299Wc1, list3 != null ? (InterfaceC2299Wc1) AbstractC6552oM.K(list3) : null, AbstractC5848li3.b(i, 0, 13));
        List list4 = (List) AbstractC6552oM.K(arrayListA);
        if (list4 == null) {
            list4 = Q50.O;
        }
        return (int) (AbstractC3956ef0.b(list4, c5027if0.k, c5027if0.j, i, jc0.V(c5027if0.c), jc0.V(c5027if0.e), c5027if0.f, c5027if0.g, c5027if0.h) >> 32);
    }

    /* JADX WARN: Type inference failed for: r1v6, types: [Gi0, HH0] */
    @Override // defpackage.InterfaceC2611Zc1
    public final int b(JC0 jc0, List list, int i) {
        ArrayList arrayListA = V03.a(jc0);
        C5027if0 c5027if0 = this.a;
        c5027if0.getClass();
        List list2 = (List) AbstractC6552oM.L(1, arrayListA);
        InterfaceC2299Wc1 interfaceC2299Wc1 = list2 != null ? (InterfaceC2299Wc1) AbstractC6552oM.K(list2) : null;
        List list3 = (List) AbstractC6552oM.L(2, arrayListA);
        c5027if0.h.b(interfaceC2299Wc1, list3 != null ? (InterfaceC2299Wc1) AbstractC6552oM.K(list3) : null, AbstractC5848li3.b(0, i, 7));
        List list4 = (List) AbstractC6552oM.K(arrayListA);
        if (list4 == null) {
            list4 = Q50.O;
        }
        int iV = jc0.V(c5027if0.c);
        ?? r1 = c5027if0.i;
        int size = list4.size();
        int i2 = 0;
        int iMax = 0;
        int i3 = 0;
        int i4 = 0;
        while (i2 < size) {
            int iIntValue = ((Number) r1.i((InterfaceC2299Wc1) list4.get(i2), Integer.valueOf(i2), Integer.valueOf(i))).intValue() + iV;
            int i5 = i2 + 1;
            if (i5 - i3 == c5027if0.f || i5 == list4.size()) {
                iMax = Math.max(iMax, (i4 + iIntValue) - iV);
                i3 = i2;
                i4 = 0;
            } else {
                i4 += iIntValue;
            }
            i2 = i5;
        }
        return iMax;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6655oj1) && AbstractC2894ag3.b(this.a, ((C6655oj1) obj).a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.InterfaceC2611Zc1
    public final InterfaceC2877ad1 f(InterfaceC3145bd1 interfaceC3145bd1, List list, long j) throws Throwable {
        InterfaceC2299Wc1 interfaceC2299Wc1;
        SB0 sb0;
        AbstractC4380gE1 abstractC4380gE1;
        InterfaceC2299Wc1 interfaceC2299Wc2;
        AbstractC4380gE1 abstractC4380gE2;
        SB0 sb1;
        int i;
        C1391Nj1 c1391Nj1;
        int i2;
        C2886af0 c2886af0;
        long jA;
        AbstractC4380gE1 abstractC4380gE3;
        long jA2;
        AbstractC4380gE1 abstractC4380gE1B;
        ArrayList arrayListA = V03.a(interfaceC3145bd1);
        C5027if0 c5027if0 = this.a;
        int i3 = c5027if0.g;
        R50 r50 = R50.O;
        if (i3 != 0 && c5027if0.f != 0 && !arrayListA.isEmpty()) {
            int iH = C5772lS.h(j);
            C4492gf0 c4492gf0 = c5027if0.h;
            if (iH != 0 || c4492gf0.a == 1) {
                List list2 = (List) AbstractC6552oM.I(arrayListA);
                if (list2.isEmpty()) {
                    return interfaceC3145bd1.q(0, 0, r50, Z80.m0);
                }
                List list3 = (List) AbstractC6552oM.L(1, arrayListA);
                InterfaceC2299Wc1 interfaceC2299Wc3 = list3 != null ? (InterfaceC2299Wc1) AbstractC6552oM.K(list3) : null;
                List list4 = (List) AbstractC6552oM.L(2, arrayListA);
                InterfaceC2299Wc1 interfaceC2299Wc4 = list4 != null ? (InterfaceC2299Wc1) AbstractC6552oM.K(list4) : null;
                list2.size();
                c4492gf0.getClass();
                long jH = AbstractC3399ca3.h(AbstractC3399ca3.b(10, AbstractC3399ca3.a(1, j)));
                if (interfaceC2299Wc3 != null) {
                    AbstractC3956ef0.c(interfaceC2299Wc3, c5027if0, jH, new C4224ff0(c4492gf0, c5027if0, 0));
                    c4492gf0.d = interfaceC2299Wc3;
                }
                if (interfaceC2299Wc4 != null) {
                    AbstractC3956ef0.c(interfaceC2299Wc4, c5027if0, jH, new C4224ff0(c4492gf0, c5027if0, 1));
                    c4492gf0.f = interfaceC2299Wc4;
                }
                Iterator it = list2.iterator();
                long jA3 = AbstractC3399ca3.a(1, j);
                C8266uk1 c8266uk1 = new C8266uk1(new InterfaceC2877ad1[16]);
                int i4 = C5772lS.i(jA3);
                int iK = C5772lS.k(jA3);
                int iH2 = C5772lS.h(jA3);
                C1495Oj1 c1495Oj1 = VB0.a;
                C1495Oj1 c1495Oj2 = new C1495Oj1();
                ArrayList arrayList = new ArrayList();
                int iCeil = (int) Math.ceil(interfaceC3145bd1.C(c5027if0.c));
                int iCeil2 = (int) Math.ceil(interfaceC3145bd1.C(c5027if0.e));
                long jA4 = AbstractC5848li3.a(0, i4, 0, iH2);
                long jH2 = AbstractC3399ca3.h(AbstractC3399ca3.b(14, jA4));
                if (it.hasNext()) {
                    C8195uV c8195uV = AbstractC3956ef0.a;
                    try {
                        interfaceC2299Wc1 = (InterfaceC2299Wc1) it.next();
                    } catch (IndexOutOfBoundsException unused) {
                        interfaceC2299Wc1 = null;
                    }
                } else {
                    interfaceC2299Wc1 = null;
                }
                if (interfaceC2299Wc1 != null) {
                    if (Vg3.b(Vg3.a(interfaceC2299Wc1)) == 0.0f) {
                        Vg3.a(interfaceC2299Wc1);
                        abstractC4380gE1B = interfaceC2299Wc1.b(jH2);
                        jA2 = SB0.a(abstractC4380gE1B.m0(), abstractC4380gE1B.k0());
                    } else {
                        C8195uV c8195uV2 = AbstractC3956ef0.a;
                        int iX = interfaceC2299Wc1.X(Reader.READ_DONE);
                        jA2 = SB0.a(iX, interfaceC2299Wc1.a0(iX));
                        abstractC4380gE1B = null;
                    }
                    sb0 = new SB0(jA2);
                    abstractC4380gE1 = abstractC4380gE1B;
                } else {
                    c8266uk1 = c8266uk1;
                    r50 = r50;
                    sb0 = null;
                    abstractC4380gE1 = null;
                }
                long j2 = jA4;
                Integer numValueOf = sb0 != null ? Integer.valueOf((int) (sb0.a >> 32)) : null;
                Integer numValueOf2 = sb0 != null ? Integer.valueOf((int) (sb0.a & 4294967295L)) : null;
                C1391Nj1 c1391Nj2 = new C1391Nj1();
                C1391Nj1 c1391Nj3 = new C1391Nj1();
                InterfaceC2299Wc1 interfaceC2299Wc5 = interfaceC2299Wc1;
                Integer numValueOf3 = numValueOf;
                int i5 = c5027if0.f;
                AbstractC4380gE1 abstractC4380gE4 = abstractC4380gE1;
                C4492gf0 c4492gf1 = c5027if0.h;
                Integer num = numValueOf2;
                C9019xa c9019xa = new C9019xa(i5, c4492gf1, jA3, c5027if0.g, iCeil, iCeil2);
                C1909Sj c1909SjB = c9019xa.b(it.hasNext(), 0, SB0.a(i4, iH2), sb0, 0, 0, 0, false, false);
                C2886af0 c2886af0A = c1909SjB.b ? c9019xa.a(c1909SjB, sb0 != null, -1, 0, i4, 0) : null;
                int i6 = i4;
                C1909Sj c1909Sj = c1909SjB;
                C5027if0 c5027if1 = c5027if0;
                InterfaceC2299Wc1 interfaceC2299Wc6 = interfaceC2299Wc5;
                int i7 = 0;
                int i8 = 0;
                int i9 = 0;
                int i10 = 0;
                int i11 = iK;
                C2886af0 c2886af1 = c2886af0A;
                C1391Nj1 c1391Nj4 = c1391Nj2;
                AbstractC4380gE1 abstractC4380gE5 = abstractC4380gE4;
                int iMax = 0;
                int i12 = 0;
                while (!c1909Sj.b && interfaceC2299Wc6 != null) {
                    int iIntValue = numValueOf3.intValue();
                    C1391Nj1 c1391Nj5 = c1391Nj3;
                    int iIntValue2 = num.intValue();
                    int i13 = i4;
                    int i14 = i7 + iIntValue;
                    iMax = Math.max(iMax, iIntValue2);
                    int i15 = i6 - iIntValue;
                    int i16 = i12 + 1;
                    c4492gf1.getClass();
                    arrayList.add(interfaceC2299Wc6);
                    c1495Oj2.i(i12, abstractC4380gE5);
                    int i17 = i16 - i8;
                    if (it.hasNext()) {
                        C8195uV c8195uV3 = AbstractC3956ef0.a;
                        try {
                            interfaceC2299Wc2 = (InterfaceC2299Wc1) it.next();
                        } catch (IndexOutOfBoundsException unused2) {
                            interfaceC2299Wc2 = null;
                        }
                        interfaceC2299Wc6 = interfaceC2299Wc2;
                    } else {
                        interfaceC2299Wc6 = null;
                    }
                    if (interfaceC2299Wc6 != null) {
                        if (Vg3.b(Vg3.a(interfaceC2299Wc6)) == 0.0f) {
                            Vg3.a(interfaceC2299Wc6);
                            AbstractC4380gE1 abstractC4380gE1B2 = interfaceC2299Wc6.b(jH2);
                            abstractC4380gE3 = abstractC4380gE1B2;
                            jA = SB0.a(abstractC4380gE1B2.m0(), abstractC4380gE1B2.k0());
                        } else {
                            C8195uV c8195uV4 = AbstractC3956ef0.a;
                            int iX2 = interfaceC2299Wc6.X(Reader.READ_DONE);
                            jA = SB0.a(iX2, interfaceC2299Wc6.a0(iX2));
                            abstractC4380gE3 = null;
                        }
                        sb1 = new SB0(jA);
                        abstractC4380gE2 = abstractC4380gE3;
                    } else {
                        it = it;
                        abstractC4380gE2 = null;
                        sb1 = null;
                    }
                    AbstractC4380gE1 abstractC4380gE6 = abstractC4380gE2;
                    Integer numValueOf4 = sb1 != null ? Integer.valueOf(((int) (sb1.a >> 32)) + iCeil) : null;
                    long j3 = jH2;
                    Integer numValueOf5 = sb1 != null ? Integer.valueOf((int) (sb1.a & 4294967295L)) : null;
                    C1909Sj c1909SjB2 = c9019xa.b(it.hasNext(), i17, SB0.a(i15, iH2), sb1 == null ? null : new SB0(SB0.a(numValueOf4.intValue(), numValueOf5.intValue())), i10, i9, iMax, false, false);
                    if (c1909SjB2.a) {
                        i2 = i13;
                        int iMin = Math.min(Math.max(i11, i14), i2);
                        int i18 = i9 + iMax;
                        C2886af0 c2886af0A2 = c9019xa.a(c1909SjB2, sb1 != null, i10, i18, i15, i17);
                        c1391Nj5.a(iMax);
                        int i19 = (iH2 - i18) - iCeil2;
                        C1391Nj1 c1391Nj6 = c1391Nj4;
                        c1391Nj6.a(i16);
                        i10++;
                        i8 = i16;
                        numValueOf3 = numValueOf4 != null ? Integer.valueOf(numValueOf4.intValue() - iCeil) : null;
                        c2886af0 = c2886af0A2;
                        i9 = i18 + iCeil2;
                        c1391Nj1 = c1391Nj6;
                        i = 0;
                        i11 = iMin;
                        c1391Nj3 = c1391Nj5;
                        iH2 = i19;
                        i15 = i2;
                        iMax = 0;
                    } else {
                        i = i14;
                        c1391Nj3 = c1391Nj5;
                        c1391Nj1 = c1391Nj4;
                        i2 = i13;
                        numValueOf3 = numValueOf4;
                        c2886af0 = c2886af1;
                    }
                    c2886af1 = c2886af0;
                    c1391Nj4 = c1391Nj1;
                    i7 = i;
                    abstractC4380gE5 = abstractC4380gE6;
                    num = numValueOf5;
                    i12 = i16;
                    i4 = i2;
                    jH2 = j3;
                    int i20 = i15;
                    c1909Sj = c1909SjB2;
                    it = it;
                    i6 = i20;
                }
                C1391Nj1 c1391Nj7 = c1391Nj4;
                if (c2886af1 != null) {
                    C2886af0 c2886af2 = c2886af1;
                    arrayList.add(c2886af2.a);
                    c1495Oj2.i(arrayList.size() - 1, c2886af2.b);
                    int i21 = c1391Nj7.b - 1;
                    boolean z = c2886af2.d;
                    long j4 = c2886af2.c;
                    if (z) {
                        c1391Nj3.e(i21, Math.max(c1391Nj3.c(i21), (int) (j4 & 4294967295L)));
                        int i22 = c1391Nj7.b;
                        if (i22 == 0) {
                            throw new NoSuchElementException("IntList is empty.");
                        }
                        c1391Nj7.e(i21, c1391Nj7.a[i22 - 1] + 1);
                    } else {
                        c1391Nj3.a((int) (j4 & 4294967295L));
                        int i23 = c1391Nj7.b;
                        if (i23 == 0) {
                            throw new NoSuchElementException("IntList is empty.");
                        }
                        c1391Nj7.a(c1391Nj7.a[i23 - 1] + 1);
                    }
                }
                int size = arrayList.size();
                Object[] objArr = new AbstractC4380gE1[size];
                for (int i24 = 0; i24 < size; i24++) {
                    objArr[i24] = c1495Oj2.f(i24);
                }
                int i25 = c1391Nj7.b;
                int[] iArr = new int[i25];
                for (int i26 = 0; i26 < i25; i26++) {
                    iArr[i26] = 0;
                }
                int i27 = 0;
                int i28 = c1391Nj7.b;
                int[] iArr2 = new int[i28];
                int i29 = 0;
                while (i29 < i28) {
                    iArr2[i29] = i27;
                    i29++;
                    i27 = 0;
                }
                int[] iArr3 = c1391Nj7.a;
                int i30 = c1391Nj7.b;
                int iMax2 = i11;
                int i31 = 0;
                int i32 = 0;
                int i33 = 0;
                while (i31 < i30) {
                    int i34 = iArr3[i31];
                    int iC = c1391Nj3.c(i31);
                    C5027if0 c5027if2 = c5027if1;
                    int i35 = iMax2;
                    C1391Nj1 c1391Nj8 = c1391Nj3;
                    int i36 = iMax2;
                    int i37 = iCeil;
                    int i38 = i31;
                    int i39 = iCeil;
                    ArrayList arrayList2 = arrayList;
                    ArrayList arrayList3 = arrayList;
                    AbstractC4380gE1[] abstractC4380gE1Arr = objArr;
                    Object[] objArr2 = objArr;
                    C8266uk1 c8266uk2 = c8266uk1;
                    R50 r51 = r50;
                    C5027if0 c5027if3 = c5027if1;
                    int[] iArr4 = iArr3;
                    int[] iArr5 = iArr;
                    int[] iArr6 = iArr;
                    int[] iArr7 = iArr2;
                    InterfaceC2877ad1 interfaceC2877ad1C = Yg3.c(c5027if2, i35, C5772lS.j(j2), C5772lS.i(j2), iC, i37, interfaceC3145bd1, arrayList2, abstractC4380gE1Arr, i32, i34, iArr5, i38);
                    int iB = interfaceC2877ad1C.b();
                    int iA = interfaceC2877ad1C.a();
                    iArr7[i38] = iA;
                    i33 += iA;
                    iMax2 = Math.max(i36, iB);
                    c8266uk2.c(interfaceC2877ad1C);
                    i31 = i38 + 1;
                    iArr2 = iArr7;
                    iArr3 = iArr4;
                    i32 = i34;
                    iCeil = i39;
                    arrayList = arrayList3;
                    i30 = i30;
                    j2 = j2;
                    iArr = iArr6;
                    c1391Nj3 = c1391Nj8;
                    r50 = r51;
                    c5027if1 = c5027if3;
                    c8266uk1 = c8266uk2;
                    objArr = objArr2;
                }
                int i40 = iMax2;
                C5027if0 c5027if4 = c5027if1;
                C8266uk1 c8266uk3 = c8266uk1;
                Map map = r50;
                int[] iArr8 = iArr;
                int[] iArr9 = iArr2;
                if (c8266uk3.l()) {
                    i40 = 0;
                    i33 = 0;
                }
                InterfaceC7451ri interfaceC7451ri = c5027if4.b;
                if (interfaceC7451ri == null) {
                    throw new IllegalArgumentException("null verticalArrangement".toString());
                }
                int i41 = AbstractC9316yf3.i(((c8266uk3.Q - 1) * interfaceC3145bd1.V(interfaceC7451ri.b())) + i33, C5772lS.j(jA3), C5772lS.h(jA3));
                interfaceC7451ri.o(interfaceC3145bd1, i41, iArr9, iArr8);
                return interfaceC3145bd1.q(AbstractC9316yf3.i(i40, C5772lS.k(jA3), C5772lS.i(jA3)), i41, map, new C3689df0(0, c8266uk3));
            }
        }
        return interfaceC3145bd1.q(0, 0, r50, Z80.l0);
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [Gi0, HH0] */
    /* JADX WARN: Type inference failed for: r3v5, types: [Gi0, HH0] */
    @Override // defpackage.InterfaceC2611Zc1
    public final int g(JC0 jc0, List list, int i) {
        ArrayList arrayListA = V03.a(jc0);
        C5027if0 c5027if0 = this.a;
        c5027if0.getClass();
        List list2 = (List) AbstractC6552oM.L(1, arrayListA);
        InterfaceC2299Wc1 interfaceC2299Wc1 = list2 != null ? (InterfaceC2299Wc1) AbstractC6552oM.K(list2) : null;
        List list3 = (List) AbstractC6552oM.L(2, arrayListA);
        c5027if0.h.b(interfaceC2299Wc1, list3 != null ? (InterfaceC2299Wc1) AbstractC6552oM.K(list3) : null, AbstractC5848li3.b(i, 0, 13));
        List list4 = (List) AbstractC6552oM.K(arrayListA);
        if (list4 == null) {
            list4 = Q50.O;
        }
        return (int) (AbstractC3956ef0.b(list4, c5027if0.k, c5027if0.j, i, jc0.V(c5027if0.c), jc0.V(c5027if0.e), c5027if0.f, c5027if0.g, c5027if0.h) >> 32);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    /* JADX WARN: Type inference failed for: r7v3, types: [Gi0, HH0] */
    /* JADX WARN: Type inference failed for: r9v4, types: [Gi0, HH0] */
    @Override // defpackage.InterfaceC2611Zc1
    public final int i(JC0 jc0, List list, int i) {
        int i2;
        ArrayList arrayListA = V03.a(jc0);
        C5027if0 c5027if0 = this.a;
        c5027if0.getClass();
        List list2 = (List) AbstractC6552oM.L(1, arrayListA);
        InterfaceC2299Wc1 interfaceC2299Wc1 = list2 != null ? (InterfaceC2299Wc1) AbstractC6552oM.K(list2) : null;
        List list3 = (List) AbstractC6552oM.L(2, arrayListA);
        c5027if0.h.b(interfaceC2299Wc1, list3 != null ? (InterfaceC2299Wc1) AbstractC6552oM.K(list3) : null, AbstractC5848li3.b(0, i, 7));
        List list4 = (List) AbstractC6552oM.K(arrayListA);
        if (list4 == null) {
            list4 = Q50.O;
        }
        int iV = jc0.V(c5027if0.c);
        int iV2 = jc0.V(c5027if0.e);
        ?? r7 = c5027if0.k;
        ?? r9 = c5027if0.j;
        if (list4.isEmpty()) {
            return 0;
        }
        int size = list4.size();
        int[] iArr = new int[size];
        for (int i3 = 0; i3 < size; i3++) {
            iArr[i3] = 0;
        }
        int size2 = list4.size();
        int[] iArr2 = new int[size2];
        for (int i4 = 0; i4 < size2; i4++) {
            iArr2[i4] = 0;
        }
        int size3 = list4.size();
        for (int i5 = 0; i5 < size3; i5++) {
            InterfaceC2299Wc1 interfaceC2299Wc2 = (InterfaceC2299Wc1) list4.get(i5);
            int iIntValue = ((Number) r7.i(interfaceC2299Wc2, Integer.valueOf(i5), Integer.valueOf(i))).intValue();
            iArr[i5] = iIntValue;
            iArr2[i5] = ((Number) r9.i(interfaceC2299Wc2, Integer.valueOf(i5), Integer.valueOf(iIntValue))).intValue();
        }
        int i6 = c5027if0.g;
        int i7 = c5027if0.f;
        int i8 = Reader.READ_DONE;
        if (i6 != Integer.MAX_VALUE && i7 != Integer.MAX_VALUE) {
            i8 = i7 * i6;
        }
        int size4 = list4.size();
        C4492gf0 c4492gf0 = c5027if0.h;
        int iMin = Math.min(i8 - (((i8 >= size4 || !((i2 = c4492gf0.a) == 3 || i2 == 4)) && (i8 < list4.size() || i6 < c4492gf0.b || c4492gf0.a != 4)) ? 0 : 1), list4.size());
        int size5 = ((list4.size() - 1) * iV) + AbstractC0450Ei.L(iArr);
        if (size2 == 0) {
            throw new NoSuchElementException();
        }
        int i9 = iArr2[0];
        YB0 it = new ZB0(1, size2 - 1, 1).iterator();
        while (it.Q) {
            int i10 = iArr2[it.a()];
            if (i9 < i10) {
                i9 = i10;
            }
        }
        if (size == 0) {
            throw new NoSuchElementException();
        }
        int i11 = iArr[0];
        YB0 it2 = new ZB0(1, size - 1, 1).iterator();
        while (it2.Q) {
            int i12 = iArr[it2.a()];
            if (i11 < i12) {
                i11 = i12;
            }
        }
        int i13 = size5;
        while (i11 <= size5 && i9 != i) {
            i13 = (i11 + size5) / 2;
            int[] iArr3 = iArr2;
            int[] iArr4 = iArr;
            long jB = AbstractC3956ef0.b(list4, new C3421cf0(iArr, 0), new C3421cf0(iArr2, 1), i13, iV, iV2, i7, i6, c4492gf0);
            i9 = (int) (jB >> 32);
            int i14 = (int) (jB & 4294967295L);
            if (i9 > i || i14 < iMin) {
                i11 = i13 + 1;
                if (i11 > size5) {
                    return i11;
                }
            } else {
                if (i9 >= i) {
                    return i13;
                }
                size5 = i13 - 1;
            }
            iArr2 = iArr3;
            iArr = iArr4;
        }
        return i13;
    }

    public final String toString() {
        return "MultiContentMeasurePolicyImpl(measurePolicy=" + this.a + ')';
    }
}
