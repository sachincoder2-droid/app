package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: fB, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4098fB {
    public static final C4098fB a = new C4098fB();
    public static final EnumC4366gB b = EnumC4366gB.HARD;
    public static volatile C2921an c = C2921an.b0;
    public static volatile long d = 900;
    public static final C3639dU e = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.a));
    public static final C0772Hk1 f = AbstractC9162y53.a();
    public static final XW2 g = AbstractC9048xf3.b(System.nanoTime());
    public static final C2544Yl2 h;
    public static final ZN1 i;
    public static C8655wC j;
    public static IA k;
    public static boolean l;
    public static C6879pa2 m;
    public static C6879pa2 n;
    public static int o;
    public static C7147qa2 p;
    public static long q;
    public static long r;
    public static long s;
    public static C2020Tk2 t;
    public static final C2544Yl2 u;
    public static final HC v;
    public static C2020Tk2 w;
    public static volatile long x;

    static {
        C2544Yl2 c2544Yl2A = U63.a(new MA(false, null, 0, EnumC4366gB.MEDIUM, false, null, null, -1, null, 0, 0, 0L));
        h = c2544Yl2A;
        i = new ZN1(c2544Yl2A);
        k = new IA();
        o = -1;
        r = 1L;
        u = U63.a(0);
        v = new HC();
    }

    public static Object d(AbstractC4710hU abstractC4710hU) {
        C8655wC c8655wC = j;
        UG2 ug2 = UG2.a;
        if (c8655wC == null) {
            return ug2;
        }
        Object objH = AbstractC5030if3.h(AbstractC5651l00.b, new RA(c8655wC, k, null), abstractC4710hU);
        return objH == XU.O ? objH : ug2;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0026  */
    public static void e() {
        C6879pa2 c6879pa2;
        long j2 = s + 1;
        s = j2;
        boolean z = j != null;
        IA ia = k;
        C8387vC c8387vC = ia.c;
        boolean z2 = l;
        C6879pa2 c6879pa3 = m;
        C6879pa2 c6879pa4 = n;
        if (c8387vC != null) {
            if (c8387vC.h == o) {
                c6879pa2 = c6879pa4;
            } else {
                c6879pa2 = null;
            }
        } else {
            c6879pa2 = null;
        }
        MA ma = new MA(z, c8387vC, ia.b, ia.a, z2, c6879pa3, c6879pa2, o, p, ia.d, ia.e, j2);
        C2544Yl2 c2544Yl2 = h;
        c2544Yl2.getClass();
        c2544Yl2.j(null, ma);
    }

    public static void k() {
        C2020Tk2 c2020Tk2 = t;
        if (c2020Tk2 == null || !c2020Tk2.c()) {
            t = AbstractC5030if3.f(e, null, 0, new C3028bB(2, null), 3);
        }
    }

    public static Object n(InterfaceC4174fU interfaceC4174fU) {
        Object objB;
        long jCurrentTimeMillis = q - System.currentTimeMillis();
        return (jCurrentTimeMillis <= 0 || (objB = R03.b(jCurrentTimeMillis + ((long) 250), interfaceC4174fU)) != XU.O) ? UG2.a : objB;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object a(C4102fC c4102fC, int i2, boolean z, InterfaceC4174fU interfaceC4174fU) {
        NA na;
        C4098fB c4098fB;
        int i3;
        int i4;
        long j2;
        EnumC4366gB enumC4366gB;
        int i5;
        C8387vC c8387vC;
        int i6;
        if (interfaceC4174fU instanceof NA) {
            na = (NA) interfaceC4174fU;
            int i7 = na.U;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                na.U = i7 - Integer.MIN_VALUE;
            } else {
                na = new NA(this, interfaceC4174fU);
            }
        } else {
            na = new NA(this, interfaceC4174fU);
        }
        Object obj = na.S;
        XU xu = XU.O;
        int i8 = na.U;
        if (i8 == 0) {
            Gg3.i(obj);
            long j3 = r;
            r = 1 + j3;
            C7414ra2 c7414ra2 = c4102fC.b;
            C6879pa2 c6879pa2 = c7414ra2.b;
            C8711wQ c8711wQ = c4102fC.c;
            C7147qa2 c7147qa2 = new C7147qa2(j3, i2, c6879pa2, (ArrayList) ((List) c8711wQ.g), (ArrayList) ((List) c8711wQ.h), (ArrayList) ((List) c8711wQ.e), (ArrayList) ((List) c8711wQ.f), c7414ra2, z, (List) c8711wQ.i);
            p = c7147qa2;
            q = c7147qa2.a() + System.currentTimeMillis();
            n = null;
            o = -1;
            IA iaA = IA.a(k, null, 0, c4102fC.a, 0, 0, 0L, 59);
            C8387vC c8387vC2 = c4102fC.a;
            if (c8387vC2.b()) {
                if (c8387vC2.g == k.b) {
                    i4 = iaA.d + 1;
                    i3 = 0;
                    j2 = 0;
                    enumC4366gB = null;
                    i5 = 0;
                    c8387vC = null;
                    i6 = 55;
                } else {
                    i3 = iaA.e + 1;
                    i4 = 0;
                    j2 = 0;
                    enumC4366gB = null;
                    i5 = 0;
                    c8387vC = null;
                    i6 = 47;
                }
                iaA = IA.a(iaA, enumC4366gB, i5, c8387vC, i4, i3, j2, i6);
            }
            k = iaA;
            na.R = this;
            na.U = 1;
            if (d(na) == xu) {
                return xu;
            }
            c4098fB = this;
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c4098fB = na.R;
            Gg3.i(obj);
        }
        c4098fB.getClass();
        e();
        return UG2.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(Context context, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        OA oa;
        C4098fB c4098fB;
        InterfaceC0460Ek1 interfaceC0460Ek1;
        InterfaceC0460Ek1 interfaceC0460Ek2;
        C4098fB c4098fB2;
        C8655wC c8655wC;
        if (interfaceC4174fU instanceof OA) {
            oa = (OA) interfaceC4174fU;
            int i2 = oa.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                oa.W = i2 - Integer.MIN_VALUE;
            } else {
                oa = new OA(this, interfaceC4174fU);
            }
        } else {
            oa = new OA(this, interfaceC4174fU);
        }
        Object obj = oa.U;
        XU xu = XU.O;
        int i3 = oa.W;
        UG2 ug2 = UG2.a;
        try {
            if (i3 == 0) {
                Gg3.i(obj);
                if (((MA) h.getValue()).a) {
                    return ug2;
                }
                oa.R = this;
                oa.S = context;
                C0772Hk1 c0772Hk1 = f;
                oa.T = c0772Hk1;
                oa.W = 1;
                if (c0772Hk1.d(oa, null) == xu) {
                    return xu;
                }
                c4098fB = this;
                interfaceC0460Ek1 = c0772Hk1;
            } else {
                if (i3 != 1) {
                    if (i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c8655wC = (C8655wC) oa.T;
                    interfaceC0460Ek2 = (InterfaceC0460Ek1) oa.S;
                    c4098fB2 = oa.R;
                    try {
                        Gg3.i(obj);
                        interfaceC0460Ek2 = interfaceC0460Ek2;
                        k = (IA) obj;
                        j = c8655wC;
                        e();
                        ((C0772Hk1) interfaceC0460Ek2).f(null);
                        c4098fB2.getClass();
                        k();
                        return ug2;
                    } catch (Throwable th) {
                        th = th;
                        ((C0772Hk1) interfaceC0460Ek2).f(null);
                        throw th;
                    }
                }
                InterfaceC0460Ek1 interfaceC0460Ek3 = (InterfaceC0460Ek1) oa.T;
                Context context2 = (Context) oa.S;
                c4098fB = oa.R;
                Gg3.i(obj);
                interfaceC0460Ek1 = interfaceC0460Ek3;
                context = context2;
            }
            if (j != null) {
                ((C0772Hk1) interfaceC0460Ek1).f(null);
                return ug2;
            }
            C8655wC c8655wC2 = new C8655wC(new File(context.getApplicationContext().getFilesDir(), "carrom.json"));
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            PA pa = new PA(c8655wC2, null);
            oa.R = c4098fB;
            oa.S = interfaceC0460Ek1;
            oa.T = c8655wC2;
            oa.W = 2;
            Object objH = AbstractC5030if3.h(executorC8203uX, pa, oa);
            if (objH == xu) {
                return xu;
            }
            interfaceC0460Ek2 = interfaceC0460Ek1;
            c4098fB2 = c4098fB;
            obj = objH;
            c8655wC = c8655wC2;
            k = (IA) obj;
            j = c8655wC;
            e();
            ((C0772Hk1) interfaceC0460Ek2).f(null);
            c4098fB2.getClass();
            k();
            return ug2;
        } catch (Throwable th2) {
            th = th2;
            interfaceC0460Ek2 = interfaceC0460Ek1;
            ((C0772Hk1) interfaceC0460Ek2).f(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object c(EnumC4366gB enumC4366gB, Boolean bool, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        QA qa;
        EnumC4366gB enumC4366gB2;
        Boolean bool2;
        C0772Hk1 c0772Hk1;
        C4098fB c4098fB;
        InterfaceC0460Ek1 interfaceC0460Ek1;
        C4098fB c4098fB2;
        if (interfaceC4174fU instanceof QA) {
            qa = (QA) interfaceC4174fU;
            int i2 = qa.X;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                qa.X = i2 - Integer.MIN_VALUE;
            } else {
                qa = new QA(this, interfaceC4174fU);
            }
        } else {
            qa = new QA(this, interfaceC4174fU);
        }
        Object obj = qa.V;
        XU xu = XU.O;
        int i3 = qa.X;
        try {
            if (i3 == 0) {
                Gg3.i(obj);
                qa.R = this;
                enumC4366gB2 = enumC4366gB;
                qa.S = enumC4366gB2;
                bool2 = bool;
                qa.T = bool2;
                c0772Hk1 = f;
                qa.U = c0772Hk1;
                qa.X = 1;
                if (c0772Hk1.d(qa, null) == xu) {
                    return xu;
                }
                c4098fB = this;
            } else {
                if (i3 != 1) {
                    if (i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC0460Ek1 = (InterfaceC0460Ek1) qa.S;
                    c4098fB2 = qa.R;
                    try {
                        Gg3.i(obj);
                        e();
                        ((C0772Hk1) interfaceC0460Ek1).f(null);
                        c4098fB2.getClass();
                        k();
                        return h.getValue();
                    } catch (Throwable th) {
                        th = th;
                        ((C0772Hk1) interfaceC0460Ek1).f(null);
                        throw th;
                    }
                }
                C0772Hk1 c0772Hk2 = qa.U;
                Boolean bool3 = qa.T;
                EnumC4366gB enumC4366gB3 = (EnumC4366gB) qa.S;
                c4098fB = qa.R;
                Gg3.i(obj);
                enumC4366gB2 = enumC4366gB3;
                c0772Hk1 = c0772Hk2;
                bool2 = bool3;
            }
            C2020Tk2 c2020Tk2 = t;
            if (c2020Tk2 != null) {
                c2020Tk2.g(null);
            }
            boolean zB = AbstractC2894ag3.b(bool2, Boolean.FALSE);
            IA ia = k;
            if (enumC4366gB2 == null) {
                enumC4366gB2 = ia.a;
            }
            EnumC4366gB enumC4366gB4 = enumC4366gB2;
            List list = C4906iC.a;
            k = IA.a(ia, enumC4366gB4, zB ? 1 : 0, C4906iC.b(), 0, 0, System.currentTimeMillis(), 24);
            l = false;
            m = null;
            n = null;
            o = -1;
            p = null;
            q = 0L;
            v.c();
            qa.R = c4098fB;
            qa.S = c0772Hk1;
            qa.T = null;
            qa.U = null;
            qa.X = 2;
            if (d(qa) == xu) {
                return xu;
            }
            interfaceC0460Ek1 = c0772Hk1;
            c4098fB2 = c4098fB;
            e();
            ((C0772Hk1) interfaceC0460Ek1).f(null);
            c4098fB2.getClass();
            k();
            return h.getValue();
        } catch (Throwable th2) {
            th = th2;
            interfaceC0460Ek1 = c0772Hk1;
            ((C0772Hk1) interfaceC0460Ek1).f(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object f(InterfaceC4174fU interfaceC4174fU) throws Throwable {
        SA sa;
        InterfaceC0460Ek1 interfaceC0460Ek1;
        InterfaceC0460Ek1 interfaceC0460Ek2;
        if (interfaceC4174fU instanceof SA) {
            sa = (SA) interfaceC4174fU;
            int i2 = sa.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                sa.U = i2 - Integer.MIN_VALUE;
            } else {
                sa = new SA(this, interfaceC4174fU);
            }
        } else {
            sa = new SA(this, interfaceC4174fU);
        }
        Object obj = sa.S;
        XU xu = XU.O;
        int i3 = sa.U;
        boolean z = true;
        try {
            if (i3 == 0) {
                Gg3.i(obj);
                C0772Hk1 c0772Hk1 = f;
                sa.R = c0772Hk1;
                sa.U = 1;
                if (c0772Hk1.d(sa, null) == xu) {
                    return xu;
                }
                interfaceC0460Ek1 = c0772Hk1;
            } else {
                if (i3 != 1) {
                    if (i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC0460Ek2 = sa.R;
                    try {
                        Gg3.i(obj);
                        e();
                        Boolean boolValueOf = Boolean.valueOf(z);
                        ((C0772Hk1) interfaceC0460Ek2).f(null);
                        return boolValueOf;
                    } catch (Throwable th) {
                        th = th;
                        ((C0772Hk1) interfaceC0460Ek2).f(null);
                        throw th;
                    }
                }
                interfaceC0460Ek1 = sa.R;
                Gg3.i(obj);
            }
            C8387vC c8387vC = k.c;
            if (c8387vC == null || c8387vC.b()) {
                interfaceC0460Ek2 = interfaceC0460Ek1;
                z = false;
            } else {
                C2020Tk2 c2020Tk2 = t;
                if (c2020Tk2 != null) {
                    c2020Tk2.g(null);
                }
                IA ia = k;
                k = IA.a(ia, null, 0, null, 0, ia.e + 1, 0L, 43);
                l = false;
                m = null;
                n = null;
                p = null;
                v.c();
                sa.R = interfaceC0460Ek1;
                sa.U = 2;
                if (d(sa) == xu) {
                    return xu;
                }
                interfaceC0460Ek2 = interfaceC0460Ek1;
                e();
            }
            Boolean boolValueOf2 = Boolean.valueOf(z);
            ((C0772Hk1) interfaceC0460Ek2).f(null);
            return boolValueOf2;
        } catch (Throwable th2) {
            th = th2;
            interfaceC0460Ek2 = interfaceC0460Ek1;
            ((C0772Hk1) interfaceC0460Ek2).f(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(boolean z, InterfaceC4174fU interfaceC4174fU) {
        TA ta;
        C0772Hk1 c0772Hk1;
        if (interfaceC4174fU instanceof TA) {
            ta = (TA) interfaceC4174fU;
            int i2 = ta.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ta.V = i2 - Integer.MIN_VALUE;
            } else {
                ta = new TA(this, interfaceC4174fU);
            }
        } else {
            ta = new TA(this, interfaceC4174fU);
        }
        Object obj = ta.T;
        XU xu = XU.O;
        int i3 = ta.V;
        if (i3 == 0) {
            Gg3.i(obj);
            C0772Hk1 c0772Hk2 = f;
            ta.S = c0772Hk2;
            ta.R = z;
            ta.V = 1;
            if (c0772Hk2.d(ta, null) == xu) {
                return xu;
            }
            c0772Hk1 = c0772Hk2;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z = ta.R;
            c0772Hk1 = ta.S;
            Gg3.i(obj);
        }
        try {
            l = z;
            e();
            return UG2.a;
        } finally {
            c0772Hk1.f(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x009f A[Catch: all -> 0x00a2, TRY_LEAVE, TryCatch #0 {all -> 0x00a2, blocks: (B:34:0x0099, B:36:0x009f), top: B:47:0x0099 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:47:0x0099 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r7v1 */
    public final Object h(C6879pa2 c6879pa2, boolean z, boolean z2, InterfaceC4174fU interfaceC4174fU) {
        UA ua;
        C4098fB c4098fB;
        ?? r12;
        C0772Hk1 c0772Hk1;
        C4098fB c4098fB2;
        boolean z3;
        LA la;
        InterfaceC0035Ai0 interfaceC0035Ai0;
        if (interfaceC4174fU instanceof UA) {
            ua = (UA) interfaceC4174fU;
            int i2 = ua.Y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ua.Y = i2 - Integer.MIN_VALUE;
            } else {
                ua = new UA(this, interfaceC4174fU);
            }
        } else {
            ua = new UA(this, interfaceC4174fU);
        }
        Object obj = ua.W;
        XU xu = XU.O;
        int i3 = ua.Y;
        try {
            if (i3 != 0) {
                if (i3 == 1) {
                    boolean z4 = ua.V;
                    z = ua.U;
                    C0772Hk1 c0772Hk2 = ua.T;
                    C6879pa2 c6879pa3 = (C6879pa2) ua.S;
                    c4098fB = ua.R;
                    Gg3.i(obj);
                    r12 = z4;
                    c0772Hk1 = c0772Hk2;
                    c6879pa2 = c6879pa3;
                } else {
                    if (i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    z3 = ua.V;
                    z = ua.U;
                    InterfaceC0460Ek1 interfaceC0460Ek1 = (InterfaceC0460Ek1) ua.S;
                    c4098fB2 = ua.R;
                    Gg3.i(obj);
                    z2 = interfaceC0460Ek1;
                }
                la = (LA) obj;
                ((C0772Hk1) z2).f(null);
                if (la.a == 0 && la.b != null) {
                    if (!z) {
                        try {
                            C9203yF c9203yF = C9203yF.a;
                            interfaceC0035Ai0 = C9203yF.y;
                            if (interfaceC0035Ai0 != null) {
                                interfaceC0035Ai0.a();
                            }
                        } catch (Throwable unused) {
                        }
                    }
                    if (!z3) {
                        c4098fB2.m(la.b, z ? 3 : 1);
                    }
                    c4098fB2.getClass();
                    k();
                }
                return la;
            }
            Gg3.i(obj);
            C0772Hk1 c0772Hk3 = f;
            ua.R = this;
            ua.S = c6879pa2;
            ua.T = c0772Hk3;
            ua.U = z;
            ua.V = z2;
            ua.Y = 1;
            if (c0772Hk3.d(ua, null) == xu) {
                return xu;
            }
            c4098fB = this;
            r12 = z2;
            c0772Hk1 = c0772Hk3;
            C4098fB c4098fB3 = a;
            ua.R = c4098fB;
            ua.S = c0772Hk1;
            ua.T = null;
            ua.U = z;
            ua.V = r12;
            ua.Y = 2;
            Object objJ = c4098fB3.j(c6879pa2, z, ua);
            if (objJ == xu) {
                return xu;
            }
            c4098fB2 = c4098fB;
            ?? r7 = r12;
            obj = objJ;
            z3 = r7 == true ? 1 : 0;
            z2 = c0772Hk1;
            la = (LA) obj;
            ((C0772Hk1) z2).f(null);
            if (la.a == 0) {
                if (!z) {
                    C9203yF c9203yF2 = C9203yF.a;
                    interfaceC0035Ai0 = C9203yF.y;
                    if (interfaceC0035Ai0 != null) {
                        interfaceC0035Ai0.a();
                    }
                }
                if (!z3) {
                    c4098fB2.m(la.b, z ? 3 : 1);
                }
                c4098fB2.getClass();
                k();
            }
            return la;
        } catch (Throwable th) {
            ((C0772Hk1) z2).f(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0094  */
    /* JADX WARN: Code duplicated, block: B:30:0x009a  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:44:0x00dc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:51:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:55:0x0108 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:56:0x0109 A[PHI: r14
  0x0109: PHI (r14v16 java.lang.Object) = (r14v15 java.lang.Object), (r14v1 java.lang.Object) binds: [B:54:0x0106, B:12:0x0030] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:63:0x011e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:71:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(boolean z, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        VA va;
        C4098fB c4098fB;
        MA ma;
        C8387vC c8387vC;
        C4098fB c4098fB2;
        C8387vC c8387vC2;
        C4098fB c4098fB3;
        C4098fB c4098fB4;
        HA ha;
        if (interfaceC4174fU instanceof VA) {
            va = (VA) interfaceC4174fU;
            int i2 = va.X;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                va.X = i2 - Integer.MIN_VALUE;
            } else {
                va = new VA(this, interfaceC4174fU);
            }
        } else {
            va = new VA(this, interfaceC4174fU);
        }
        Object objH = va.V;
        XU xu = XU.O;
        switch (va.X) {
            case 0:
                Gg3.i(objH);
                va.R = this;
                va.U = z;
                va.X = 1;
                if (n(va) == xu) {
                    return xu;
                }
                c4098fB = this;
                ma = (MA) h.getValue();
                c8387vC = ma.b;
                if (c8387vC == null) {
                    return new LA(1, null, null, 14);
                }
                if (c8387vC.b()) {
                    return new LA(3, null, null, 14);
                }
                if (!ma.a()) {
                    return new LA(2, null, null, 14);
                }
                va.R = c4098fB;
                va.S = ma;
                va.T = c8387vC;
                va.U = z;
                va.X = 2;
                if (c4098fB.g(true, va) == xu) {
                    return xu;
                }
                c4098fB2 = c4098fB;
                c8387vC2 = c8387vC;
                try {
                    AX ax = AbstractC5651l00.a;
                    WA wa = new WA(c8387vC2, ma, null);
                    va.R = c4098fB2;
                    va.S = null;
                    va.T = null;
                    va.U = z;
                    va.X = 3;
                    objH = AbstractC5030if3.h(ax, wa, va);
                    if (objH == xu) {
                        return xu;
                    }
                    c4098fB4 = c4098fB2;
                    try {
                        ha = (HA) objH;
                        va.R = c4098fB4;
                        va.S = ha;
                        va.U = z;
                        va.X = 4;
                        if (c4098fB4.g(false, va) == xu) {
                            return xu;
                        }
                        if (ha == null) {
                            return new LA(2, null, null, 14);
                        }
                        va.R = null;
                        va.S = null;
                        va.X = 6;
                        objH = c4098fB4.h(ha.a, true, z, va);
                        if (objH == xu) {
                            return xu;
                        }
                        return objH;
                    } catch (Throwable th) {
                        th = th;
                        c4098fB3 = c4098fB4;
                        va.R = th;
                        va.S = null;
                        va.T = null;
                        va.X = 5;
                        if (c4098fB3.g(false, va) == xu) {
                            return xu;
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    c4098fB3 = c4098fB2;
                    va.R = th;
                    va.S = null;
                    va.T = null;
                    va.X = 5;
                    if (c4098fB3.g(false, va) == xu) {
                        return xu;
                    }
                    throw th;
                }
            case 1:
                z = va.U;
                c4098fB = (C4098fB) va.R;
                Gg3.i(objH);
                ma = (MA) h.getValue();
                c8387vC = ma.b;
                if (c8387vC == null) {
                    return new LA(1, null, null, 14);
                }
                if (c8387vC.b()) {
                    return new LA(3, null, null, 14);
                }
                if (!ma.a()) {
                    return new LA(2, null, null, 14);
                }
                va.R = c4098fB;
                va.S = ma;
                va.T = c8387vC;
                va.U = z;
                va.X = 2;
                if (c4098fB.g(true, va) == xu) {
                    return xu;
                }
                c4098fB2 = c4098fB;
                c8387vC2 = c8387vC;
                AX ax2 = AbstractC5651l00.a;
                WA wa2 = new WA(c8387vC2, ma, null);
                va.R = c4098fB2;
                va.S = null;
                va.T = null;
                va.U = z;
                va.X = 3;
                objH = AbstractC5030if3.h(ax2, wa2, va);
                if (objH == xu) {
                    return xu;
                }
                c4098fB4 = c4098fB2;
                ha = (HA) objH;
                va.R = c4098fB4;
                va.S = ha;
                va.U = z;
                va.X = 4;
                if (c4098fB4.g(false, va) == xu) {
                    return xu;
                }
                if (ha == null) {
                    return new LA(2, null, null, 14);
                }
                va.R = null;
                va.S = null;
                va.X = 6;
                objH = c4098fB4.h(ha.a, true, z, va);
                if (objH == xu) {
                    return xu;
                }
                return objH;
            case 2:
                z = va.U;
                c8387vC2 = va.T;
                ma = (MA) va.S;
                c4098fB2 = (C4098fB) va.R;
                Gg3.i(objH);
                AX ax3 = AbstractC5651l00.a;
                WA wa3 = new WA(c8387vC2, ma, null);
                va.R = c4098fB2;
                va.S = null;
                va.T = null;
                va.U = z;
                va.X = 3;
                objH = AbstractC5030if3.h(ax3, wa3, va);
                if (objH == xu) {
                    return xu;
                }
                c4098fB4 = c4098fB2;
                ha = (HA) objH;
                va.R = c4098fB4;
                va.S = ha;
                va.U = z;
                va.X = 4;
                if (c4098fB4.g(false, va) == xu) {
                    return xu;
                }
                if (ha == null) {
                    return new LA(2, null, null, 14);
                }
                va.R = null;
                va.S = null;
                va.X = 6;
                objH = c4098fB4.h(ha.a, true, z, va);
                if (objH == xu) {
                    return xu;
                }
                return objH;
            case 3:
                z = va.U;
                c4098fB3 = (C4098fB) va.R;
                try {
                    Gg3.i(objH);
                    c4098fB4 = c4098fB3;
                    ha = (HA) objH;
                    va.R = c4098fB4;
                    va.S = ha;
                    va.U = z;
                    va.X = 4;
                    if (c4098fB4.g(false, va) == xu) {
                        return xu;
                    }
                    if (ha == null) {
                        return new LA(2, null, null, 14);
                    }
                    va.R = null;
                    va.S = null;
                    va.X = 6;
                    objH = c4098fB4.h(ha.a, true, z, va);
                    if (objH == xu) {
                        return xu;
                    }
                    return objH;
                } catch (Throwable th3) {
                    th = th3;
                    va.R = th;
                    va.S = null;
                    va.T = null;
                    va.X = 5;
                    if (c4098fB3.g(false, va) == xu) {
                        return xu;
                    }
                    throw th;
                }
            case 4:
                z = va.U;
                ha = (HA) va.S;
                c4098fB4 = (C4098fB) va.R;
                Gg3.i(objH);
                if (ha == null) {
                    return new LA(2, null, null, 14);
                }
                va.R = null;
                va.S = null;
                va.X = 6;
                objH = c4098fB4.h(ha.a, true, z, va);
                if (objH == xu) {
                    return xu;
                }
                return objH;
            case 5:
                Throwable th4 = (Throwable) va.R;
                Gg3.i(objH);
                throw th4;
            case 6:
                Gg3.i(objH);
                return objH;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object j(C6879pa2 c6879pa2, boolean z, InterfaceC4174fU interfaceC4174fU) {
        XA xa;
        boolean z2;
        Object objH;
        C4098fB c4098fB;
        C4102fC c4102fC;
        if (interfaceC4174fU instanceof XA) {
            xa = (XA) interfaceC4174fU;
            int i2 = xa.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                xa.V = i2 - Integer.MIN_VALUE;
            } else {
                xa = new XA(this, interfaceC4174fU);
            }
        } else {
            xa = new XA(this, interfaceC4174fU);
        }
        Object obj = xa.T;
        XU xu = XU.O;
        int i3 = xa.V;
        int i4 = 3;
        if (i3 != 0) {
            if (i3 == 1) {
                boolean z3 = xa.S;
                c4098fB = (C4098fB) xa.R;
                Gg3.i(obj);
                objH = obj;
                z2 = z3;
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c4102fC = (C4102fC) xa.R;
                Gg3.i(obj);
            }
            return new LA(0, c4102fC.b, c4102fC.a, 8);
        }
        Gg3.i(obj);
        C8387vC c8387vC = k.c;
        if (c8387vC == null) {
            return new LA(1, null, null, 14);
        }
        if (c8387vC.b()) {
            return new LA(3, null, null, 14);
        }
        if (c8387vC.f != k.b || l || m != null) {
            return new LA(2, null, null, 14);
        }
        if (System.currentTimeMillis() < q - ((long) 50)) {
            return new LA(6, null, null, 14);
        }
        AX ax = AbstractC5651l00.a;
        YA ya = new YA(c8387vC, c6879pa2, null);
        xa.R = this;
        z2 = z;
        xa.S = z2;
        xa.V = 1;
        objH = AbstractC5030if3.h(ax, ya, xa);
        if (objH == xu) {
            return xu;
        }
        c4098fB = this;
        AbstractC4638hC abstractC4638hC = (AbstractC4638hC) objH;
        if (!(abstractC4638hC instanceof C4370gC)) {
            if (!(abstractC4638hC instanceof C4102fC)) {
                throw new C6288nN();
            }
            C4102fC c4102fC2 = (C4102fC) abstractC4638hC;
            int i5 = k.b;
            xa.R = c4102fC2;
            xa.V = 2;
            if (c4098fB.a(c4102fC2, i5, z2, xa) == xu) {
                return xu;
            }
            c4102fC = c4102fC2;
            return new LA(0, c4102fC.b, c4102fC.a, 8);
        }
        int i6 = ((C4370gC) abstractC4638hC).a;
        c4098fB.getClass();
        int iC = AbstractC0094Ax.C(i6);
        if (iC != 0) {
            if (iC == 1) {
                i4 = 2;
            } else if (iC == 2) {
                i4 = 5;
            } else {
                if (iC != 3) {
                    throw new C6288nN();
                }
                i4 = 4;
            }
        }
        return new LA(i4, null, null, 14);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00ce A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:48:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:54:0x00fe A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:59:0x010f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:60:0x0110  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object l(InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C3563dB c3563dB;
        C8387vC c8387vC;
        C4098fB c4098fB;
        MA ma;
        C4098fB c4098fB2;
        HA ha;
        C0772Hk1 c0772Hk1;
        C8387vC c8387vC2;
        InterfaceC0460Ek1 interfaceC0460Ek1;
        HA ha2;
        if (interfaceC4174fU instanceof C3563dB) {
            c3563dB = (C3563dB) interfaceC4174fU;
            int i2 = c3563dB.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c3563dB.W = i2 - Integer.MIN_VALUE;
            } else {
                c3563dB = new C3563dB(this, interfaceC4174fU);
            }
        } else {
            c3563dB = new C3563dB(this, interfaceC4174fU);
        }
        Object objH = c3563dB.U;
        XU xu = XU.O;
        int i3 = c3563dB.W;
        try {
            if (i3 == 0) {
                Gg3.i(objH);
                MA ma2 = (MA) h.getValue();
                c8387vC = ma2.b;
                if (c8387vC == null || !ma2.a()) {
                    return null;
                }
                c3563dB.R = this;
                c3563dB.S = ma2;
                c3563dB.T = c8387vC;
                c3563dB.W = 1;
                if (g(true, c3563dB) == xu) {
                    return xu;
                }
                c4098fB = this;
                ma = ma2;
            } else {
                if (i3 != 1) {
                    if (i3 == 2) {
                        c8387vC = (C8387vC) c3563dB.S;
                        c4098fB2 = (C4098fB) c3563dB.R;
                        try {
                            Gg3.i(objH);
                            ha = (HA) objH;
                            c3563dB.R = c8387vC;
                            c3563dB.S = ha;
                            c3563dB.W = 3;
                            if (c4098fB2.g(false, c3563dB) == xu) {
                                return xu;
                            }
                            if (ha == null) {
                                return ha;
                            }
                            c3563dB.R = c8387vC;
                            c3563dB.S = ha;
                            c0772Hk1 = f;
                            c3563dB.T = c0772Hk1;
                            c3563dB.W = 5;
                            if (c0772Hk1.d(c3563dB, null) == xu) {
                                return xu;
                            }
                            c8387vC2 = c8387vC;
                            interfaceC0460Ek1 = c0772Hk1;
                            ha2 = ha;
                        } catch (Throwable th) {
                            th = th;
                            c3563dB.R = th;
                            c3563dB.S = null;
                            c3563dB.T = null;
                            c3563dB.W = 4;
                            if (c4098fB2.g(false, c3563dB) == xu) {
                                return xu;
                            }
                            throw th;
                        }
                    } else if (i3 == 3) {
                        HA ha3 = (HA) c3563dB.S;
                        C8387vC c8387vC3 = (C8387vC) c3563dB.R;
                        Gg3.i(objH);
                        ha = ha3;
                        c8387vC = c8387vC3;
                        if (ha == null) {
                            return ha;
                        }
                        c3563dB.R = c8387vC;
                        c3563dB.S = ha;
                        c0772Hk1 = f;
                        c3563dB.T = c0772Hk1;
                        c3563dB.W = 5;
                        if (c0772Hk1.d(c3563dB, null) == xu) {
                            return xu;
                        }
                        c8387vC2 = c8387vC;
                        interfaceC0460Ek1 = c0772Hk1;
                        ha2 = ha;
                    } else {
                        if (i3 == 4) {
                            Throwable th2 = (Throwable) c3563dB.R;
                            Gg3.i(objH);
                            throw th2;
                        }
                        if (i3 != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        interfaceC0460Ek1 = (InterfaceC0460Ek1) c3563dB.T;
                        ha2 = (HA) c3563dB.S;
                        c8387vC2 = (C8387vC) c3563dB.R;
                        Gg3.i(objH);
                    }
                    try {
                        n = ha2.b;
                        o = c8387vC2.h;
                        e();
                        return ha2;
                    } finally {
                        ((C0772Hk1) interfaceC0460Ek1).f(null);
                    }
                }
                c8387vC = (C8387vC) c3563dB.T;
                ma = (MA) c3563dB.S;
                c4098fB = (C4098fB) c3563dB.R;
                Gg3.i(objH);
            }
            AX ax = AbstractC5651l00.a;
            C3830eB c3830eB = new C3830eB(c8387vC, ma, null);
            c3563dB.R = c4098fB;
            c3563dB.S = c8387vC;
            c3563dB.T = null;
            c3563dB.W = 2;
            objH = AbstractC5030if3.h(ax, c3830eB, c3563dB);
            if (objH == xu) {
                return xu;
            }
            c4098fB2 = c4098fB;
            ha = (HA) objH;
            c3563dB.R = c8387vC;
            c3563dB.S = ha;
            c3563dB.W = 3;
            if (c4098fB2.g(false, c3563dB) == xu) {
                return xu;
            }
            if (ha == null) {
                return ha;
            }
            c3563dB.R = c8387vC;
            c3563dB.S = ha;
            c0772Hk1 = f;
            c3563dB.T = c0772Hk1;
            c3563dB.W = 5;
            if (c0772Hk1.d(c3563dB, null) == xu) {
                return xu;
            }
            c8387vC2 = c8387vC;
            interfaceC0460Ek1 = c0772Hk1;
            ha2 = ha;
            n = ha2.b;
            o = c8387vC2.h;
            e();
            return ha2;
        } catch (Throwable th3) {
            th = th3;
            c4098fB2 = c4098fB;
            c3563dB.R = th;
            c3563dB.S = null;
            c3563dB.T = null;
            c3563dB.W = 4;
            if (c4098fB2.g(false, c3563dB) == xu) {
                return xu;
            }
            throw th;
        }
    }

    public final void m(C7414ra2 c7414ra2, int i2) {
        C8387vC c8387vC = k.c;
        if (c8387vC == null) {
            return;
        }
        v.b(Gg3.f(Gg3.j(i2, ""), c7414ra2), Gg3.g(c8387vC, k.b, null), c8387vC.b(), false);
        synchronized (this) {
            x = System.nanoTime();
            C2020Tk2 c2020Tk2 = w;
            if (c2020Tk2 == null || !c2020Tk2.c()) {
                w = AbstractC5030if3.f(e, null, 0, new C3295cB(2, null), 3);
            }
        }
    }
}
