package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.List;

/* JADX INFO: renamed from: tU, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7923tU implements InterfaceC2611Zc1 {
    public final /* synthetic */ C3875eM0 a;
    public final /* synthetic */ InterfaceC0139Bi0 b;
    public final /* synthetic */ C6775pA2 c;
    public final /* synthetic */ InterfaceC2247Vp1 d;
    public final /* synthetic */ GY e;
    public final /* synthetic */ int f;

    public C7923tU(C3875eM0 c3875eM0, InterfaceC0139Bi0 interfaceC0139Bi0, C6775pA2 c6775pA2, InterfaceC2247Vp1 interfaceC2247Vp1, GY gy, int i) {
        this.a = c3875eM0;
        this.b = interfaceC0139Bi0;
        this.c = c6775pA2;
        this.d = interfaceC2247Vp1;
        this.e = gy;
        this.f = i;
    }

    @Override // defpackage.InterfaceC2611Zc1
    public final int b(JC0 jc0, List list, int i) {
        C3875eM0 c3875eM0 = this.a;
        c3875eM0.a.a(jc0.getLayoutDirection());
        C8890x5 c8890x5 = c3875eM0.a.j;
        if (c8890x5 != null) {
            return Z93.d(c8890x5.i());
        }
        throw new IllegalStateException("layoutIntrinsics must be called first");
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0109  */
    /* JADX WARN: Code duplicated, block: B:52:0x011d  */
    /* JADX WARN: Code duplicated, block: B:54:0x0124  */
    /* JADX WARN: Code duplicated, block: B:59:0x0132  */
    /* JADX WARN: Code duplicated, block: B:62:0x013c  */
    /* JADX WARN: Code duplicated, block: B:66:0x0143  */
    /* JADX WARN: Code duplicated, block: B:68:0x0147  */
    /* JADX WARN: Code duplicated, block: B:71:0x0159  */
    /* JADX WARN: Code duplicated, block: B:73:0x0167  */
    /* JADX WARN: Code duplicated, block: B:74:0x0169  */
    /* JADX WARN: Code duplicated, block: B:76:0x016f  */
    /* JADX WARN: Code duplicated, block: B:77:0x0171  */
    /* JADX WARN: Code duplicated, block: B:81:0x017a  */
    /* JADX WARN: Code duplicated, block: B:97:0x0275  */
    /* JADX WARN: Code duplicated, block: B:99:0x027d  */
    @Override // defpackage.InterfaceC2611Zc1
    public final InterfaceC2877ad1 f(InterfaceC3145bd1 interfaceC3145bd1, List list, long j) {
        boolean z;
        HA2 ha2;
        int iK;
        int iMin;
        int i;
        int i2;
        C8890x5 c8890x5;
        int iH;
        int iMin2;
        int iMin3;
        int i3;
        int iC;
        GA2 ga2;
        C8890x5 c8890x6;
        C7923tU c7923tU;
        C3875eM0 c3875eM0;
        C3875eM0 c3875eM1 = this.a;
        AbstractC0133Bg2 abstractC0133Bg2B = E03.b();
        InterfaceC0139Bi0 interfaceC0139Bi0F = abstractC0133Bg2B != null ? abstractC0133Bg2B.f() : null;
        AbstractC0133Bg2 abstractC0133Bg2C = E03.c(abstractC0133Bg2B);
        try {
            HA2 ha2D = c3875eM1.d();
            E03.f(abstractC0133Bg2B, abstractC0133Bg2C, interfaceC0139Bi0F);
            GA2 ga3 = ha2D != null ? ha2D.a : null;
            C0729Gz2 c0729Gz2 = c3875eM1.a;
            EnumC8144uI0 layoutDirection = interfaceC3145bd1.getLayoutDirection();
            int i4 = c0729Gz2.f;
            boolean z2 = c0729Gz2.e;
            int i5 = c0729Gz2.c;
            if (ga3 != null) {
                C7994tj1 c7994tj1 = ga3.b;
                if (c7994tj1.a.d()) {
                    z = z2;
                    ha2 = ha2D;
                    c0729Gz2.a(layoutDirection);
                    iK = C5772lS.k(j);
                    iMin = Reader.READ_DONE;
                    i = ((!z || Ma3.m(i4, 2)) && C5772lS.e(j)) ? C5772lS.i(j) : Integer.MAX_VALUE;
                    if (z && Ma3.m(i4, 2)) {
                        i2 = 1;
                    } else {
                        i2 = i5;
                    }
                    if (iK != i) {
                        c8890x6 = c0729Gz2.j;
                        if (c8890x6 == null) {
                            throw new IllegalStateException("layoutIntrinsics must be called first");
                        }
                        i = AbstractC9316yf3.i(Z93.d(c8890x6.i()), iK, i);
                    }
                    c8890x5 = c0729Gz2.j;
                    if (c8890x5 == null) {
                        throw new IllegalStateException("layoutIntrinsics must be called first");
                    }
                    iH = C5772lS.h(j);
                    iMin2 = Math.min(0, 262142);
                    if (i == Integer.MAX_VALUE) {
                        iMin3 = Integer.MAX_VALUE;
                    } else {
                        iMin3 = Math.min(i, 262142);
                    }
                    if (iMin3 == Integer.MAX_VALUE) {
                        i3 = iMin2;
                    } else {
                        i3 = iMin3;
                    }
                    iC = AbstractC5848li3.c(i3);
                    if (iH != Integer.MAX_VALUE) {
                        iMin = Math.min(iC, iH);
                    }
                    C7994tj1 c7994tj2 = new C7994tj1(c8890x5, AbstractC5848li3.a(iMin2, iMin3, Math.min(iC, 0), iMin), i2, Ma3.m(i4, 2));
                    ga2 = new GA2(new FA2(c0729Gz2.a, c0729Gz2.b, c0729Gz2.i, c0729Gz2.c, c0729Gz2.e, c0729Gz2.f, c0729Gz2.g, layoutDirection, c0729Gz2.h, j), c7994tj2, AbstractC5848li3.e(j, Mf3.a(Z93.d(c7994tj2.d), Z93.d(c7994tj2.e))));
                } else {
                    FA2 fa2 = ga3.a;
                    if (AbstractC2894ag3.b(fa2.a, c0729Gz2.a) && fa2.b.d(c0729Gz2.b) && AbstractC2894ag3.b(fa2.c, c0729Gz2.i) && fa2.d == i5 && fa2.e == z2 && Ma3.m(fa2.f, i4) && AbstractC2894ag3.b(fa2.g, c0729Gz2.g) && fa2.h == layoutDirection && AbstractC2894ag3.b(fa2.i, c0729Gz2.h)) {
                        int iK2 = C5772lS.k(j);
                        z = z2;
                        long j2 = fa2.j;
                        if (iK2 == C5772lS.k(j2) && ((!z && !Ma3.m(i4, 2)) || (C5772lS.i(j) == C5772lS.i(j2) && C5772lS.h(j) == C5772lS.h(j2)))) {
                            c3875eM1 = c3875eM1;
                            ha2 = ha2D;
                            ga2 = new GA2(new FA2(fa2.a, c0729Gz2.b, fa2.c, fa2.d, fa2.e, fa2.f, fa2.g, fa2.h, fa2.i, j), c7994tj1, AbstractC5848li3.e(j, Mf3.a(Z93.d(c7994tj1.d), Z93.d(c7994tj1.e))));
                        }
                    } else {
                        z = z2;
                    }
                    ha2 = ha2D;
                    c0729Gz2.a(layoutDirection);
                    iK = C5772lS.k(j);
                    iMin = Reader.READ_DONE;
                    if (z) {
                    }
                    if (z) {
                        i2 = i5;
                    } else {
                        i2 = i5;
                    }
                    if (iK != i) {
                        c8890x6 = c0729Gz2.j;
                        if (c8890x6 == null) {
                            throw new IllegalStateException("layoutIntrinsics must be called first");
                        }
                        i = AbstractC9316yf3.i(Z93.d(c8890x6.i()), iK, i);
                    }
                    c8890x5 = c0729Gz2.j;
                    if (c8890x5 == null) {
                        throw new IllegalStateException("layoutIntrinsics must be called first");
                    }
                    iH = C5772lS.h(j);
                    iMin2 = Math.min(0, 262142);
                    if (i == Integer.MAX_VALUE) {
                        iMin3 = Integer.MAX_VALUE;
                    } else {
                        iMin3 = Math.min(i, 262142);
                    }
                    if (iMin3 == Integer.MAX_VALUE) {
                        i3 = iMin2;
                    } else {
                        i3 = iMin3;
                    }
                    iC = AbstractC5848li3.c(i3);
                    if (iH != Integer.MAX_VALUE) {
                        iMin = Math.min(iC, iH);
                    }
                    C7994tj1 c7994tj3 = new C7994tj1(c8890x5, AbstractC5848li3.a(iMin2, iMin3, Math.min(iC, 0), iMin), i2, Ma3.m(i4, 2));
                    ga2 = new GA2(new FA2(c0729Gz2.a, c0729Gz2.b, c0729Gz2.i, c0729Gz2.c, c0729Gz2.e, c0729Gz2.f, c0729Gz2.g, layoutDirection, c0729Gz2.h, j), c7994tj3, AbstractC5848li3.e(j, Mf3.a(Z93.d(c7994tj3.d), Z93.d(c7994tj3.e))));
                }
            } else {
                z = z2;
                ha2 = ha2D;
                c0729Gz2.a(layoutDirection);
                iK = C5772lS.k(j);
                iMin = Reader.READ_DONE;
                if (z) {
                }
                if (z) {
                    i2 = i5;
                } else {
                    i2 = i5;
                }
                if (iK != i) {
                    c8890x6 = c0729Gz2.j;
                    if (c8890x6 == null) {
                        throw new IllegalStateException("layoutIntrinsics must be called first");
                    }
                    i = AbstractC9316yf3.i(Z93.d(c8890x6.i()), iK, i);
                }
                c8890x5 = c0729Gz2.j;
                if (c8890x5 == null) {
                    throw new IllegalStateException("layoutIntrinsics must be called first");
                }
                iH = C5772lS.h(j);
                iMin2 = Math.min(0, 262142);
                if (i == Integer.MAX_VALUE) {
                    iMin3 = Integer.MAX_VALUE;
                } else {
                    iMin3 = Math.min(i, 262142);
                }
                if (iMin3 == Integer.MAX_VALUE) {
                    i3 = iMin2;
                } else {
                    i3 = iMin3;
                }
                iC = AbstractC5848li3.c(i3);
                if (iH != Integer.MAX_VALUE) {
                    iMin = Math.min(iC, iH);
                }
                C7994tj1 c7994tj4 = new C7994tj1(c8890x5, AbstractC5848li3.a(iMin2, iMin3, Math.min(iC, 0), iMin), i2, Ma3.m(i4, 2));
                ga2 = new GA2(new FA2(c0729Gz2.a, c0729Gz2.b, c0729Gz2.i, c0729Gz2.c, c0729Gz2.e, c0729Gz2.f, c0729Gz2.g, layoutDirection, c0729Gz2.h, j), c7994tj4, AbstractC5848li3.e(j, Mf3.a(Z93.d(c7994tj4.d), Z93.d(c7994tj4.e))));
            }
            long j3 = ga2.c;
            Integer numValueOf = Integer.valueOf((int) (j3 >> 32));
            Integer numValueOf2 = Integer.valueOf((int) (j3 & 4294967295L));
            int iIntValue = numValueOf.intValue();
            int iIntValue2 = numValueOf2.intValue();
            if (AbstractC2894ag3.b(ga3, ga2)) {
                c7923tU = this;
                c3875eM0 = c3875eM1;
            } else {
                HA2 ha3 = ha2;
                HA2 ha4 = new HA2(ga2, ha3 != null ? ha3.c : null);
                c3875eM0 = c3875eM1;
                c3875eM0.i.setValue(ha4);
                c3875eM0.p = false;
                c7923tU = this;
                c7923tU.b.k(ga2);
                AbstractC7404rY0.i(c3875eM0, c7923tU.c, c7923tU.d);
            }
            c3875eM0.g.setValue(new K10(c7923tU.e.z0(c7923tU.f == 1 ? Z93.d(ga2.b.b(0)) : 0)));
            return interfaceC3145bd1.q(iIntValue, iIntValue2, PU0.g(new C5911ly1(AbstractC2751a9.a, Integer.valueOf(Math.round(ga2.d))), new C5911ly1(AbstractC2751a9.b, Integer.valueOf(Math.round(ga2.e)))), WR.a0);
        } catch (Throwable th) {
            E03.f(abstractC0133Bg2B, abstractC0133Bg2C, interfaceC0139Bi0F);
            throw th;
        }
    }
}
