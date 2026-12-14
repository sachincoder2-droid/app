package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class HI0 implements InterfaceC2820aQ, InterfaceC2483Xw1, InterfaceC5228jQ {
    public static final KW1 x0 = new KW1("Undefined intrinsics block and it is required", 1);
    public static final EI0 y0 = new EI0();
    public static final C6876pa z0 = new C6876pa(4);
    public final boolean O;
    public int P;
    public HI0 Q;
    public int R;
    public final AW2 S;
    public C8266uk1 T;
    public boolean U;
    public HI0 V;
    public InterfaceC1443Nw1 W;
    public AbstractC1465Oc X;
    public int Y;
    public boolean Z;
    public C5137j42 a0;
    public final C8266uk1 b0;
    public boolean c0;
    public InterfaceC2611Zc1 d0;
    public AW2 e0;
    public GY f0;
    public EnumC8144uI0 g0;
    public JL2 h0;
    public AQ i0;
    public boolean j0;
    public final C8711wQ k0;
    public final OI0 l0;
    public XI0 m0;
    public AbstractC0472En1 n0;
    public boolean o0;
    public InterfaceC3170bi1 p0;
    public InterfaceC3170bi1 q0;
    public InterfaceC0139Bi0 r0;
    public InterfaceC0139Bi0 s0;
    public boolean t0;
    public boolean u0;
    public int v0;
    public int w0;

    public HI0(int i, int i2, boolean z) {
        this((i & 1) != 0 ? false : z, AbstractC5673l42.a.addAndGet(1));
    }

    public static boolean N(HI0 hi0) {
        NI0 ni0 = hi0.l0.r;
        return hi0.M(ni0.W ? new C5772lS(ni0.R) : null);
    }

    public static void S(HI0 hi0, boolean z, int i) {
        HI0 hi0S;
        if ((i & 1) != 0) {
            z = false;
        }
        boolean z2 = (i & 2) != 0;
        boolean z3 = (i & 4) != 0;
        if (hi0.Q == null) {
            Cf3.d("Lookahead measure cannot be requested on a node that is not a part of theLookaheadScope");
            throw null;
        }
        InterfaceC1443Nw1 interfaceC1443Nw1 = hi0.W;
        if (interfaceC1443Nw1 == null || hi0.Z || hi0.O) {
            return;
        }
        ((C6608oa) interfaceC1443Nw1).v(hi0, true, z, z2);
        if (z3) {
            OI0 oi0 = hi0.l0.s.m0;
            HI0 hi0S2 = oi0.a.s();
            int i2 = oi0.a.v0;
            if (hi0S2 == null || i2 == 3) {
                return;
            }
            while (hi0S2.v0 == i2 && (hi0S = hi0S2.s()) != null) {
                hi0S2 = hi0S;
            }
            int iC = AbstractC0094Ax.C(i2);
            if (iC == 0) {
                if (hi0S2.Q != null) {
                    S(hi0S2, z, 6);
                    return;
                } else {
                    U(hi0S2, z, 6);
                    return;
                }
            }
            if (iC != 1) {
                throw new IllegalStateException("Intrinsics isn't used by the parent".toString());
            }
            if (hi0S2.Q != null) {
                hi0S2.R(z);
            } else {
                hi0S2.T(z);
            }
        }
    }

    public static void U(HI0 hi0, boolean z, int i) {
        InterfaceC1443Nw1 interfaceC1443Nw1;
        HI0 hi0S;
        if ((i & 1) != 0) {
            z = false;
        }
        boolean z2 = (i & 2) != 0;
        boolean z3 = (i & 4) != 0;
        if (hi0.Z || hi0.O || (interfaceC1443Nw1 = hi0.W) == null) {
            return;
        }
        ((C6608oa) interfaceC1443Nw1).v(hi0, false, z, z2);
        if (z3) {
            OI0 oi0 = hi0.l0.r.v0;
            HI0 hi0S2 = oi0.a.s();
            int i2 = oi0.a.v0;
            if (hi0S2 == null || i2 == 3) {
                return;
            }
            while (hi0S2.v0 == i2 && (hi0S = hi0S2.s()) != null) {
                hi0S2 = hi0S;
            }
            int iC = AbstractC0094Ax.C(i2);
            if (iC == 0) {
                U(hi0S2, z, 6);
            } else {
                if (iC != 1) {
                    throw new IllegalStateException("Intrinsics isn't used by the parent".toString());
                }
                hi0S2.T(z);
            }
        }
    }

    public static void V(HI0 hi0) {
        int i = GI0.a[AbstractC0094Ax.C(hi0.l0.c)];
        OI0 oi0 = hi0.l0;
        if (i != 1) {
            throw new IllegalStateException("Unexpected state ".concat(AbstractC0707Gu0.t(oi0.c)));
        }
        if (oi0.g) {
            S(hi0, true, 6);
            return;
        }
        if (oi0.h) {
            hi0.R(true);
        }
        if (oi0.d) {
            U(hi0, true, 6);
        } else if (oi0.e) {
            hi0.T(true);
        }
    }

    public final void A() {
        if (this.Q != null) {
            S(this, false, 7);
        } else {
            U(this, false, 7);
        }
    }

    public final void B() {
        this.a0 = null;
        ((C6608oa) KI0.a(this)).y();
    }

    public final void C() {
        HI0 hi0;
        if (this.R > 0) {
            this.U = true;
        }
        if (!this.O || (hi0 = this.V) == null) {
            return;
        }
        hi0.C();
    }

    @Override // defpackage.InterfaceC2483Xw1
    public final boolean D() {
        return E();
    }

    public final boolean E() {
        return this.W != null;
    }

    public final boolean F() {
        return this.l0.r.g0;
    }

    public final Boolean G() {
        MI0 mi0 = this.l0.s;
        if (mi0 != null) {
            return Boolean.valueOf(mi0.e0);
        }
        return null;
    }

    public final void H() {
        HI0 hi0S;
        if (this.v0 == 3) {
            g();
        }
        MI0 mi0 = this.l0.s;
        try {
            mi0.T = true;
            if (!mi0.Y) {
                Cf3.d("replace() called on item that was not placed");
                throw null;
            }
            mi0.l0 = false;
            boolean z = mi0.e0;
            mi0.H0(mi0.b0, mi0.c0, mi0.d0);
            if (z && !mi0.l0 && (hi0S = mi0.m0.a.s()) != null) {
                hi0S.R(false);
            }
            mi0.T = false;
        } catch (Throwable th) {
            mi0.T = false;
            throw th;
        }
    }

    public final void I(int i, int i2, int i3) {
        if (i == i2) {
            return;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = i > i2 ? i + i4 : i;
            int i6 = i > i2 ? i2 + i4 : (i2 + i3) - 2;
            AW2 aw2 = this.S;
            Object objO = ((C8266uk1) aw2.P).o(i5);
            InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) aw2.Q;
            interfaceC0035Ai0.a();
            ((C8266uk1) aw2.P).a(i6, (HI0) objO);
            interfaceC0035Ai0.a();
        }
        L();
        C();
        A();
    }

    public final void J(HI0 hi0) {
        if (hi0.l0.n > 0) {
            OI0 oi0 = this.l0;
            oi0.b(oi0.n - 1);
        }
        if (this.W != null) {
            hi0.i();
        }
        hi0.V = null;
        ((AbstractC0472En1) hi0.k0.d).c0 = null;
        if (hi0.O) {
            this.R--;
            C8266uk1 c8266uk1 = (C8266uk1) hi0.S.P;
            int i = c8266uk1.Q;
            if (i > 0) {
                Object[] objArr = c8266uk1.O;
                int i2 = 0;
                do {
                    ((AbstractC0472En1) ((HI0) objArr[i2]).k0.d).c0 = null;
                    i2++;
                } while (i2 < i);
            }
        }
        C();
        L();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v2, types: [ai1] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [ai1] */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [uk1] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [uk1] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v6 */
    public final void K() {
        AbstractC2902ai1 abstractC2902ai1;
        C8711wQ c8711wQ = this.k0;
        IA0 ia0 = (IA0) c8711wQ.c;
        boolean zH = AbstractC0576Fn1.h(128);
        if (zH) {
            abstractC2902ai1 = ia0.z0;
        } else {
            abstractC2902ai1 = ia0.z0.S;
            if (abstractC2902ai1 == null) {
                return;
            }
        }
        QU1 qu1 = AbstractC0472En1.u0;
        for (AbstractC2902ai1 abstractC2902ai1B1 = ia0.b1(zH); abstractC2902ai1B1 != null && (abstractC2902ai1B1.R & 128) != 0; abstractC2902ai1B1 = abstractC2902ai1B1.T) {
            if ((abstractC2902ai1B1.Q & 128) != 0) {
                ?? B = abstractC2902ai1B1;
                ?? c8266uk1 = 0;
                while (B != 0) {
                    if (B instanceof InterfaceC7340rI0) {
                        ((InterfaceC7340rI0) B).r((IA0) c8711wQ.c);
                    } else if ((B.Q & 128) != 0 && (B instanceof AbstractC5260jY)) {
                        AbstractC2902ai1 abstractC2902ai2 = ((AbstractC5260jY) B).c0;
                        int i = 0;
                        B = B;
                        c8266uk1 = c8266uk1;
                        while (abstractC2902ai2 != null) {
                            if ((abstractC2902ai2.Q & 128) != 0) {
                                i++;
                                c8266uk1 = c8266uk1;
                                if (i == 1) {
                                    B = abstractC2902ai2;
                                } else {
                                    if (c8266uk1 == 0) {
                                        c8266uk1 = new C8266uk1(new AbstractC2902ai1[16]);
                                    }
                                    if (B != 0) {
                                        c8266uk1.c(B);
                                        B = 0;
                                    }
                                    c8266uk1.c(abstractC2902ai2);
                                }
                            }
                            abstractC2902ai2 = abstractC2902ai2.T;
                            B = B;
                            c8266uk1 = c8266uk1;
                        }
                        if (i == 1) {
                        }
                    }
                    B = S03.b(c8266uk1);
                }
            }
            if (abstractC2902ai1B1 == abstractC2902ai1) {
                return;
            }
        }
    }

    public final void L() {
        if (!this.O) {
            this.c0 = true;
            return;
        }
        HI0 hi0S = s();
        if (hi0S != null) {
            hi0S.L();
        }
    }

    public final boolean M(C5772lS c5772lS) {
        if (c5772lS == null) {
            return false;
        }
        if (this.v0 == 3) {
            f();
        }
        return this.l0.r.K0(c5772lS.a);
    }

    public final void O() {
        AW2 aw2 = this.S;
        int i = ((C8266uk1) aw2.P).Q;
        while (true) {
            i--;
            C8266uk1 c8266uk1 = (C8266uk1) aw2.P;
            if (-1 >= i) {
                c8266uk1.h();
                ((InterfaceC0035Ai0) aw2.Q).a();
                return;
            }
            J((HI0) c8266uk1.O[i]);
        }
    }

    public final void P(int i, int i2) {
        if (i2 < 0) {
            Cf3.c("count (" + i2 + ") must be greater than 0");
            throw null;
        }
        int i3 = (i2 + i) - 1;
        if (i > i3) {
            return;
        }
        while (true) {
            AW2 aw2 = this.S;
            J((HI0) ((C8266uk1) aw2.P).O[i3]);
            Object objO = ((C8266uk1) aw2.P).o(i3);
            ((InterfaceC0035Ai0) aw2.Q).a();
            if (i3 == i) {
                return;
            } else {
                i3--;
            }
        }
    }

    public final void Q() {
        HI0 hi0S;
        if (this.v0 == 3) {
            g();
        }
        NI0 ni0 = this.l0.r;
        ni0.getClass();
        try {
            ni0.T = true;
            if (!ni0.X) {
                Cf3.d("replace called on unplaced item");
                throw null;
            }
            boolean z = ni0.g0;
            ni0.I0(ni0.a0, ni0.d0, ni0.b0, ni0.c0);
            if (z && !ni0.o0 && (hi0S = ni0.v0.a.s()) != null) {
                hi0S.T(false);
            }
            ni0.T = false;
        } catch (Throwable th) {
            ni0.T = false;
            throw th;
        }
    }

    public final void R(boolean z) {
        InterfaceC1443Nw1 interfaceC1443Nw1;
        if (this.O || (interfaceC1443Nw1 = this.W) == null) {
            return;
        }
        ((C6608oa) interfaceC1443Nw1).x(this, true, z);
    }

    public final void T(boolean z) {
        InterfaceC1443Nw1 interfaceC1443Nw1;
        if (this.O || (interfaceC1443Nw1 = this.W) == null) {
            return;
        }
        ((C6608oa) interfaceC1443Nw1).x(this, false, z);
    }

    public final void W() {
        C8266uk1 c8266uk1V = v();
        int i = c8266uk1V.Q;
        if (i > 0) {
            Object[] objArr = c8266uk1V.O;
            int i2 = 0;
            do {
                HI0 hi0 = (HI0) objArr[i2];
                int i3 = hi0.w0;
                hi0.v0 = i3;
                if (i3 != 3) {
                    hi0.W();
                }
                i2++;
            } while (i2 < i);
        }
    }

    public final void X(GY gy) {
        if (AbstractC2894ag3.b(this.f0, gy)) {
            return;
        }
        this.f0 = gy;
        A();
        HI0 hi0S = s();
        if (hi0S != null) {
            hi0S.y();
        }
        z();
        for (AbstractC2902ai1 abstractC2902ai1 = (AbstractC2902ai1) this.k0.f; abstractC2902ai1 != null; abstractC2902ai1 = abstractC2902ai1.T) {
            if ((abstractC2902ai1.Q & 16) != 0) {
                ((CJ1) abstractC2902ai1).m();
            } else if (abstractC2902ai1 instanceof C2161Uu) {
                ((C2161Uu) abstractC2902ai1).Q0();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [ai1] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [ai1] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [uk1] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [uk1] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v5 */
    public final void Y(EnumC8144uI0 enumC8144uI0) {
        if (this.g0 != enumC8144uI0) {
            this.g0 = enumC8144uI0;
            A();
            HI0 hi0S = s();
            if (hi0S != null) {
                hi0S.y();
            }
            z();
            AbstractC2902ai1 abstractC2902ai1 = (AbstractC2902ai1) this.k0.f;
            if ((abstractC2902ai1.R & 4) != 0) {
                while (abstractC2902ai1 != null) {
                    if ((abstractC2902ai1.Q & 4) != 0) {
                        ?? B = abstractC2902ai1;
                        ?? c8266uk1 = 0;
                        while (B != 0) {
                            if (B instanceof InterfaceC2722a30) {
                                InterfaceC2722a30 interfaceC2722a30 = (InterfaceC2722a30) B;
                                if (interfaceC2722a30 instanceof C2161Uu) {
                                    ((C2161Uu) interfaceC2722a30).Q0();
                                }
                            } else if ((B.Q & 4) != 0 && (B instanceof AbstractC5260jY)) {
                                AbstractC2902ai1 abstractC2902ai2 = ((AbstractC5260jY) B).c0;
                                int i = 0;
                                B = B;
                                c8266uk1 = c8266uk1;
                                while (abstractC2902ai2 != null) {
                                    if ((abstractC2902ai2.Q & 4) != 0) {
                                        i++;
                                        c8266uk1 = c8266uk1;
                                        if (i == 1) {
                                            B = abstractC2902ai2;
                                        } else {
                                            if (c8266uk1 == 0) {
                                                c8266uk1 = new C8266uk1(new AbstractC2902ai1[16]);
                                            }
                                            if (B != 0) {
                                                c8266uk1.c(B);
                                                B = 0;
                                            }
                                            c8266uk1.c(abstractC2902ai2);
                                        }
                                    }
                                    abstractC2902ai2 = abstractC2902ai2.T;
                                    B = B;
                                    c8266uk1 = c8266uk1;
                                }
                                if (i == 1) {
                                }
                            }
                            B = S03.b(c8266uk1);
                        }
                    }
                    if ((abstractC2902ai1.R & 4) == 0) {
                        return;
                    } else {
                        abstractC2902ai1 = abstractC2902ai1.T;
                    }
                }
            }
        }
    }

    public final void Z(HI0 hi0) {
        if (AbstractC2894ag3.b(hi0, this.Q)) {
            return;
        }
        this.Q = hi0;
        if (hi0 != null) {
            OI0 oi0 = this.l0;
            if (oi0.s == null) {
                oi0.s = new MI0(oi0);
            }
            C8711wQ c8711wQ = this.k0;
            AbstractC0472En1 abstractC0472En1 = ((IA0) c8711wQ.c).b0;
            for (AbstractC0472En1 abstractC0472En2 = (AbstractC0472En1) c8711wQ.d; !AbstractC2894ag3.b(abstractC0472En2, abstractC0472En1) && abstractC0472En2 != null; abstractC0472En2 = abstractC0472En2.b0) {
                abstractC0472En2.U0();
            }
        }
        A();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void a(InterfaceC3170bi1 interfaceC3170bi1) {
        this.p0 = interfaceC3170bi1;
        C8711wQ c8711wQ = this.k0;
        AbstractC2902ai1 abstractC2902ai1 = (AbstractC2902ai1) c8711wQ.f;
        AbstractC2902ai1 abstractC2902ai1B = AbstractC0056An1.a;
        if (abstractC2902ai1 == abstractC2902ai1B) {
            Cf3.d("padChain called on already padded chain");
            throw null;
        }
        abstractC2902ai1.S = abstractC2902ai1B;
        abstractC2902ai1B.T = abstractC2902ai1;
        C8266uk1 c8266uk1 = (C8266uk1) c8711wQ.g;
        int i = 0;
        int i2 = c8266uk1 != null ? c8266uk1.Q : 0;
        C8266uk1 c8266uk2 = (C8266uk1) c8711wQ.h;
        if (c8266uk2 == null) {
            c8266uk2 = new C8266uk1(new InterfaceC2631Zh1[16]);
        }
        C8266uk1 c8266uk3 = c8266uk2;
        int i3 = c8266uk3.Q;
        if (i3 < 16) {
            i3 = 16;
        }
        C8266uk1 c8266uk4 = new C8266uk1(new InterfaceC3170bi1[i3]);
        c8266uk4.c(interfaceC3170bi1);
        C3689df0 c3689df0 = null;
        while (c8266uk4.m()) {
            InterfaceC3170bi1 interfaceC3170bi2 = (InterfaceC3170bi1) c8266uk4.o(c8266uk4.Q - 1);
            if (interfaceC3170bi2 instanceof VM) {
                VM vm = (VM) interfaceC3170bi2;
                c8266uk4.c(vm.c);
                c8266uk4.c(vm.b);
            } else if (interfaceC3170bi2 instanceof InterfaceC2631Zh1) {
                c8266uk3.c(interfaceC3170bi2);
            } else {
                if (c3689df0 == null) {
                    c3689df0 = new C3689df0(1, c8266uk3);
                }
                interfaceC3170bi2.d(c3689df0);
                c3689df0 = c3689df0;
            }
        }
        int i4 = c8266uk3.Q;
        AbstractC2902ai1 abstractC2902ai2 = (C2568Yr2) c8711wQ.e;
        HI0 hi0 = (HI0) c8711wQ.b;
        if (i4 == i2) {
            AbstractC2902ai1 abstractC2902ai3 = abstractC2902ai1B.T;
            int i5 = 0;
            while (abstractC2902ai3 != null && i5 < i2) {
                if (c8266uk1 == null) {
                    Cf3.e("expected prior modifier list to be non-empty");
                    throw null;
                }
                InterfaceC2631Zh1 interfaceC2631Zh1 = (InterfaceC2631Zh1) c8266uk1.O[i5];
                InterfaceC2631Zh1 interfaceC2631Zh2 = (InterfaceC2631Zh1) c8266uk3.O[i5];
                char c = AbstractC2894ag3.b(interfaceC2631Zh1, interfaceC2631Zh2) ? (char) 2 : AbstractC8909x83.a(interfaceC2631Zh1, interfaceC2631Zh2) ? (char) 1 : (char) 0;
                if (c == 0) {
                    abstractC2902ai3 = abstractC2902ai3.S;
                    break;
                }
                if (c == 1) {
                    C8711wQ.p(interfaceC2631Zh1, interfaceC2631Zh2, abstractC2902ai3);
                }
                abstractC2902ai3 = abstractC2902ai3.T;
                i5++;
            }
            AbstractC2902ai1 abstractC2902ai4 = abstractC2902ai3;
            if (i5 < i2) {
                if (c8266uk1 == null) {
                    Cf3.e("expected prior modifier list to be non-empty");
                    throw null;
                }
                if (abstractC2902ai4 == null) {
                    Cf3.e("structuralUpdate requires a non-null tail");
                    throw null;
                }
                c8711wQ.n(i5, c8266uk1, c8266uk3, abstractC2902ai4, (hi0.q0 != null ? 1 : 0) ^ 1);
                i = 1;
            }
        } else {
            InterfaceC3170bi1 interfaceC3170bi3 = hi0.q0;
            if (interfaceC3170bi3 != null && i2 == 0) {
                for (int i6 = 0; i6 < c8266uk3.Q; i6++) {
                    abstractC2902ai1B = C8711wQ.b((InterfaceC2631Zh1) c8266uk3.O[i6], abstractC2902ai1B);
                }
                for (AbstractC2902ai1 abstractC2902ai5 = abstractC2902ai2.S; abstractC2902ai5 != null && abstractC2902ai5 != AbstractC0056An1.a; abstractC2902ai5 = abstractC2902ai5.S) {
                    i |= abstractC2902ai5.Q;
                    abstractC2902ai5.R = i;
                }
            } else if (i4 != 0) {
                if (c8266uk1 == null) {
                    c8266uk1 = new C8266uk1(new InterfaceC2631Zh1[16]);
                }
                c8711wQ.n(0, c8266uk1, c8266uk3, abstractC2902ai1B, (interfaceC3170bi3 != null ? 1 : 0) ^ 1);
            } else {
                if (c8266uk1 == null) {
                    Cf3.e("expected prior modifier list to be non-empty");
                    throw null;
                }
                AbstractC2902ai1 abstractC2902ai6 = abstractC2902ai1B.T;
                for (int i7 = 0; abstractC2902ai6 != null && i7 < c8266uk1.Q; i7++) {
                    abstractC2902ai6 = C8711wQ.c(abstractC2902ai6).T;
                }
                HI0 hi0S = hi0.s();
                IA0 ia0 = hi0S != null ? (IA0) hi0S.k0.c : null;
                IA0 ia1 = (IA0) c8711wQ.c;
                ia1.c0 = ia0;
                c8711wQ.d = ia1;
            }
            i = 1;
        }
        c8711wQ.g = c8266uk3;
        if (c8266uk1 != null) {
            c8266uk1.h();
        } else {
            c8266uk1 = null;
        }
        c8711wQ.h = c8266uk1;
        C9618zn1 c9618zn1 = AbstractC0056An1.a;
        AbstractC2902ai1 abstractC2902ai7 = c9618zn1.T;
        if (abstractC2902ai7 != null) {
            abstractC2902ai2 = abstractC2902ai7;
        }
        abstractC2902ai2.S = null;
        c9618zn1.T = null;
        c9618zn1.R = -1;
        c9618zn1.V = null;
        if (abstractC2902ai2 == c9618zn1) {
            Cf3.d("trimChain did not update the head");
            throw null;
        }
        c8711wQ.f = abstractC2902ai2;
        if (i != 0) {
            c8711wQ.o();
        }
        this.l0.h();
        if (this.Q == null && c8711wQ.f(512)) {
            Z(this);
        }
    }

    public final void a0(InterfaceC2611Zc1 interfaceC2611Zc1) {
        if (AbstractC2894ag3.b(this.d0, interfaceC2611Zc1)) {
            return;
        }
        this.d0 = interfaceC2611Zc1;
        AW2 aw2 = this.e0;
        if (aw2 != null) {
            ((C9126xy1) aw2.Q).setValue(interfaceC2611Zc1);
        }
        A();
    }

    public final void b(InterfaceC1443Nw1 interfaceC1443Nw1) {
        HI0 hi0;
        if (!(this.W == null)) {
            Cf3.d("Cannot attach " + this + " as it already is attached.  Tree: " + h(0));
            throw null;
        }
        HI0 hi1 = this.V;
        if (hi1 != null && !AbstractC2894ag3.b(hi1.W, interfaceC1443Nw1)) {
            StringBuilder sb = new StringBuilder("Attaching to a different owner(");
            sb.append(interfaceC1443Nw1);
            sb.append(") than the parent's owner(");
            HI0 hi0S = s();
            sb.append(hi0S != null ? hi0S.W : null);
            sb.append("). This tree: ");
            sb.append(h(0));
            sb.append(" Parent tree: ");
            HI0 hi2 = this.V;
            sb.append(hi2 != null ? hi2.h(0) : null);
            Cf3.d(sb.toString());
            throw null;
        }
        HI0 hi0S2 = s();
        OI0 oi0 = this.l0;
        if (hi0S2 == null) {
            oi0.r.g0 = true;
            MI0 mi0 = oi0.s;
            if (mi0 != null) {
                mi0.e0 = true;
            }
        }
        C8711wQ c8711wQ = this.k0;
        ((AbstractC0472En1) c8711wQ.d).c0 = hi0S2 != null ? (IA0) hi0S2.k0.c : null;
        this.W = interfaceC1443Nw1;
        this.Y = (hi0S2 != null ? hi0S2.Y : -1) + 1;
        InterfaceC3170bi1 interfaceC3170bi1 = this.q0;
        if (interfaceC3170bi1 != null) {
            a(interfaceC3170bi1);
        }
        this.q0 = null;
        if (c8711wQ.f(8)) {
            B();
        }
        interfaceC1443Nw1.getClass();
        HI0 hi3 = this.V;
        if (hi3 == null || (hi0 = hi3.Q) == null) {
            hi0 = this.Q;
        }
        Z(hi0);
        if (this.Q == null && c8711wQ.f(512)) {
            Z(this);
        }
        if (!this.u0) {
            for (AbstractC2902ai1 abstractC2902ai1 = (AbstractC2902ai1) c8711wQ.f; abstractC2902ai1 != null; abstractC2902ai1 = abstractC2902ai1.T) {
                abstractC2902ai1.G0();
            }
        }
        C8266uk1 c8266uk1 = (C8266uk1) this.S.P;
        int i = c8266uk1.Q;
        if (i > 0) {
            Object[] objArr = c8266uk1.O;
            int i2 = 0;
            do {
                ((HI0) objArr[i2]).b(interfaceC1443Nw1);
                i2++;
            } while (i2 < i);
        }
        if (!this.u0) {
            c8711wQ.k();
        }
        A();
        if (hi0S2 != null) {
            hi0S2.A();
        }
        AbstractC0472En1 abstractC0472En1 = ((IA0) c8711wQ.c).b0;
        for (AbstractC0472En1 abstractC0472En2 = (AbstractC0472En1) c8711wQ.d; !AbstractC2894ag3.b(abstractC0472En2, abstractC0472En1) && abstractC0472En2 != null; abstractC0472En2 = abstractC0472En2.b0) {
            abstractC0472En2.v1(abstractC0472En2.f0, true);
            InterfaceC1339Mw1 interfaceC1339Mw1 = abstractC0472En2.s0;
            if (interfaceC1339Mw1 != null) {
                interfaceC1339Mw1.invalidate();
            }
        }
        InterfaceC0139Bi0 interfaceC0139Bi0 = this.r0;
        if (interfaceC0139Bi0 != null) {
            interfaceC0139Bi0.k(interfaceC1443Nw1);
        }
        oi0.h();
        if (this.u0) {
            return;
        }
        AbstractC2902ai1 abstractC2902ai2 = (AbstractC2902ai1) c8711wQ.f;
        if ((abstractC2902ai2.R & 7168) != 0) {
            while (abstractC2902ai2 != null) {
                int i3 = abstractC2902ai2.Q;
                if (((i3 & 4096) != 0) | ((i3 & 1024) != 0) | ((i3 & 2048) != 0)) {
                    AbstractC0576Fn1.a(abstractC2902ai2);
                }
                abstractC2902ai2 = abstractC2902ai2.T;
            }
        }
    }

    public final void b0(InterfaceC3170bi1 interfaceC3170bi1) {
        if (!(!this.O || this.p0 == C2527Yh1.b)) {
            Cf3.c("Modifiers are not supported on virtual LayoutNodes");
            throw null;
        }
        if (!(!this.u0)) {
            Cf3.c("modifier is updated when deactivated");
            throw null;
        }
        if (E()) {
            a(interfaceC3170bi1);
        } else {
            this.q0 = interfaceC3170bi1;
        }
    }

    @Override // defpackage.InterfaceC2820aQ
    public final void c() {
        if (!E()) {
            Cf3.c("onReuse is only expected on attached node");
            throw null;
        }
        AbstractC1465Oc abstractC1465Oc = this.X;
        if (abstractC1465Oc != null) {
            abstractC1465Oc.c();
        }
        XI0 xi0 = this.m0;
        if (xi0 != null) {
            xi0.f(false);
        }
        boolean z = this.u0;
        C8711wQ c8711wQ = this.k0;
        if (z) {
            this.u0 = false;
            B();
        } else {
            for (AbstractC2902ai1 abstractC2902ai1 = (C2568Yr2) c8711wQ.e; abstractC2902ai1 != null; abstractC2902ai1 = abstractC2902ai1.S) {
                if (abstractC2902ai1.a0) {
                    abstractC2902ai1.L0();
                }
            }
            AbstractC2902ai1 abstractC2902ai2 = (C2568Yr2) c8711wQ.e;
            for (AbstractC2902ai1 abstractC2902ai3 = abstractC2902ai2; abstractC2902ai3 != null; abstractC2902ai3 = abstractC2902ai3.S) {
                if (abstractC2902ai3.a0) {
                    abstractC2902ai3.N0();
                }
            }
            while (abstractC2902ai2 != null) {
                if (abstractC2902ai2.a0) {
                    abstractC2902ai2.H0();
                }
                abstractC2902ai2 = abstractC2902ai2.S;
            }
        }
        this.P = AbstractC5673l42.a.addAndGet(1);
        for (AbstractC2902ai1 abstractC2902ai4 = (AbstractC2902ai1) c8711wQ.f; abstractC2902ai4 != null; abstractC2902ai4 = abstractC2902ai4.T) {
            abstractC2902ai4.G0();
        }
        c8711wQ.k();
        V(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [ai1] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [ai1] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [uk1] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [uk1] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v4 */
    public final void c0(JL2 jl2) {
        if (AbstractC2894ag3.b(this.h0, jl2)) {
            return;
        }
        this.h0 = jl2;
        AbstractC2902ai1 abstractC2902ai1 = (AbstractC2902ai1) this.k0.f;
        if ((abstractC2902ai1.R & 16) != 0) {
            while (abstractC2902ai1 != null) {
                if ((abstractC2902ai1.Q & 16) != 0) {
                    ?? B = abstractC2902ai1;
                    ?? c8266uk1 = 0;
                    while (B != 0) {
                        if (B instanceof CJ1) {
                            ((CJ1) B).k0();
                        } else if ((B.Q & 16) != 0 && (B instanceof AbstractC5260jY)) {
                            AbstractC2902ai1 abstractC2902ai2 = ((AbstractC5260jY) B).c0;
                            int i = 0;
                            B = B;
                            c8266uk1 = c8266uk1;
                            while (abstractC2902ai2 != null) {
                                if ((abstractC2902ai2.Q & 16) != 0) {
                                    i++;
                                    c8266uk1 = c8266uk1;
                                    if (i == 1) {
                                        B = abstractC2902ai2;
                                    } else {
                                        if (c8266uk1 == 0) {
                                            c8266uk1 = new C8266uk1(new AbstractC2902ai1[16]);
                                        }
                                        if (B != 0) {
                                            c8266uk1.c(B);
                                            B = 0;
                                        }
                                        c8266uk1.c(abstractC2902ai2);
                                    }
                                }
                                abstractC2902ai2 = abstractC2902ai2.T;
                                B = B;
                                c8266uk1 = c8266uk1;
                            }
                            if (i == 1) {
                            }
                        }
                        B = S03.b(c8266uk1);
                    }
                }
                if ((abstractC2902ai1.R & 16) == 0) {
                    return;
                } else {
                    abstractC2902ai1 = abstractC2902ai1.T;
                }
            }
        }
    }

    @Override // defpackage.InterfaceC2820aQ
    public final void d() {
        AbstractC1465Oc abstractC1465Oc = this.X;
        if (abstractC1465Oc != null) {
            abstractC1465Oc.d();
        }
        XI0 xi0 = this.m0;
        if (xi0 != null) {
            xi0.d();
        }
        C8711wQ c8711wQ = this.k0;
        AbstractC0472En1 abstractC0472En1 = ((IA0) c8711wQ.c).b0;
        for (AbstractC0472En1 abstractC0472En2 = (AbstractC0472En1) c8711wQ.d; !AbstractC2894ag3.b(abstractC0472En2, abstractC0472En1) && abstractC0472En2 != null; abstractC0472En2 = abstractC0472En2.b0) {
            abstractC0472En2.d0 = true;
            abstractC0472En2.q0.a();
            if (abstractC0472En2.s0 != null) {
                if (abstractC0472En2.t0 != null) {
                    abstractC0472En2.t0 = null;
                }
                abstractC0472En2.v1(null, false);
                abstractC0472En2.Z.T(false);
            }
        }
    }

    public final void d0() {
        if (this.R <= 0 || !this.U) {
            return;
        }
        int i = 0;
        this.U = false;
        C8266uk1 c8266uk1 = this.T;
        if (c8266uk1 == null) {
            c8266uk1 = new C8266uk1(new HI0[16]);
            this.T = c8266uk1;
        }
        c8266uk1.h();
        C8266uk1 c8266uk2 = (C8266uk1) this.S.P;
        int i2 = c8266uk2.Q;
        if (i2 > 0) {
            Object[] objArr = c8266uk2.O;
            do {
                HI0 hi0 = (HI0) objArr[i];
                if (hi0.O) {
                    c8266uk1.d(c8266uk1.Q, hi0.v());
                } else {
                    c8266uk1.c(hi0);
                }
                i++;
            } while (i < i2);
        }
        OI0 oi0 = this.l0;
        oi0.r.k0 = true;
        MI0 mi0 = oi0.s;
        if (mi0 != null) {
            mi0.h0 = true;
        }
    }

    @Override // defpackage.InterfaceC2820aQ
    public final void e() {
        AbstractC1465Oc abstractC1465Oc = this.X;
        if (abstractC1465Oc != null) {
            abstractC1465Oc.e();
        }
        XI0 xi0 = this.m0;
        if (xi0 != null) {
            xi0.f(true);
        }
        this.u0 = true;
        C8711wQ c8711wQ = this.k0;
        for (AbstractC2902ai1 abstractC2902ai1 = (C2568Yr2) c8711wQ.e; abstractC2902ai1 != null; abstractC2902ai1 = abstractC2902ai1.S) {
            if (abstractC2902ai1.a0) {
                abstractC2902ai1.L0();
            }
        }
        AbstractC2902ai1 abstractC2902ai2 = (C2568Yr2) c8711wQ.e;
        for (AbstractC2902ai1 abstractC2902ai3 = abstractC2902ai2; abstractC2902ai3 != null; abstractC2902ai3 = abstractC2902ai3.S) {
            if (abstractC2902ai3.a0) {
                abstractC2902ai3.N0();
            }
        }
        while (abstractC2902ai2 != null) {
            if (abstractC2902ai2.a0) {
                abstractC2902ai2.H0();
            }
            abstractC2902ai2 = abstractC2902ai2.S;
        }
        if (E()) {
            B();
        }
    }

    public final void f() {
        this.w0 = this.v0;
        this.v0 = 3;
        C8266uk1 c8266uk1V = v();
        int i = c8266uk1V.Q;
        if (i > 0) {
            Object[] objArr = c8266uk1V.O;
            int i2 = 0;
            do {
                HI0 hi0 = (HI0) objArr[i2];
                if (hi0.v0 != 3) {
                    hi0.f();
                }
                i2++;
            } while (i2 < i);
        }
    }

    public final void g() {
        this.w0 = this.v0;
        this.v0 = 3;
        C8266uk1 c8266uk1V = v();
        int i = c8266uk1V.Q;
        if (i > 0) {
            Object[] objArr = c8266uk1V.O;
            int i2 = 0;
            do {
                HI0 hi0 = (HI0) objArr[i2];
                if (hi0.v0 == 2) {
                    hi0.g();
                }
                i2++;
            } while (i2 < i);
        }
    }

    public final String h(int i) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("  ");
        }
        sb.append("|-");
        sb.append(toString());
        sb.append('\n');
        C8266uk1 c8266uk1V = v();
        int i3 = c8266uk1V.Q;
        if (i3 > 0) {
            Object[] objArr = c8266uk1V.O;
            int i4 = 0;
            do {
                sb.append(((HI0) objArr[i4]).h(i + 1));
                i4++;
            } while (i4 < i3);
        }
        String string = sb.toString();
        return i == 0 ? string.substring(0, string.length() - 1) : string;
    }

    public final void i() {
        II0 ii0;
        InterfaceC1443Nw1 interfaceC1443Nw1 = this.W;
        if (interfaceC1443Nw1 == null) {
            StringBuilder sb = new StringBuilder("Cannot detach node that is already detached!  Tree: ");
            HI0 hi0S = s();
            sb.append(hi0S != null ? hi0S.h(0) : null);
            Cf3.e(sb.toString());
            throw null;
        }
        HI0 hi0S2 = s();
        OI0 oi0 = this.l0;
        if (hi0S2 != null) {
            hi0S2.y();
            hi0S2.A();
            oi0.r.Y = 3;
            MI0 mi0 = oi0.s;
            if (mi0 != null) {
                mi0.W = 3;
            }
        }
        II0 ii1 = oi0.r.i0;
        ii1.b = true;
        ii1.c = false;
        ii1.e = false;
        ii1.d = false;
        ii1.f = false;
        ii1.g = false;
        ii1.h = null;
        MI0 mi1 = oi0.s;
        if (mi1 != null && (ii0 = mi1.f0) != null) {
            ii0.b = true;
            ii0.c = false;
            ii0.e = false;
            ii0.d = false;
            ii0.f = false;
            ii0.g = false;
            ii0.h = null;
        }
        InterfaceC0139Bi0 interfaceC0139Bi0 = this.s0;
        if (interfaceC0139Bi0 != null) {
            interfaceC0139Bi0.k(interfaceC1443Nw1);
        }
        C8711wQ c8711wQ = this.k0;
        if (c8711wQ.f(8)) {
            B();
        }
        AbstractC2902ai1 abstractC2902ai1 = (C2568Yr2) c8711wQ.e;
        for (AbstractC2902ai1 abstractC2902ai2 = abstractC2902ai1; abstractC2902ai2 != null; abstractC2902ai2 = abstractC2902ai2.S) {
            if (abstractC2902ai2.a0) {
                abstractC2902ai2.N0();
            }
        }
        this.Z = true;
        C8266uk1 c8266uk1 = (C8266uk1) this.S.P;
        int i = c8266uk1.Q;
        if (i > 0) {
            Object[] objArr = c8266uk1.O;
            int i2 = 0;
            do {
                ((HI0) objArr[i2]).i();
                i2++;
            } while (i2 < i);
        }
        this.Z = false;
        while (abstractC2902ai1 != null) {
            if (abstractC2902ai1.a0) {
                abstractC2902ai1.H0();
            }
            abstractC2902ai1 = abstractC2902ai1.S;
        }
        C6608oa c6608oa = (C6608oa) interfaceC1443Nw1;
        C2507Yc1 c2507Yc1 = c6608oa.y0;
        C7131qW2 c7131qW2 = c2507Yc1.b;
        ((C7416rb) c7131qW2.P).y(this);
        ((C7416rb) c7131qW2.Q).y(this);
        ((C8266uk1) c2507Yc1.e.P).n(this);
        c6608oa.q0 = true;
        this.W = null;
        Z(null);
        this.Y = 0;
        NI0 ni0 = oi0.r;
        ni0.V = Reader.READ_DONE;
        ni0.U = Reader.READ_DONE;
        ni0.g0 = false;
        MI0 mi2 = oi0.s;
        if (mi2 != null) {
            mi2.V = Reader.READ_DONE;
            mi2.U = Reader.READ_DONE;
            mi2.e0 = false;
        }
    }

    public final void j(InterfaceC3024bA interfaceC3024bA, C1091Km0 c1091Km0) {
        ((AbstractC0472En1) this.k0.d).R0(interfaceC3024bA, c1091Km0);
    }

    public final void k() {
        if (this.Q != null) {
            S(this, false, 5);
        } else {
            U(this, false, 5);
        }
        NI0 ni0 = this.l0.r;
        C5772lS c5772lS = ni0.W ? new C5772lS(ni0.R) : null;
        if (c5772lS != null) {
            InterfaceC1443Nw1 interfaceC1443Nw1 = this.W;
            if (interfaceC1443Nw1 != null) {
                ((C6608oa) interfaceC1443Nw1).q(this, c5772lS.a);
                return;
            }
            return;
        }
        InterfaceC1443Nw1 interfaceC1443Nw2 = this.W;
        if (interfaceC1443Nw2 != null) {
            ((C6608oa) interfaceC1443Nw2).p(true);
        }
    }

    public final List l() {
        MI0 mi0 = this.l0.s;
        OI0 oi0 = mi0.m0;
        oi0.a.n();
        boolean z = mi0.h0;
        C8266uk1 c8266uk1 = mi0.g0;
        if (!z) {
            return c8266uk1.g();
        }
        HI0 hi0 = oi0.a;
        C8266uk1 c8266uk1V = hi0.v();
        int i = c8266uk1V.Q;
        if (i > 0) {
            Object[] objArr = c8266uk1V.O;
            int i2 = 0;
            do {
                HI0 hi1 = (HI0) objArr[i2];
                if (c8266uk1.Q <= i2) {
                    c8266uk1.c(hi1.l0.s);
                } else {
                    MI0 mi1 = hi1.l0.s;
                    Object[] objArr2 = c8266uk1.O;
                    Object obj = objArr2[i2];
                    objArr2[i2] = mi1;
                }
                i2++;
            } while (i2 < i);
        }
        c8266uk1.p(hi0.n().size(), c8266uk1.Q);
        mi0.h0 = false;
        return c8266uk1.g();
    }

    public final List m() {
        return this.l0.r.t0();
    }

    public final List n() {
        return v().g();
    }

    public final C5137j42 o() {
        if (!E() || this.u0) {
            return null;
        }
        if (!this.k0.f(8) || this.a0 != null) {
            return this.a0;
        }
        C5766lQ1 c5766lQ1 = new C5766lQ1();
        c5766lQ1.O = new C5137j42();
        C2587Yw1 snapshotObserver = ((C6608oa) KI0.a(this)).getSnapshotObserver();
        snapshotObserver.a(this, snapshotObserver.d, new C1458Oa0(9, this, c5766lQ1));
        C5137j42 c5137j42 = (C5137j42) c5766lQ1.O;
        this.a0 = c5137j42;
        return c5137j42;
    }

    public final List p() {
        return ((C8266uk1) this.S.P).g();
    }

    public final int q() {
        int i;
        MI0 mi0 = this.l0.s;
        if (mi0 == null || (i = mi0.W) == 0) {
            return 3;
        }
        return i;
    }

    public final AW2 r() {
        AW2 aw2 = this.e0;
        if (aw2 != null) {
            return aw2;
        }
        AW2 aw3 = new AW2(this, this.d0);
        this.e0 = aw3;
        return aw3;
    }

    public final HI0 s() {
        HI0 hi0 = this.V;
        while (hi0 != null && hi0.O) {
            hi0 = hi0.V;
        }
        return hi0;
    }

    public final int t() {
        return this.l0.r.V;
    }

    public final String toString() {
        return AbstractC8785wg3.e(this) + " children: " + n().size() + " measurePolicy: " + this.d0;
    }

    public final C8266uk1 u() {
        boolean z = this.c0;
        C8266uk1 c8266uk1 = this.b0;
        if (z) {
            c8266uk1.h();
            c8266uk1.d(c8266uk1.Q, v());
            Arrays.sort(c8266uk1.O, 0, c8266uk1.Q, z0);
            this.c0 = false;
        }
        return c8266uk1;
    }

    public final C8266uk1 v() {
        d0();
        return this.R == 0 ? (C8266uk1) this.S.P : this.T;
    }

    public final void w(long j, C2250Vq0 c2250Vq0, boolean z, boolean z2) {
        C8711wQ c8711wQ = this.k0;
        AbstractC0472En1 abstractC0472En1 = (AbstractC0472En1) c8711wQ.d;
        QU1 qu1 = AbstractC0472En1.u0;
        ((AbstractC0472En1) c8711wQ.d).d1(AbstractC0472En1.x0, abstractC0472En1.W0(j, true), c2250Vq0, z, z2);
    }

    public final void x(int i, HI0 hi0) {
        if (!(hi0.V == null)) {
            StringBuilder sb = new StringBuilder("Cannot insert ");
            sb.append(hi0);
            sb.append(" because it already has a parent. This tree: ");
            sb.append(h(0));
            sb.append(" Other tree: ");
            HI0 hi1 = hi0.V;
            sb.append(hi1 != null ? hi1.h(0) : null);
            Cf3.d(sb.toString());
            throw null;
        }
        if (hi0.W != null) {
            Cf3.d("Cannot insert " + hi0 + " because it already has an owner. This tree: " + h(0) + " Other tree: " + hi0.h(0));
            throw null;
        }
        hi0.V = this;
        AW2 aw2 = this.S;
        ((C8266uk1) aw2.P).a(i, hi0);
        ((InterfaceC0035Ai0) aw2.Q).a();
        L();
        if (hi0.O) {
            this.R++;
        }
        C();
        InterfaceC1443Nw1 interfaceC1443Nw1 = this.W;
        if (interfaceC1443Nw1 != null) {
            hi0.b(interfaceC1443Nw1);
        }
        if (hi0.l0.n > 0) {
            OI0 oi0 = this.l0;
            oi0.b(oi0.n + 1);
        }
    }

    public final void y() {
        if (this.o0) {
            C8711wQ c8711wQ = this.k0;
            AbstractC0472En1 abstractC0472En1 = (IA0) c8711wQ.c;
            AbstractC0472En1 abstractC0472En2 = ((AbstractC0472En1) c8711wQ.d).c0;
            this.n0 = null;
            while (!AbstractC2894ag3.b(abstractC0472En1, abstractC0472En2)) {
                if ((abstractC0472En1 != null ? abstractC0472En1.s0 : null) != null) {
                    this.n0 = abstractC0472En1;
                    break;
                }
                abstractC0472En1 = abstractC0472En1 != null ? abstractC0472En1.c0 : null;
            }
        }
        AbstractC0472En1 abstractC0472En3 = this.n0;
        if (abstractC0472En3 != null && abstractC0472En3.s0 == null) {
            Cf3.e("layer was not set");
            throw null;
        }
        if (abstractC0472En3 != null) {
            abstractC0472En3.f1();
            return;
        }
        HI0 hi0S = s();
        if (hi0S != null) {
            hi0S.y();
        }
    }

    public final void z() {
        C8711wQ c8711wQ = this.k0;
        AbstractC0472En1 abstractC0472En1 = (AbstractC0472En1) c8711wQ.d;
        IA0 ia0 = (IA0) c8711wQ.c;
        while (abstractC0472En1 != ia0) {
            DI0 di0 = (DI0) abstractC0472En1;
            InterfaceC1339Mw1 interfaceC1339Mw1 = di0.s0;
            if (interfaceC1339Mw1 != null) {
                interfaceC1339Mw1.invalidate();
            }
            abstractC0472En1 = di0.b0;
        }
        InterfaceC1339Mw1 interfaceC1339Mw2 = ((IA0) c8711wQ.c).s0;
        if (interfaceC1339Mw2 != null) {
            interfaceC1339Mw2.invalidate();
        }
    }

    public HI0(boolean z, int i) {
        this.O = z;
        this.P = i;
        this.S = new AW2(new C8266uk1(new HI0[16]), new QA0(this, 3), false, 12);
        this.b0 = new C8266uk1(new HI0[16]);
        this.c0 = true;
        this.d0 = x0;
        this.f0 = KI0.a;
        this.g0 = EnumC8144uI0.O;
        this.h0 = y0;
        AQ.h.getClass();
        this.i0 = C9515zQ.b;
        this.v0 = 3;
        this.w0 = 3;
        this.k0 = new C8711wQ(this);
        this.l0 = new OI0(this);
        this.o0 = true;
        this.p0 = C2527Yh1.b;
    }
}
