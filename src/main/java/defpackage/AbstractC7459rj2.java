package defpackage;

/* JADX INFO: renamed from: rj2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7459rj2 {
    public static final long a = Xa3.m(14);
    public static final long b = Xa3.m(0);
    public static final long c = C8427vM.g;
    public static final InterfaceC7578sA2 d;

    static {
        long j = C8427vM.b;
        d = j != 16 ? new IM(j) : C7310rA2.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0031  */
    /* JADX WARN: Code duplicated, block: B:81:0x0123  */
    public static final C7192qj2 a(C7192qj2 c7192qj2, long j, AbstractC8032tt abstractC8032tt, float f, long j2, C1794Rg0 c1794Rg0, C1378Ng0 c1378Ng0, C1482Og0 c1482Og0, AbstractC7442rg0 abstractC7442rg0, String str, long j3, C5873lp c5873lp, C7846tA2 c7846tA2, C9516zQ0 c9516zQ0, long j4, C0521Ez2 c0521Ez2, B92 b92, C6794pF1 c6794pF1, AbstractC3525d30 abstractC3525d30) {
        C7846tA2 c7846tA3;
        long j5;
        AbstractC3525d30 abstractC3525d31;
        InterfaceC7578sA2 im;
        String str2 = str;
        C5873lp c5873lp2 = c5873lp;
        if ((!Xa3.n(j2)) && !C3298cB2.a(j2, c7192qj2.b)) {
            c7846tA3 = c7846tA2;
            j5 = j4;
            abstractC3525d31 = abstractC3525d30;
        } else if ((abstractC8032tt != null || j == 16 || C8427vM.c(j, c7192qj2.a.a())) && ((c1378Ng0 == null || c1378Ng0.equals(c7192qj2.d)) && ((c1794Rg0 == null || c1794Rg0.equals(c7192qj2.c)) && ((abstractC7442rg0 == null || abstractC7442rg0 == c7192qj2.f) && (!(!Xa3.n(j3)) || C3298cB2.a(j3, c7192qj2.h)))))) {
            if ((c0521Ez2 == null || c0521Ez2.equals(c7192qj2.m)) && AbstractC2894ag3.b(abstractC8032tt, c7192qj2.a.b()) && ((abstractC8032tt == null || f == c7192qj2.a.c()) && ((c1482Og0 == null || c1482Og0.equals(c7192qj2.e)) && ((str2 == null || str2.equals(c7192qj2.g)) && (c5873lp2 == null || c5873lp2.equals(c7192qj2.i)))))) {
                c7846tA3 = c7846tA2;
                if ((c7846tA3 == null || c7846tA3.equals(c7192qj2.j)) && (c9516zQ0 == null || c9516zQ0.equals(c7192qj2.k))) {
                    j5 = j4;
                    if ((j5 == 16 || C8427vM.c(j5, c7192qj2.l)) && ((b92 == null || b92.equals(c7192qj2.n)) && (c6794pF1 == null || c6794pF1.equals(c7192qj2.o)))) {
                        abstractC3525d31 = abstractC3525d30;
                        if (abstractC3525d31 == null || abstractC3525d31.equals(c7192qj2.p)) {
                            return c7192qj2;
                        }
                    }
                }
                abstractC3525d31 = abstractC3525d30;
            } else {
                c7846tA3 = c7846tA2;
            }
            j5 = j4;
            abstractC3525d31 = abstractC3525d30;
        } else {
            c7846tA3 = c7846tA2;
            j5 = j4;
            abstractC3525d31 = abstractC3525d30;
        }
        C7310rA2 c7310rA2 = C7310rA2.a;
        if (abstractC8032tt != null) {
            if (abstractC8032tt instanceof C0453Ei2) {
                long jF = AbstractC3399ca3.f(f, ((C0453Ei2) abstractC8032tt).a);
                if (jF != 16) {
                    im = new IM(jF);
                } else {
                    im = c7310rA2;
                }
            } else {
                if (!(abstractC8032tt instanceof AbstractC9449z92)) {
                    throw new C6288nN();
                }
                im = new C8568vt((AbstractC9449z92) abstractC8032tt, f);
            }
        } else if (j != 16) {
            im = new IM(j);
        } else {
            im = c7310rA2;
        }
        InterfaceC7578sA2 interfaceC7578sA2 = c7192qj2.a;
        interfaceC7578sA2.getClass();
        boolean z = im instanceof C8568vt;
        if (z && (interfaceC7578sA2 instanceof C8568vt)) {
            C8568vt c8568vt = (C8568vt) im;
            float fC = ((C8568vt) im).b;
            if (Float.isNaN(fC)) {
                fC = interfaceC7578sA2.c();
            }
            im = new C8568vt(c8568vt.a, fC);
        } else if ((!z || (interfaceC7578sA2 instanceof C8568vt)) && ((!z && (interfaceC7578sA2 instanceof C8568vt)) || im.equals(c7310rA2))) {
            im = interfaceC7578sA2;
        }
        AbstractC7442rg0 abstractC7442rg1 = abstractC7442rg0 == null ? c7192qj2.f : abstractC7442rg0;
        long j6 = !Xa3.n(j2) ? j2 : c7192qj2.b;
        C1794Rg0 c1794Rg1 = c1794Rg0 == null ? c7192qj2.c : c1794Rg0;
        C1378Ng0 c1378Ng1 = c1378Ng0 == null ? c7192qj2.d : c1378Ng0;
        C1482Og0 c1482Og1 = c1482Og0 == null ? c7192qj2.e : c1482Og0;
        if (str2 == null) {
            str2 = c7192qj2.g;
        }
        long j7 = !Xa3.n(j3) ? j3 : c7192qj2.h;
        if (c5873lp2 == null) {
            c5873lp2 = c7192qj2.i;
        }
        if (c7846tA3 == null) {
            c7846tA3 = c7192qj2.j;
        }
        C9516zQ0 c9516zQ1 = c9516zQ0 == null ? c7192qj2.k : c9516zQ0;
        if (j5 == 16) {
            j5 = c7192qj2.l;
        }
        long j8 = j5;
        C0521Ez2 c0521Ez3 = c0521Ez2 == null ? c7192qj2.m : c0521Ez2;
        B92 b93 = b92 == null ? c7192qj2.n : b92;
        C6794pF1 c6794pF2 = c7192qj2.o;
        if (c6794pF2 == null) {
            c6794pF2 = c6794pF1;
        }
        if (abstractC3525d31 == null) {
            abstractC3525d31 = c7192qj2.p;
        }
        return new C7192qj2(im, j6, c1794Rg1, c1378Ng1, c1482Og1, abstractC7442rg1, str2, j7, c5873lp2, c7846tA3, c9516zQ1, j8, c0521Ez3, b93, c6794pF2, abstractC3525d31);
    }

    public static final Object b(Object obj, Object obj2, float f) {
        return ((double) f) < 0.5d ? obj : obj2;
    }

    public static final long c(float f, long j, long j2) {
        if (Xa3.n(j) || Xa3.n(j2)) {
            return ((C3298cB2) b(new C3298cB2(j), new C3298cB2(j2), f)).a;
        }
        if (Xa3.n(j) || Xa3.n(j2)) {
            throw new IllegalArgumentException("Cannot perform operation for Unspecified type.".toString());
        }
        if (C3566dB2.a(C3298cB2.b(j), C3298cB2.b(j2))) {
            return Xa3.p(ZF2.j(C3298cB2.c(j), C3298cB2.c(j2), f), 1095216660480L & j);
        }
        throw new IllegalArgumentException(("Cannot perform operation for " + ((Object) C3566dB2.b(C3298cB2.b(j))) + " and " + ((Object) C3566dB2.b(C3298cB2.b(j2)))).toString());
    }
}
