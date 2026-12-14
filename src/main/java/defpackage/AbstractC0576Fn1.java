package defpackage;

import androidx.compose.ui.focus.b;
import androidx.security.crypto.MasterKey;

/* JADX INFO: renamed from: Fn1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0576Fn1 {
    public static final C2431Xj1 a;

    static {
        C2431Xj1 c2431Xj1 = AbstractC9090xp1.a;
        a = new C2431Xj1();
    }

    public static final void a(AbstractC2902ai1 abstractC2902ai1) {
        if (abstractC2902ai1.a0) {
            b(abstractC2902ai1, -1, 1);
        } else {
            Cf3.d("autoInvalidateInsertedNode called on unattached node");
            throw null;
        }
    }

    public static final void b(AbstractC2902ai1 abstractC2902ai1, int i, int i2) {
        if (!(abstractC2902ai1 instanceof AbstractC5260jY)) {
            c(abstractC2902ai1, i & abstractC2902ai1.Q, i2);
            return;
        }
        AbstractC5260jY abstractC5260jY = (AbstractC5260jY) abstractC2902ai1;
        c(abstractC2902ai1, abstractC5260jY.b0 & i, i2);
        int i3 = (~abstractC5260jY.b0) & i;
        for (AbstractC2902ai1 abstractC2902ai2 = abstractC5260jY.c0; abstractC2902ai2 != null; abstractC2902ai2 = abstractC2902ai2.T) {
            b(abstractC2902ai2, i3, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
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
    public static final void c(AbstractC2902ai1 abstractC2902ai1, int i, int i2) {
        if (i2 != 0 || abstractC2902ai1.F0()) {
            if ((i & 2) != 0 && (abstractC2902ai1 instanceof BI0)) {
                Ug3.d((BI0) abstractC2902ai1);
                if (i2 == 2) {
                    AbstractC0472En1 abstractC0472En1F = S03.f(abstractC2902ai1, 2);
                    abstractC0472En1F.d0 = true;
                    abstractC0472En1F.q0.a();
                    if (abstractC0472En1F.s0 != null) {
                        if (abstractC0472En1F.t0 != null) {
                            abstractC0472En1F.t0 = null;
                        }
                        abstractC0472En1F.v1(null, false);
                        abstractC0472En1F.Z.T(false);
                    }
                }
            }
            if ((i & 128) != 0 && (abstractC2902ai1 instanceof InterfaceC7340rI0) && i2 != 2) {
                S03.h(abstractC2902ai1).A();
            }
            if ((i & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 && (abstractC2902ai1 instanceof InterfaceC7202qm0) && i2 != 2) {
                HI0 hi0H = S03.h(abstractC2902ai1);
                OI0 oi0 = hi0H.l0;
                if (!oi0.e && !oi0.d && !hi0H.t0) {
                    C6608oa c6608oa = (C6608oa) KI0.a(hi0H);
                    ((C8266uk1) c6608oa.y0.e.P).c(hi0H);
                    hi0H.t0 = true;
                    c6608oa.B(null);
                }
            }
            if ((i & 4) != 0 && (abstractC2902ai1 instanceof InterfaceC2722a30)) {
                B53.a((InterfaceC2722a30) abstractC2902ai1);
            }
            if ((i & 8) != 0 && (abstractC2902ai1 instanceof InterfaceC5941m42)) {
                AbstractC6820pM.g((InterfaceC5941m42) abstractC2902ai1);
            }
            if ((i & 64) != 0 && (abstractC2902ai1 instanceof InterfaceC9662zy1)) {
                OI0 oi1 = S03.h((InterfaceC9662zy1) abstractC2902ai1).l0;
                oi1.r.e0 = true;
                MI0 mi0 = oi1.s;
                if (mi0 != null) {
                    mi0.j0 = true;
                }
            }
            if ((i & 1024) != 0 && (abstractC2902ai1 instanceof C0751Hf0) && i2 != 2) {
                L83.t((C0751Hf0) abstractC2902ai1);
            }
            if ((i & 2048) != 0 && (abstractC2902ai1 instanceof InterfaceC0127Bf0)) {
                InterfaceC0127Bf0 interfaceC0127Bf0 = (InterfaceC0127Bf0) abstractC2902ai1;
                C1245Lz.b = null;
                interfaceC0127Bf0.X(C1245Lz.a);
                if (C1245Lz.b != null) {
                    if (i2 == 2) {
                        AbstractC2902ai1 abstractC2902ai2 = ((AbstractC2902ai1) interfaceC0127Bf0).O;
                        if (!abstractC2902ai2.a0) {
                            throw new IllegalStateException("visitChildren called on an unattached node".toString());
                        }
                        C8266uk1 c8266uk1 = new C8266uk1(new AbstractC2902ai1[16]);
                        AbstractC2902ai1 abstractC2902ai3 = abstractC2902ai2.T;
                        if (abstractC2902ai3 == null) {
                            S03.a(c8266uk1, abstractC2902ai2);
                        } else {
                            c8266uk1.c(abstractC2902ai3);
                        }
                        while (c8266uk1.m()) {
                            AbstractC2902ai1 abstractC2902ai1B = (AbstractC2902ai1) c8266uk1.o(c8266uk1.Q - 1);
                            if ((abstractC2902ai1B.R & 1024) == 0) {
                                S03.a(c8266uk1, abstractC2902ai1B);
                            } else {
                                while (abstractC2902ai1B != null) {
                                    if ((abstractC2902ai1B.Q & 1024) != 0) {
                                        C8266uk1 c8266uk2 = null;
                                        while (abstractC2902ai1B != null) {
                                            if (abstractC2902ai1B instanceof C0751Hf0) {
                                                L83.t((C0751Hf0) abstractC2902ai1B);
                                            } else if ((abstractC2902ai1B.Q & 1024) != 0 && (abstractC2902ai1B instanceof AbstractC5260jY)) {
                                                int i3 = 0;
                                                for (AbstractC2902ai1 abstractC2902ai4 = ((AbstractC5260jY) abstractC2902ai1B).c0; abstractC2902ai4 != null; abstractC2902ai4 = abstractC2902ai4.T) {
                                                    if ((abstractC2902ai4.Q & 1024) != 0) {
                                                        i3++;
                                                        if (i3 == 1) {
                                                            abstractC2902ai1B = abstractC2902ai4;
                                                        } else {
                                                            if (c8266uk2 == null) {
                                                                c8266uk2 = new C8266uk1(new AbstractC2902ai1[16]);
                                                            }
                                                            if (abstractC2902ai1B != null) {
                                                                c8266uk2.c(abstractC2902ai1B);
                                                                abstractC2902ai1B = null;
                                                            }
                                                            c8266uk2.c(abstractC2902ai4);
                                                        }
                                                    }
                                                }
                                                if (i3 == 1) {
                                                }
                                            }
                                            abstractC2902ai1B = S03.b(c8266uk2);
                                        }
                                        break;
                                    }
                                    abstractC2902ai1B = abstractC2902ai1B.T;
                                }
                            }
                        }
                    } else {
                        C8241uf0 c8241uf0 = ((b) ((C6608oa) S03.i(interfaceC0127Bf0)).getFocusOwner()).g;
                        c8241uf0.b(c8241uf0.e, interfaceC0127Bf0);
                    }
                }
            }
            if ((i & 4096) == 0 || !(abstractC2902ai1 instanceof InterfaceC6634of0)) {
                return;
            }
            InterfaceC6634of0 interfaceC6634of0 = (InterfaceC6634of0) abstractC2902ai1;
            C8241uf0 c8241uf1 = ((b) ((C6608oa) S03.i(interfaceC6634of0)).getFocusOwner()).g;
            c8241uf1.b(c8241uf1.d, interfaceC6634of0);
        }
    }

    public static final void d(AbstractC2902ai1 abstractC2902ai1) {
        if (abstractC2902ai1.a0) {
            b(abstractC2902ai1, -1, 0);
        } else {
            Cf3.d("autoInvalidateUpdatedNode called on unattached node");
            throw null;
        }
    }

    public static final int e(InterfaceC2631Zh1 interfaceC2631Zh1) {
        int i = interfaceC2631Zh1 instanceof InterfaceC9484zI0 ? 3 : 1;
        if (interfaceC2631Zh1 instanceof Z20) {
            i |= 4;
        }
        if (interfaceC2631Zh1 instanceof InterfaceC5405k42) {
            i |= 8;
        }
        if (interfaceC2631Zh1 instanceof DJ1) {
            i |= 16;
        }
        if ((interfaceC2631Zh1 instanceof InterfaceC3437ci1) || (interfaceC2631Zh1 instanceof InterfaceC4240fi1)) {
            i |= 32;
        }
        if (interfaceC2631Zh1 instanceof C0990Jn) {
            i |= MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
        }
        return interfaceC2631Zh1 instanceof InterfaceC9394yy1 ? i | 64 : i;
    }

    public static final int f(AbstractC2902ai1 abstractC2902ai1) {
        int i = abstractC2902ai1.Q;
        if (i != 0) {
            return i;
        }
        Class<?> cls = abstractC2902ai1.getClass();
        C2431Xj1 c2431Xj1 = a;
        int iC = c2431Xj1.c(cls);
        if (iC >= 0) {
            return c2431Xj1.c[iC];
        }
        int i2 = abstractC2902ai1 instanceof BI0 ? 3 : 1;
        if (abstractC2902ai1 instanceof InterfaceC2722a30) {
            i2 |= 4;
        }
        if (abstractC2902ai1 instanceof InterfaceC5941m42) {
            i2 |= 8;
        }
        if (abstractC2902ai1 instanceof CJ1) {
            i2 |= 16;
        }
        if (abstractC2902ai1 instanceof InterfaceC3972ei1) {
            i2 |= 32;
        }
        if (abstractC2902ai1 instanceof InterfaceC9662zy1) {
            i2 |= 64;
        }
        if (abstractC2902ai1 instanceof InterfaceC7340rI0) {
            i2 |= 128;
        }
        if (abstractC2902ai1 instanceof InterfaceC7202qm0) {
            i2 |= MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
        }
        if (abstractC2902ai1 instanceof C0751Hf0) {
            i2 |= 1024;
        }
        if (abstractC2902ai1 instanceof InterfaceC0127Bf0) {
            i2 |= 2048;
        }
        if (abstractC2902ai1 instanceof InterfaceC6634of0) {
            i2 |= 4096;
        }
        if (abstractC2902ai1 instanceof OF0) {
            i2 |= 8192;
        }
        if (abstractC2902ai1 instanceof NW1) {
            i2 |= 16384;
        }
        if (abstractC2902ai1 instanceof InterfaceC9247yQ) {
            i2 |= 32768;
        }
        int i3 = abstractC2902ai1 instanceof InterfaceC3047bF2 ? 262144 | i2 : i2;
        c2431Xj1.f(i3, cls);
        return i3;
    }

    public static final int g(AbstractC2902ai1 abstractC2902ai1) {
        if (!(abstractC2902ai1 instanceof AbstractC5260jY)) {
            return f(abstractC2902ai1);
        }
        AbstractC5260jY abstractC5260jY = (AbstractC5260jY) abstractC2902ai1;
        int iG = abstractC5260jY.b0;
        for (AbstractC2902ai1 abstractC2902ai2 = abstractC5260jY.c0; abstractC2902ai2 != null; abstractC2902ai2 = abstractC2902ai2.T) {
            iG |= g(abstractC2902ai2);
        }
        return iG;
    }

    public static final boolean h(int i) {
        return (i & 128) != 0;
    }
}
