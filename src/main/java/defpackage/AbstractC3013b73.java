package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: b73, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3013b73 {
    public static final C5328jm2 a = new C5328jm2();

    public static final Object a(float f, float f2, float f3, InterfaceC9302yd interfaceC9302yd, InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC4174fU interfaceC4174fU) {
        UF2 uf2 = VJ2.a;
        Float f4 = new Float(f);
        Float f5 = new Float(f2);
        C0014Ad c0014Ad = new C0014Ad(new Float(f3).floatValue());
        Object objB = b(new C9570zd(uf2, f4, c0014Ad, 56), new C1856Rv2(interfaceC9302yd, uf2, f4, f5, c0014Ad), Long.MIN_VALUE, new C5891lt1(interfaceC0555Fi0), interfaceC4174fU);
        XU xu = XU.O;
        UG2 ug2 = UG2.a;
        if (objB != xu) {
            objB = ug2;
        }
        return objB == xu ? objB : ug2;
    }

    /* JADX WARN: Code duplicated, block: B:57:0x0175  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v1, types: [lQ1] */
    /* JADX WARN: Type inference failed for: r19v1, types: [zd] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15, types: [lQ1] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [lQ1] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [zd] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2, types: [zd] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    public static final Object b(C9570zd c9570zd, InterfaceC8230ud interfaceC8230ud, long j, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC4174fU interfaceC4174fU) {
        C1832Rp2 c1832Rp2;
        ?? r4;
        ?? r9;
        ?? r2;
        C9034xd c9034xd;
        C9034xd c9034xd2;
        InterfaceC0139Bi0 interfaceC0139Bi1;
        Object objK0;
        C5766lQ1 c5766lQ1;
        Object objK1;
        C9570zd c9570zd2 = c9570zd;
        InterfaceC8230ud interfaceC8230ud2 = interfaceC8230ud;
        if (interfaceC4174fU instanceof C1832Rp2) {
            c1832Rp2 = (C1832Rp2) interfaceC4174fU;
            int i = c1832Rp2.W;
            r4 = -2147483648;
            if ((i & Integer.MIN_VALUE) != 0) {
                c1832Rp2.W = i - Integer.MIN_VALUE;
            } else {
                c1832Rp2 = new C1832Rp2(interfaceC4174fU);
            }
        } else {
            c1832Rp2 = new C1832Rp2(interfaceC4174fU);
        }
        C1832Rp2 c1832Rp3 = c1832Rp2;
        Object obj = c1832Rp3.V;
        XU xu = XU.O;
        ?? r3 = c1832Rp3.W;
        H53 h53 = H53.T;
        try {
            if (r3 == 0) {
                Gg3.i(obj);
                Object objB = interfaceC8230ud2.b(0L);
                AbstractC0430Ed abstractC0430EdF = interfaceC8230ud2.f(0L);
                C5766lQ1 c5766lQ2 = new C5766lQ1();
                PU pu = c1832Rp3.P;
                if (j == Long.MIN_VALUE) {
                    try {
                        C2040Tp2 c2040Tp2 = new C2040Tp2(c5766lQ2, objB, interfaceC8230ud, abstractC0430EdF, c9570zd, g(pu), interfaceC0139Bi0);
                        c1832Rp3.R = c9570zd2;
                        c1832Rp3.S = interfaceC8230ud2;
                        interfaceC0139Bi1 = interfaceC0139Bi0;
                        c1832Rp3.T = interfaceC0139Bi1;
                        c1832Rp3.U = c5766lQ2;
                        c1832Rp3.W = 1;
                        if (interfaceC8230ud.a()) {
                            AbstractC0707Gu0.n(c1832Rp3.h().N(h53));
                            objK0 = X53.a(c1832Rp3.h()).k0(c2040Tp2, c1832Rp3);
                        } else {
                            objK0 = X53.a(pu).k0(new C2265Vu(16, c2040Tp2), c1832Rp3);
                        }
                        if (objK0 == xu) {
                            return xu;
                        }
                        r4 = c9570zd2;
                        r3 = c5766lQ2;
                    } catch (CancellationException e) {
                        e = e;
                        r2 = c5766lQ2;
                        r9 = c9570zd2;
                        c9034xd = (C9034xd) r2.O;
                        if (c9034xd != null) {
                            c9034xd.i.setValue(Boolean.FALSE);
                        }
                        c9034xd2 = (C9034xd) r2.O;
                        if (c9034xd2 != null && c9034xd2.g == r9.R) {
                            r9.T = false;
                        }
                        throw e;
                    }
                } else {
                    interfaceC0139Bi1 = interfaceC0139Bi0;
                    try {
                        c5766lQ1 = c5766lQ2;
                        try {
                            C9034xd c9034xd3 = new C9034xd(objB, interfaceC8230ud.d(), abstractC0430EdF, j, interfaceC8230ud.e(), j, new C1936Sp2(1, c9570zd2));
                            f(c9034xd3, j, g(pu), interfaceC8230ud, c9570zd, interfaceC0139Bi0);
                            c5766lQ1.O = c9034xd3;
                            r4 = c9570zd2;
                            r3 = c5766lQ1;
                        } catch (CancellationException e2) {
                            e = e2;
                            r2 = c5766lQ1;
                            r9 = c9570zd2;
                            c9034xd = (C9034xd) r2.O;
                            if (c9034xd != null) {
                                c9034xd.i.setValue(Boolean.FALSE);
                            }
                            c9034xd2 = (C9034xd) r2.O;
                            if (c9034xd2 != null) {
                                r9.T = false;
                            }
                            throw e;
                        }
                    } catch (CancellationException e3) {
                        e = e3;
                        c5766lQ1 = c5766lQ2;
                    }
                }
            } else if (r3 == 1) {
                C5766lQ1 c5766lQ3 = c1832Rp3.U;
                InterfaceC0139Bi0 interfaceC0139Bi2 = c1832Rp3.T;
                InterfaceC8230ud interfaceC8230ud3 = c1832Rp3.S;
                C9570zd c9570zd3 = c1832Rp3.R;
                Gg3.i(obj);
                interfaceC0139Bi1 = interfaceC0139Bi2;
                interfaceC8230ud2 = interfaceC8230ud3;
                r3 = c5766lQ3;
                r4 = c9570zd3;
            } else {
                if (r3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C5766lQ1 c5766lQ4 = c1832Rp3.U;
                InterfaceC0139Bi0 interfaceC0139Bi3 = c1832Rp3.T;
                InterfaceC8230ud interfaceC8230ud4 = c1832Rp3.S;
                C9570zd c9570zd4 = c1832Rp3.R;
                Gg3.i(obj);
                interfaceC0139Bi1 = interfaceC0139Bi3;
                interfaceC8230ud2 = interfaceC8230ud4;
                r3 = c5766lQ4;
                r4 = c9570zd4;
            }
            do {
                PU pu2 = c1832Rp3.P;
                if (!((Boolean) ((C9034xd) r3.O).i.getValue()).booleanValue()) {
                    return UG2.a;
                }
                C2144Up2 c2144Up2 = new C2144Up2(r3, g(pu2), interfaceC8230ud2, r4, interfaceC0139Bi1);
                c1832Rp3.R = r4;
                c1832Rp3.S = interfaceC8230ud2;
                c1832Rp3.T = interfaceC0139Bi1;
                c1832Rp3.U = r3;
                c1832Rp3.W = 2;
                if (interfaceC8230ud2.a()) {
                    AbstractC0707Gu0.n(c1832Rp3.h().N(h53));
                    objK1 = X53.a(c1832Rp3.h()).k0(c2144Up2, c1832Rp3);
                } else {
                    objK1 = X53.a(pu2).k0(new C2265Vu(16, c2144Up2), c1832Rp3);
                }
            } while (objK1 != xu);
            return xu;
        } catch (CancellationException e4) {
            e = e4;
            r9 = r4;
            r2 = r3;
        }
    }

    public static /* synthetic */ Object c(float f, float f2, InterfaceC9302yd interfaceC9302yd, InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC4174fU interfaceC4174fU, int i) {
        if ((i & 8) != 0) {
            interfaceC9302yd = Ea3.f(0.0f, 0.0f, null, 7);
        }
        return a(f, f2, 0.0f, interfaceC9302yd, interfaceC0555Fi0, interfaceC4174fU);
    }

    public static Object d(C9570zd c9570zd, Float f, C0149Bk2 c0149Bk2, boolean z, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC4174fU interfaceC4174fU, int i) {
        if ((i & 2) != 0) {
            c0149Bk2 = Ea3.f(0.0f, 0.0f, null, 7);
        }
        C0149Bk2 c0149Bk3 = c0149Bk2;
        if ((i & 8) != 0) {
            interfaceC0139Bi0 = C2248Vp2.Q;
        }
        Object objB = b(c9570zd, new C1856Rv2(c0149Bk3, c9570zd.O, c9570zd.P.getValue(), f, c9570zd.Q), z ? c9570zd.R : Long.MIN_VALUE, interfaceC0139Bi0, interfaceC4174fU);
        return objB == XU.O ? objB : UG2.a;
    }

    public static List e(List list, C8479vZ c8479vZ) {
        D70 d70 = D70.U;
        D70 d71 = c8479vZ.a;
        if (d71 == d70 || d71 == D70.V) {
            Iterator it = list.iterator();
            int i = 0;
            int i2 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i2 = -1;
                    break;
                }
                D70 d72 = ((C8479vZ) it.next()).a;
                if (d72 == D70.U || d72 == D70.V) {
                    break;
                }
                i2++;
            }
            if (i2 >= 0) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    int i3 = i + 1;
                    if (i < 0) {
                        AbstractC6820pM.q();
                        throw null;
                    }
                    if (i != i2) {
                        arrayList.add(obj);
                    }
                    i = i3;
                }
                return arrayList;
            }
        }
        return list.size() < 3 ? AbstractC6552oM.d0(c8479vZ, list) : list;
    }

    public static final void f(C9034xd c9034xd, long j, float f, InterfaceC8230ud interfaceC8230ud, C9570zd c9570zd, InterfaceC0139Bi0 interfaceC0139Bi0) {
        long jC = f == 0.0f ? interfaceC8230ud.c() : (long) ((j - c9034xd.c) / f);
        c9034xd.g = j;
        c9034xd.e.setValue(interfaceC8230ud.b(jC));
        c9034xd.f = interfaceC8230ud.f(jC);
        if (interfaceC8230ud.g(jC)) {
            c9034xd.h = c9034xd.g;
            c9034xd.i.setValue(Boolean.FALSE);
        }
        i(c9034xd, c9570zd);
        interfaceC0139Bi0.k(c9034xd);
    }

    public static final float g(PU pu) {
        InterfaceC7721si1 interfaceC7721si1 = (InterfaceC7721si1) pu.N(C1799Rh1.Y);
        float fG0 = interfaceC7721si1 != null ? interfaceC7721si1.g0() : 1.0f;
        if (fG0 >= 0.0f) {
            return fG0;
        }
        throw new IllegalStateException("negative scale factor");
    }

    public static final C4793hm1 h(InterfaceC0139Bi0 interfaceC0139Bi0) {
        C5060im1 c5060im1 = new C5060im1();
        interfaceC0139Bi0.k(c5060im1);
        boolean z = c5060im1.b;
        C4525gm1 c4525gm1 = c5060im1.a;
        c4525gm1.getClass();
        c4525gm1.getClass();
        String str = c5060im1.d;
        if (str != null) {
            boolean z2 = c5060im1.e;
            boolean z3 = c5060im1.f;
            c4525gm1.b = str;
            c4525gm1.a = -1;
            c4525gm1.c = z2;
            c4525gm1.d = z3;
        } else {
            int i = c5060im1.c;
            boolean z4 = c5060im1.e;
            boolean z5 = c5060im1.f;
            c4525gm1.a = i;
            c4525gm1.b = null;
            c4525gm1.c = z4;
            c4525gm1.d = z5;
        }
        String str2 = c4525gm1.b;
        if (str2 == null) {
            return new C4793hm1(z, false, c4525gm1.a, c4525gm1.c, c4525gm1.d, c4525gm1.e, c4525gm1.f, c4525gm1.g, c4525gm1.h);
        }
        boolean z6 = c4525gm1.c;
        boolean z7 = c4525gm1.d;
        int i2 = c4525gm1.e;
        int i3 = c4525gm1.f;
        int i4 = c4525gm1.g;
        int i5 = c4525gm1.h;
        int i6 = AbstractC2439Xl1.W;
        C4793hm1 c4793hm1 = new C4793hm1(z, false, I63.c(str2).hashCode(), z6, z7, i2, i3, i4, i5);
        c4793hm1.j = str2;
        return c4793hm1;
    }

    public static final void i(C9034xd c9034xd, C9570zd c9570zd) {
        c9570zd.P.setValue(c9034xd.e.getValue());
        AbstractC0430Ed abstractC0430Ed = c9570zd.Q;
        AbstractC0430Ed abstractC0430Ed2 = c9034xd.f;
        int iB = abstractC0430Ed.b();
        for (int i = 0; i < iB; i++) {
            abstractC0430Ed.e(abstractC0430Ed2.a(i), i);
        }
        c9570zd.S = c9034xd.h;
        c9570zd.R = c9034xd.g;
        c9570zd.T = ((Boolean) c9034xd.i.getValue()).booleanValue();
    }
}
