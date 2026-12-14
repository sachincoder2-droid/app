package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.Map;

/* JADX INFO: renamed from: fi3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4242fi3 {
    public static C6986pz0 a;

    /* JADX WARN: Code duplicated, block: B:15:0x0045  */
    /* JADX WARN: Code duplicated, block: B:18:0x0057  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:50:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void a(JM1 jm1, InterfaceC0555Fi0 interfaceC0555Fi0, C7639sQ c7639sQ, int i) {
        AB1 c9457zB1;
        boolean z;
        AB1 ab1;
        BO1 bo1V;
        AB1 ab2;
        C9457zB1 c9457zB2;
        C5062in c5062inU;
        AB1 c9457zB3;
        c7639sQ.d0(-1350970552);
        AB1 ab1N = c7639sQ.n();
        c7639sQ.Y(201, AbstractC5255jW2.b);
        Object objQ = c7639sQ.Q();
        RJ2 rj2 = AbstractC2894ag3.b(objQ, C6300nQ.a) ? null : (RJ2) objQ;
        GM1 gm1 = jm1.a;
        Object objC = gm1.c(jm1, rj2);
        boolean z2 = !objC.equals(rj2);
        if (z2) {
            c7639sQ.l0(objC);
        }
        if (!c7639sQ.O) {
            C2404Xc2 c2404Xc2 = c7639sQ.F;
            AB1 ab3 = (AB1) c2404Xc2.b(c2404Xc2.g, c2404Xc2.b);
            if ((!c7639sQ.F() || z2) && (jm1.f || !((C9457zB1) ab1N).containsKey(gm1))) {
                C9457zB1 c9457zB4 = (C9457zB1) ab1N;
                c9457zB4.getClass();
                C5062in c5062inU2 = c9457zB4.O.u(gm1, gm1.hashCode(), 0, objC);
                c9457zB1 = c9457zB4;
                if (c5062inU2 != null) {
                    c9457zB1 = new C9457zB1((C6795pF2) c5062inU2.b, c9457zB4.P + c5062inU2.a);
                }
            } else {
                c9457zB1 = ab3;
            }
            ab2 = c9457zB1;
            if (c7639sQ.x || ab3 != c9457zB1) {
                z = true;
                ab1 = c9457zB1;
            }
            if (z && !c7639sQ.O) {
                c7639sQ.O(ab1);
            }
            boolean z3 = c7639sQ.v;
            C0251Ck0 c0251Ck0 = c7639sQ.w;
            c0251Ck0.b(z3 ? 1 : 0);
            c7639sQ.v = z;
            c7639sQ.J = ab1;
            c7639sQ.W(AbstractC5255jW2.c, 202, 0, ab1);
            interfaceC0555Fi0.j(c7639sQ, Integer.valueOf((i >> 3) & 14));
            c7639sQ.r(false);
            c7639sQ.r(false);
            c7639sQ.v = c0251Ck0.a() != 0;
            c7639sQ.J = null;
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C8602w1(jm1, interfaceC0555Fi0, i, 14);
            }
        }
        if (jm1.f) {
            c9457zB2 = (C9457zB1) ab1N;
            c9457zB2.getClass();
            c5062inU = c9457zB2.O.u(gm1, gm1.hashCode(), 0, objC);
            c9457zB3 = c9457zB2;
            if (c5062inU != null) {
                c9457zB3 = new C9457zB1((C6795pF2) c5062inU.b, c9457zB2.P + c5062inU.a);
            }
        } else {
            boolean zContainsKey = ((C9457zB1) ab1N).containsKey(gm1);
            c9457zB3 = ab1N;
            if (!zContainsKey) {
                c9457zB2 = (C9457zB1) ab1N;
                c9457zB2.getClass();
                c5062inU = c9457zB2.O.u(gm1, gm1.hashCode(), 0, objC);
                c9457zB3 = c9457zB2;
                if (c5062inU != null) {
                    c9457zB3 = new C9457zB1((C6795pF2) c5062inU.b, c9457zB2.P + c5062inU.a);
                }
            }
        }
        c7639sQ.I = true;
        ab2 = c9457zB3;
        z = false;
        ab1 = ab2;
        if (z) {
            c7639sQ.O(ab1);
        }
        boolean z4 = c7639sQ.v;
        C0251Ck0 c0251Ck1 = c7639sQ.w;
        c0251Ck1.b(z4 ? 1 : 0);
        c7639sQ.v = z;
        c7639sQ.J = ab1;
        c7639sQ.W(AbstractC5255jW2.c, 202, 0, ab1);
        interfaceC0555Fi0.j(c7639sQ, Integer.valueOf((i >> 3) & 14));
        c7639sQ.r(false);
        c7639sQ.r(false);
        c7639sQ.v = c0251Ck1.a() != 0;
        c7639sQ.J = null;
        bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C8602w1(jm1, interfaceC0555Fi0, i, 14);
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x009d  */
    /* JADX WARN: Code duplicated, block: B:29:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:31:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void b(JM1[] jm1Arr, InterfaceC0555Fi0 interfaceC0555Fi0, C7639sQ c7639sQ, int i) {
        AB1 ab1K0;
        boolean z;
        BO1 bo1V;
        c7639sQ.d0(-1390796515);
        AB1 ab1N = c7639sQ.n();
        c7639sQ.Y(201, AbstractC5255jW2.b);
        if (c7639sQ.O) {
            ab1K0 = c7639sQ.k0(ab1N, AbstractC4510gi3.q(jm1Arr, ab1N, C9457zB1.R));
            c7639sQ.I = true;
        } else {
            C2404Xc2 c2404Xc2 = c7639sQ.F;
            AB1 ab1 = (AB1) c2404Xc2.g(c2404Xc2.g, 0);
            C2404Xc2 c2404Xc3 = c7639sQ.F;
            AB1 ab2 = (AB1) c2404Xc3.g(c2404Xc3.g, 1);
            C9457zB1 c9457zB1Q = AbstractC4510gi3.q(jm1Arr, ab1N, ab2);
            if (!c7639sQ.F() || c7639sQ.x || !ab2.equals(c9457zB1Q)) {
                ab1K0 = c7639sQ.k0(ab1N, c9457zB1Q);
                if (c7639sQ.x || !AbstractC2894ag3.b(ab1K0, ab1)) {
                    z = true;
                }
                if (z && !c7639sQ.O) {
                    c7639sQ.O(ab1K0);
                }
                boolean z2 = c7639sQ.v;
                C0251Ck0 c0251Ck0 = c7639sQ.w;
                c0251Ck0.b(z2 ? 1 : 0);
                c7639sQ.v = z;
                c7639sQ.J = ab1K0;
                c7639sQ.W(AbstractC5255jW2.c, 202, 0, ab1K0);
                interfaceC0555Fi0.j(c7639sQ, Integer.valueOf((i >> 3) & 14));
                c7639sQ.r(false);
                c7639sQ.r(false);
                c7639sQ.v = c0251Ck0.a() != 0;
                c7639sQ.J = null;
                bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C8602w1(jm1Arr, interfaceC0555Fi0, i, 13);
                }
            }
            c7639sQ.k = c7639sQ.F.l() + c7639sQ.k;
            ab1K0 = ab1;
        }
        z = false;
        if (z) {
            c7639sQ.O(ab1K0);
        }
        boolean z3 = c7639sQ.v;
        C0251Ck0 c0251Ck1 = c7639sQ.w;
        c0251Ck1.b(z3 ? 1 : 0);
        c7639sQ.v = z;
        c7639sQ.J = ab1K0;
        c7639sQ.W(AbstractC5255jW2.c, 202, 0, ab1K0);
        interfaceC0555Fi0.j(c7639sQ, Integer.valueOf((i >> 3) & 14));
        c7639sQ.r(false);
        c7639sQ.r(false);
        c7639sQ.v = c0251Ck1.a() != 0;
        c7639sQ.J = null;
        bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C8602w1(jm1Arr, interfaceC0555Fi0, i, 13);
        }
    }

    public static final void c(S72 s72, InterfaceC0035Ai0 interfaceC0035Ai0, MZ0 mz0, MZ0 mz1, InterfaceC0035Ai0 interfaceC0035Ai1, MZ0 mz2, MZ0 mz3, MZ0 mz4, MZ0 mz5, MZ0 mz6, C5533kZ0 c5533kZ0, InterfaceC0035Ai0 interfaceC0035Ai2, InterfaceC0035Ai0 interfaceC0035Ai3, MZ0 mz7, MZ0 mz8, MZ0 mz9, InterfaceC0035Ai0 interfaceC0035Ai4, C7639sQ c7639sQ, int i, int i2) {
        c7639sQ.d0(-1939479988);
        if ((i & 112) == 0) {
            c7639sQ.i(interfaceC0035Ai0);
        }
        if ((i & 896) == 0) {
            c7639sQ.i(mz0);
        }
        if ((i & 7168) == 0) {
            c7639sQ.i(mz1);
        }
        if ((i & 57344) == 0) {
            c7639sQ.i(interfaceC0035Ai1);
        }
        if ((i & 458752) == 0) {
            c7639sQ.i(mz2);
        }
        if ((i & 3670016) == 0) {
            c7639sQ.i(mz3);
        }
        if ((29360128 & i) == 0) {
            c7639sQ.i(mz4);
        }
        if ((234881024 & i) == 0) {
            c7639sQ.i(mz5);
        }
        if ((1879048192 & i) == 0) {
            c7639sQ.i(mz6);
        }
        if ((i2 & 14) == 0) {
            c7639sQ.i(c5533kZ0);
        }
        if ((i2 & 112) == 0) {
            c7639sQ.i(interfaceC0035Ai2);
        }
        if ((i2 & 896) == 0) {
            c7639sQ.i(interfaceC0035Ai3);
        }
        if ((i2 & 7168) == 0) {
            c7639sQ.i(mz7);
        }
        if ((57344 & i2) == 0) {
            c7639sQ.i(mz8);
        }
        if ((i2 & 458752) == 0) {
            c7639sQ.i(mz9);
        }
        if ((i2 & 3670016) == 0) {
            c7639sQ.i(interfaceC0035Ai4);
        }
        Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
        c7639sQ.b0(-2118836238);
        Object objQ = c7639sQ.Q();
        if (objQ == C6300nQ.a) {
            objQ = C8179uR.c.I(context);
            c7639sQ.l0(objQ);
        }
        c7639sQ.r(false);
        A03.i(null, false, 0.0f, 0.0f, null, ZF2.m(-2095502314, c7639sQ, new U72(interfaceC0035Ai0, mz0, mz1, interfaceC0035Ai3, interfaceC0035Ai1, mz3, mz2, mz4, mz5, mz7, ((Map) I2.f(((C8179uR) objQ).a.d, c7639sQ).getValue()).size(), mz6, interfaceC0035Ai4, mz8, mz9, c5533kZ0, interfaceC0035Ai2)), c7639sQ, 196608, 31);
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new V72(s72, interfaceC0035Ai0, mz0, mz1, interfaceC0035Ai1, mz2, mz3, mz4, mz5, mz6, c5533kZ0, interfaceC0035Ai2, interfaceC0035Ai3, mz7, mz8, mz9, interfaceC0035Ai4, i, i2);
        }
    }

    public static EQ d(InterfaceC0035Ai0 interfaceC0035Ai0) {
        return new EQ(interfaceC0035Ai0, H53.Y);
    }

    public static final C7204qm2 e(InterfaceC0035Ai0 interfaceC0035Ai0) {
        return new C7204qm2(interfaceC0035Ai0);
    }
}
