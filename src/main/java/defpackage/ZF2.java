package defpackage;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ZF2 {
    public static final Object a = new Object();
    public static C6986pz0 b;

    public static Collection a(Object obj) {
        if ((obj instanceof TE0) && !(obj instanceof UE0)) {
            o(obj, "kotlin.collections.MutableCollection");
            throw null;
        }
        try {
            return (Collection) obj;
        } catch (ClassCastException e) {
            AbstractC2894ag3.e(e, ZF2.class.getName());
            throw e;
        }
    }

    public static List b(Object obj) {
        if ((obj instanceof TE0) && !(obj instanceof VE0)) {
            o(obj, "kotlin.collections.MutableList");
            throw null;
        }
        try {
            return (List) obj;
        } catch (ClassCastException e) {
            AbstractC2894ag3.e(e, ZF2.class.getName());
            throw e;
        }
    }

    public static Map c(Object obj) {
        if ((obj instanceof TE0) && !(obj instanceof XE0)) {
            o(obj, "kotlin.collections.MutableMap");
            throw null;
        }
        try {
            return (Map) obj;
        } catch (ClassCastException e) {
            AbstractC2894ag3.e(e, ZF2.class.getName());
            throw e;
        }
    }

    public static void d(int i, Object obj) {
        if (obj == null || i(i, obj)) {
            return;
        }
        o(obj, "kotlin.jvm.functions.Function" + i);
        throw null;
    }

    public static final int e(int i, int i2) {
        return i << (((i2 % 10) * 3) + 1);
    }

    public static final JN f(int i, C7639sQ c7639sQ, HH0 hh0) {
        JN jn;
        c7639sQ.Z(Integer.rotateLeft(i, 1), a);
        Object objQ = c7639sQ.Q();
        if (objQ == C6300nQ.a) {
            jn = new JN(hh0, true, i);
            c7639sQ.l0(jn);
        } else {
            jn = (JN) objQ;
            jn.m(hh0);
        }
        c7639sQ.r(false);
        return jn;
    }

    public static final float g(float f) {
        float fIntBitsToFloat = Float.intBitsToFloat(((int) ((((long) Float.floatToRawIntBits(f)) & 8589934591L) / ((long) 3))) + 709952852);
        float f2 = fIntBitsToFloat - ((fIntBitsToFloat - (f / (fIntBitsToFloat * fIntBitsToFloat))) * 0.33333334f);
        return f2 - ((f2 - (f / (f2 * f2))) * 0.33333334f);
    }

    public static final PU h(PU pu, PU pu2, boolean z) {
        Boolean bool = Boolean.FALSE;
        MP mp = MP.l0;
        boolean zBooleanValue = ((Boolean) pu.C(bool, mp)).booleanValue();
        boolean zBooleanValue2 = ((Boolean) pu2.C(bool, mp)).booleanValue();
        if (!zBooleanValue && !zBooleanValue2) {
            return pu.H(pu2);
        }
        O50 o50 = O50.O;
        PU pu3 = (PU) pu.C(o50, new QL2(2, 12));
        Object objC = pu2;
        if (zBooleanValue2) {
            objC = pu2.C(o50, MP.k0);
        }
        return pu3.H((PU) objC);
    }

    public static boolean i(int i, Object obj) {
        int iB;
        if (!(obj instanceof InterfaceC0347Di0)) {
            return false;
        }
        if (obj instanceof InterfaceC1282Mi0) {
            iB = ((InterfaceC1282Mi0) obj).b();
        } else if (obj instanceof InterfaceC0035Ai0) {
            iB = 0;
        } else if (obj instanceof InterfaceC0139Bi0) {
            iB = 1;
        } else if (obj instanceof InterfaceC0555Fi0) {
            iB = 2;
        } else if (obj instanceof InterfaceC0659Gi0) {
            iB = 3;
        } else if (obj instanceof InterfaceC0763Hi0) {
            iB = 4;
        } else {
            boolean z = obj instanceof JN;
            if (z) {
                iB = 5;
            } else if (obj instanceof InterfaceC0867Ii0) {
                iB = 6;
            } else if (obj instanceof InterfaceC0971Ji0) {
                iB = 7;
            } else if (z) {
                iB = 8;
            } else if (z) {
                iB = 9;
            } else if (z) {
                iB = 10;
            } else if (z) {
                iB = 11;
            } else if (z) {
                iB = 13;
            } else if (z) {
                iB = 14;
            } else if (z) {
                iB = 15;
            } else if (z) {
                iB = 16;
            } else if (z) {
                iB = 17;
            } else if (z) {
                iB = 18;
            } else if (z) {
                iB = 19;
            } else if (z) {
                iB = 20;
            } else {
                iB = z ? 21 : -1;
            }
        }
        return iB == i;
    }

    public static final float j(float f, float f2, float f3) {
        return (f3 * f2) + ((1 - f3) * f);
    }

    public static final int k(float f, int i, int i2) {
        return i + ((int) Math.round(((double) (i2 - i)) * ((double) f)));
    }

    public static final PU l(WU wu, PU pu) {
        PU puH = h(wu.i(), pu, true);
        AX ax = AbstractC5651l00.a;
        return (puH == ax || puH.N(Ki3.S) != null) ? puH : puH.H(ax);
    }

    public static final JN m(int i, C7639sQ c7639sQ, HH0 hh0) {
        Object objQ = c7639sQ.Q();
        if (objQ == C6300nQ.a) {
            objQ = new JN(hh0, true, i);
            c7639sQ.l0(objQ);
        }
        JN jn = (JN) objQ;
        jn.m(hh0);
        return jn;
    }

    public static final boolean n(BO1 bo1, BO1 bo2) {
        return bo1 == null || ((bo1 instanceof BO1) && (!bo1.a() || bo1.equals(bo2) || AbstractC2894ag3.b(bo1.c, bo2.c)));
    }

    public static void o(Object obj, String str) {
        ClassCastException classCastException = new ClassCastException(NK.g(obj == null ? "null" : obj.getClass().getName(), " cannot be cast to ", str));
        AbstractC2894ag3.e(classCastException, ZF2.class.getName());
        throw classCastException;
    }

    public static final NG2 p(InterfaceC4174fU interfaceC4174fU, PU pu, Object obj) {
        NG2 ng2 = null;
        if (!(interfaceC4174fU instanceof YU)) {
            return null;
        }
        if (pu.N(OG2.O) != null) {
            YU yuE = (YU) interfaceC4174fU;
            while (!(yuE instanceof C4581h00) && (yuE = yuE.e()) != null) {
                if (yuE instanceof NG2) {
                    ng2 = (NG2) yuE;
                    break;
                }
            }
            if (ng2 != null) {
                ng2.z0(pu, obj);
            }
        }
        return ng2;
    }
}
