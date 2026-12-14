package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: renamed from: vf2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8511vf2 {
    public static final C8511vf2 a = new C8511vf2();
    public static final C3639dU b = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.a));
    public static final C0772Hk1 c = AbstractC9162y53.a();
    public static final C2544Yl2 d;
    public static final ZN1 e;
    public static C5034ig2 f;
    public static C3423cf2 g;
    public static C3696dg2 h;
    public static HashSet i;
    public static long j;
    public static C2020Tk2 k;
    public static boolean l;
    public static long m;
    public static final XW2 n;
    public static final C2544Yl2 o;
    public static final C5294jf0 p;
    public static C2020Tk2 q;
    public static volatile long r;
    public static final List s;
    public static long t;

    static {
        C2544Yl2 c2544Yl2A = U63.a(new C4494gf2(false, false, null, Q50.O, V50.O, 0L, false, new C4767hg2(0, 0), 0L));
        d = c2544Yl2A;
        e = new ZN1(c2544Yl2A);
        g = new C3423cf2();
        i = new HashSet();
        n = AbstractC9048xf3.b(System.nanoTime());
        o = U63.a(0);
        p = new C5294jf0(3);
        s = AbstractC6820pM.i("snakes_roll", "snakes_status");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(boolean z, InterfaceC4174fU interfaceC4174fU) {
        C7707sf2 c7707sf2;
        C0772Hk1 c0772Hk1;
        if (interfaceC4174fU instanceof C7707sf2) {
            c7707sf2 = (C7707sf2) interfaceC4174fU;
            int i2 = c7707sf2.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c7707sf2.U = i2 - Integer.MIN_VALUE;
            } else {
                c7707sf2 = new C7707sf2(interfaceC4174fU);
            }
        } else {
            c7707sf2 = new C7707sf2(interfaceC4174fU);
        }
        Object obj = c7707sf2.T;
        Object obj2 = XU.O;
        int i3 = c7707sf2.U;
        try {
            if (i3 == 0) {
                Gg3.i(obj);
                C0772Hk1 c0772Hk2 = c;
                c7707sf2.S = c0772Hk2;
                c7707sf2.R = z;
                c7707sf2.U = 1;
                if (c0772Hk2.d(c7707sf2, null) != obj2) {
                    c0772Hk1 = c0772Hk2;
                }
                return obj2;
            }
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z = c7707sf2.R;
            c0772Hk1 = c7707sf2.S;
            Gg3.i(obj);
            if (l != z) {
                l = z;
                a.i();
            }
            obj2 = UG2.a;
            return obj2;
        } finally {
            c0772Hk1.f(null);
        }
    }

    public static void b() {
        C2020Tk2 c2020Tk2 = k;
        if (c2020Tk2 == null || !c2020Tk2.c()) {
            k = AbstractC5030if3.f(b, null, 0, new C5029if2(2, null), 3);
        }
    }

    public static void e(InterfaceC0139Bi0 interfaceC0139Bi0) {
        AbstractC5030if3.f(b, null, 0, new C6100mf2(interfaceC0139Bi0, null), 3);
    }

    public static Object g(AbstractC4710hU abstractC4710hU) {
        C5034ig2 c5034ig2 = f;
        UG2 ug2 = UG2.a;
        if (c5034ig2 == null) {
            return ug2;
        }
        Object objH = AbstractC5030if3.h(AbstractC5651l00.b, new C6636of2(c5034ig2, g, null), abstractC4710hU);
        return objH == XU.O ? objH : ug2;
    }

    public static ArrayList l(int i2) {
        ArrayList arrayList = new ArrayList(i2);
        int i3 = 0;
        while (i3 < i2) {
            arrayList.add(i3 == 0 ? new C4325g22(1) : new C4325g22(2));
            i3++;
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00b7 A[Catch: all -> 0x0038, TryCatch #1 {all -> 0x0038, blocks: (B:13:0x0033, B:35:0x00ad, B:37:0x00b7, B:38:0x00c5), top: B:47:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(Context context, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C5296jf2 c5296jf2;
        C8511vf2 c8511vf2;
        InterfaceC0460Ek1 interfaceC0460Ek1;
        InterfaceC0460Ek1 interfaceC0460Ek2;
        C8511vf2 c8511vf3;
        C5034ig2 c5034ig2;
        QX1 qx1;
        if (interfaceC4174fU instanceof C5296jf2) {
            c5296jf2 = (C5296jf2) interfaceC4174fU;
            int i2 = c5296jf2.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c5296jf2.W = i2 - Integer.MIN_VALUE;
            } else {
                c5296jf2 = new C5296jf2(this, interfaceC4174fU);
            }
        } else {
            c5296jf2 = new C5296jf2(this, interfaceC4174fU);
        }
        Object obj = c5296jf2.U;
        XU xu = XU.O;
        int i3 = c5296jf2.W;
        UG2 ug2 = UG2.a;
        try {
            if (i3 == 0) {
                Gg3.i(obj);
                if (((C4494gf2) d.getValue()).a) {
                    return ug2;
                }
                c5296jf2.R = this;
                c5296jf2.S = context;
                C0772Hk1 c0772Hk1 = c;
                c5296jf2.T = c0772Hk1;
                c5296jf2.W = 1;
                if (c0772Hk1.d(c5296jf2, null) == xu) {
                    return xu;
                }
                c8511vf2 = this;
                interfaceC0460Ek1 = c0772Hk1;
            } else {
                if (i3 != 1) {
                    if (i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c5034ig2 = (C5034ig2) c5296jf2.T;
                    interfaceC0460Ek2 = (InterfaceC0460Ek1) c5296jf2.S;
                    c8511vf3 = c5296jf2.R;
                    try {
                        Gg3.i(obj);
                        interfaceC0460Ek2 = interfaceC0460Ek2;
                        C3423cf2 c3423cf2 = (C3423cf2) obj;
                        f = c5034ig2;
                        g = c3423cf2;
                        qx1 = c3423cf2.a;
                        if (qx1 != null) {
                            h = C1799Rh1.x(qx1.a, qx1.b);
                            j = qx1.c;
                        }
                        a.i();
                        ((C0772Hk1) interfaceC0460Ek2).f(null);
                        c8511vf3.getClass();
                        b();
                        return ug2;
                    } catch (Throwable th) {
                        th = th;
                        ((C0772Hk1) interfaceC0460Ek2).f(null);
                        throw th;
                    }
                }
                InterfaceC0460Ek1 interfaceC0460Ek3 = (InterfaceC0460Ek1) c5296jf2.T;
                Context context2 = (Context) c5296jf2.S;
                c8511vf2 = c5296jf2.R;
                Gg3.i(obj);
                interfaceC0460Ek1 = interfaceC0460Ek3;
                context = context2;
            }
            if (f != null) {
                ((C0772Hk1) interfaceC0460Ek1).f(null);
                return ug2;
            }
            C5034ig2 c5034ig3 = new C5034ig2(new File(context.getApplicationContext().getFilesDir(), "snakes.json"));
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            C5564kf2 c5564kf2 = new C5564kf2(c5034ig3, null);
            c5296jf2.R = c8511vf2;
            c5296jf2.S = interfaceC0460Ek1;
            c5296jf2.T = c5034ig3;
            c5296jf2.W = 2;
            Object objH = AbstractC5030if3.h(executorC8203uX, c5564kf2, c5296jf2);
            if (objH == xu) {
                return xu;
            }
            interfaceC0460Ek2 = interfaceC0460Ek1;
            c8511vf3 = c8511vf2;
            obj = objH;
            c5034ig2 = c5034ig3;
            C3423cf2 c3423cf3 = (C3423cf2) obj;
            f = c5034ig2;
            g = c3423cf3;
            qx1 = c3423cf3.a;
            if (qx1 != null) {
                h = C1799Rh1.x(qx1.a, qx1.b);
                j = qx1.c;
            }
            a.i();
            ((C0772Hk1) interfaceC0460Ek2).f(null);
            c8511vf3.getClass();
            b();
            return ug2;
        } catch (Throwable th2) {
            th = th2;
            interfaceC0460Ek2 = interfaceC0460Ek1;
            ((C0772Hk1) interfaceC0460Ek2).f(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(InterfaceC4174fU interfaceC4174fU) {
        C5832lf2 c5832lf2;
        C0772Hk1 c0772Hk1;
        if (interfaceC4174fU instanceof C5832lf2) {
            c5832lf2 = (C5832lf2) interfaceC4174fU;
            int i2 = c5832lf2.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c5832lf2.U = i2 - Integer.MIN_VALUE;
            } else {
                c5832lf2 = new C5832lf2(this, interfaceC4174fU);
            }
        } else {
            c5832lf2 = new C5832lf2(this, interfaceC4174fU);
        }
        Object obj = c5832lf2.S;
        XU xu = XU.O;
        int i3 = c5832lf2.U;
        if (i3 == 0) {
            Gg3.i(obj);
            C0772Hk1 c0772Hk2 = c;
            c5832lf2.R = c0772Hk2;
            c5832lf2.U = 1;
            if (c0772Hk2.d(c5832lf2, null) == xu) {
                return xu;
            }
            c0772Hk1 = c0772Hk2;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0772Hk1 = c5832lf2.R;
            Gg3.i(obj);
        }
        try {
            if (g.a == null) {
                h = null;
                a.i();
            }
            return UG2.a;
        } finally {
            c0772Hk1.f(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(int i2, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C6368nf2 c6368nf2;
        InterfaceC0460Ek1 interfaceC0460Ek1;
        Throwable th;
        InterfaceC0460Ek1 interfaceC0460Ek2;
        if (interfaceC4174fU instanceof C6368nf2) {
            c6368nf2 = (C6368nf2) interfaceC4174fU;
            int i3 = c6368nf2.V;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c6368nf2.V = i3 - Integer.MIN_VALUE;
            } else {
                c6368nf2 = new C6368nf2(this, interfaceC4174fU);
            }
        } else {
            c6368nf2 = new C6368nf2(this, interfaceC4174fU);
        }
        Object obj = c6368nf2.T;
        XU xu = XU.O;
        int i4 = c6368nf2.V;
        C8511vf2 c8511vf2 = a;
        try {
            if (i4 == 0) {
                Gg3.i(obj);
                C0772Hk1 c0772Hk1 = c;
                c6368nf2.S = c0772Hk1;
                c6368nf2.R = i2;
                c6368nf2.V = 1;
                Object objD = c0772Hk1.d(c6368nf2, null);
                interfaceC0460Ek1 = c0772Hk1;
                if (objD == xu) {
                    return xu;
                }
            } else {
                if (i4 != 1) {
                    if (i4 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC0460Ek2 = c6368nf2.S;
                    try {
                        Gg3.i(obj);
                        interfaceC0460Ek2 = interfaceC0460Ek2;
                        c8511vf2.i();
                        C4499gg2 c4499gg2 = h.a;
                        ((C0772Hk1) interfaceC0460Ek2).f(null);
                        return c4499gg2;
                    } catch (Throwable th2) {
                        th = th2;
                        ((C0772Hk1) interfaceC0460Ek2).f(null);
                        throw th;
                    }
                }
                i2 = c6368nf2.R;
                InterfaceC0460Ek1 interfaceC0460Ek3 = c6368nf2.S;
                Gg3.i(obj);
                interfaceC0460Ek1 = interfaceC0460Ek3;
            }
            int i5 = AbstractC9316yf3.i(i2, 2, 4);
            C2020Tk2 c2020Tk2 = k;
            if (c2020Tk2 != null) {
                c2020Tk2.g(null);
            }
            l = false;
            p.c();
            long jCurrentTimeMillis = System.currentTimeMillis();
            C3423cf2 c3423cf2 = g;
            Q50 q50 = Q50.O;
            g = C3423cf2.a(c3423cf2, new QX1(i5, jCurrentTimeMillis, q50));
            h = C1799Rh1.x(i5, q50);
            i = new HashSet();
            j = jCurrentTimeMillis;
            c6368nf2.S = interfaceC0460Ek1;
            c6368nf2.V = 2;
            if (g(c6368nf2) == xu) {
                return xu;
            }
            interfaceC0460Ek2 = interfaceC0460Ek1;
            c8511vf2.i();
            C4499gg2 c4499gg3 = h.a;
            ((C0772Hk1) interfaceC0460Ek2).f(null);
            return c4499gg3;
        } catch (Throwable th3) {
            InterfaceC0460Ek1 interfaceC0460Ek4 = interfaceC0460Ek1;
            th = th3;
            interfaceC0460Ek2 = interfaceC0460Ek4;
            ((C0772Hk1) interfaceC0460Ek2).f(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(QX1 qx1, C3696dg2 c3696dg2, int i2, boolean z, InterfaceC4174fU interfaceC4174fU) {
        C6904pf2 c6904pf2;
        C3423cf2 c3423cf2A;
        C8511vf2 c8511vf2;
        C4499gg2 c4499gg2;
        C7739sm2 c7739sm2;
        if (interfaceC4174fU instanceof C6904pf2) {
            c6904pf2 = (C6904pf2) interfaceC4174fU;
            int i3 = c6904pf2.X;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c6904pf2.X = i3 - Integer.MIN_VALUE;
            } else {
                c6904pf2 = new C6904pf2(this, interfaceC4174fU);
            }
        } else {
            c6904pf2 = new C6904pf2(this, interfaceC4174fU);
        }
        Object obj = c6904pf2.V;
        XU xu = XU.O;
        int i4 = c6904pf2.X;
        if (i4 == 0) {
            Gg3.i(obj);
            C4499gg2 c4499gg3 = c3696dg2.a;
            A03 a03E = C1799Rh1.e(c4499gg3, i2, null);
            C3161bg2 c3161bg2 = a03E instanceof C3161bg2 ? (C3161bg2) a03E : null;
            if (c3161bg2 == null) {
                return new C3958ef2(3);
            }
            ArrayList arrayListD0 = AbstractC6552oM.d0(new Integer(i2), qx1.b);
            List list = c3696dg2.b;
            if (z) {
                i.add(new Integer(list.size()));
            }
            C7739sm2 c7739sm3 = c3161bg2.b;
            h = new C3696dg2(c7739sm3.j, AbstractC6552oM.d0(c7739sm3, list), true);
            if (c7739sm3.i) {
                C3423cf2 c3423cf2 = g;
                C4767hg2 c4767hg2 = c3423cf2.b;
                C4767hg2 c4767hg3 = new C4767hg2(c4767hg2.a + 1, c4767hg2.b + (c7739sm3.a == 0 ? 1 : 0));
                c3423cf2.getClass();
                c3423cf2A = new C3423cf2(null, c4767hg3);
            } else {
                c3423cf2A = C3423cf2.a(g, new QX1(qx1.a, qx1.c, arrayListD0));
            }
            g = c3423cf2A;
            c6904pf2.R = this;
            c6904pf2.S = c4499gg3;
            c6904pf2.T = c7739sm3;
            c6904pf2.U = z;
            c6904pf2.X = 1;
            if (g(c6904pf2) == xu) {
                return xu;
            }
            c8511vf2 = this;
            c4499gg2 = c4499gg3;
            c7739sm2 = c7739sm3;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z = c6904pf2.U;
            c7739sm2 = c6904pf2.T;
            c4499gg2 = c6904pf2.S;
            c8511vf2 = c6904pf2.R;
            Gg3.i(obj);
        }
        c8511vf2.i();
        return new C3691df2(c7739sm2, c4499gg2, l(c4499gg2.a), z);
    }

    public final synchronized void i() {
        m++;
        C3696dg2 c3696dg2 = h;
        C2544Yl2 c2544Yl2 = d;
        boolean z = g.a != null;
        C4499gg2 c4499gg2 = c3696dg2 != null ? c3696dg2.a : null;
        List list = c3696dg2 != null ? c3696dg2.b : null;
        if (list == null) {
            list = Q50.O;
        }
        C4494gf2 c4494gf2 = new C4494gf2(true, z, c4499gg2, list, AbstractC6552oM.t0(i), j, l, g.b, m);
        c2544Yl2.getClass();
        c2544Yl2.j(null, c4494gf2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C7172qf2 c7172qf2;
        InterfaceC0460Ek1 interfaceC0460Ek1;
        InterfaceC0460Ek1 interfaceC0460Ek2;
        Throwable th;
        InterfaceC0460Ek1 interfaceC0460Ek3;
        if (interfaceC4174fU instanceof C7172qf2) {
            c7172qf2 = (C7172qf2) interfaceC4174fU;
            int i2 = c7172qf2.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c7172qf2.U = i2 - Integer.MIN_VALUE;
            } else {
                c7172qf2 = new C7172qf2(this, interfaceC4174fU);
            }
        } else {
            c7172qf2 = new C7172qf2(this, interfaceC4174fU);
        }
        Object obj = c7172qf2.S;
        XU xu = XU.O;
        int i3 = c7172qf2.U;
        C8511vf2 c8511vf2 = a;
        boolean z = true;
        try {
            if (i3 == 0) {
                Gg3.i(obj);
                C0772Hk1 c0772Hk1 = c;
                c7172qf2.R = c0772Hk1;
                c7172qf2.U = 1;
                Object objD = c0772Hk1.d(c7172qf2, null);
                interfaceC0460Ek1 = c0772Hk1;
                if (objD == xu) {
                    return xu;
                }
            } else {
                if (i3 != 1) {
                    if (i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC0460Ek2 = c7172qf2.R;
                    try {
                        Gg3.i(obj);
                        interfaceC0460Ek3 = interfaceC0460Ek2;
                        c8511vf2.i();
                        interfaceC0460Ek2 = interfaceC0460Ek3;
                        Boolean boolValueOf = Boolean.valueOf(z);
                        ((C0772Hk1) interfaceC0460Ek2).f(null);
                        return boolValueOf;
                    } catch (Throwable th2) {
                        th = th2;
                        ((C0772Hk1) interfaceC0460Ek2).f(null);
                        throw th;
                    }
                }
                InterfaceC0460Ek1 interfaceC0460Ek4 = c7172qf2.R;
                Gg3.i(obj);
                interfaceC0460Ek1 = interfaceC0460Ek4;
            }
            if (g.a == null) {
                interfaceC0460Ek2 = interfaceC0460Ek1;
                z = false;
            } else {
                C2020Tk2 c2020Tk2 = k;
                if (c2020Tk2 != null) {
                    c2020Tk2.g(null);
                }
                l = false;
                p.c();
                g = C3423cf2.a(g, null);
                h = null;
                c7172qf2.R = interfaceC0460Ek1;
                c7172qf2.U = 2;
                if (g(c7172qf2) == xu) {
                    return xu;
                }
                interfaceC0460Ek3 = interfaceC0460Ek1;
                c8511vf2.i();
                interfaceC0460Ek2 = interfaceC0460Ek3;
            }
            Boolean boolValueOf2 = Boolean.valueOf(z);
            ((C0772Hk1) interfaceC0460Ek2).f(null);
            return boolValueOf2;
        } catch (Throwable th3) {
            interfaceC0460Ek2 = interfaceC0460Ek1;
            th = th3;
            ((C0772Hk1) interfaceC0460Ek2).f(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d5 A[Catch: all -> 0x00d8, TRY_LEAVE, TryCatch #3 {all -> 0x00d8, blocks: (B:49:0x00cf, B:51:0x00d5), top: B:70:0x00cf }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00df  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:70:0x00cf A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object k(EnumC4762hf2 enumC4762hf2, boolean z, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C7439rf2 c7439rf2;
        boolean z2;
        C8511vf2 c8511vf2;
        InterfaceC0460Ek1 interfaceC0460Ek1;
        InterfaceC0460Ek1 interfaceC0460Ek2;
        C3696dg2 c3696dg2;
        C8511vf2 c8511vf3;
        EnumC4762hf2 enumC4762hf3;
        AbstractC4226ff2 c3958ef2;
        InterfaceC0460Ek1 interfaceC0460Ek3;
        InterfaceC0035Ai0 interfaceC0035Ai0;
        long jCurrentTimeMillis;
        if (interfaceC4174fU instanceof C7439rf2) {
            c7439rf2 = (C7439rf2) interfaceC4174fU;
            int i2 = c7439rf2.X;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c7439rf2.X = i2 - Integer.MIN_VALUE;
            } else {
                c7439rf2 = new C7439rf2(this, interfaceC4174fU);
            }
        } else {
            c7439rf2 = new C7439rf2(this, interfaceC4174fU);
        }
        C7439rf2 c7439rf3 = c7439rf2;
        Object obj = c7439rf3.V;
        XU xu = XU.O;
        int i3 = c7439rf3.X;
        try {
            if (i3 == 0) {
                Gg3.i(obj);
                C0772Hk1 c0772Hk1 = c;
                c7439rf3.R = this;
                c7439rf3.S = enumC4762hf2;
                c7439rf3.T = c0772Hk1;
                c7439rf3.U = z;
                c7439rf3.X = 1;
                if (c0772Hk1.d(c7439rf3, null) == xu) {
                    return xu;
                }
                z2 = z;
                c8511vf2 = this;
                interfaceC0460Ek1 = c0772Hk1;
            } else {
                if (i3 != 1) {
                    if (i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC0460Ek2 = c7439rf3.T;
                    enumC4762hf3 = c7439rf3.S;
                    c8511vf3 = c7439rf3.R;
                    try {
                        Gg3.i(obj);
                        interfaceC0460Ek2 = interfaceC0460Ek2;
                        AbstractC4226ff2 abstractC4226ff2 = (AbstractC4226ff2) obj;
                        interfaceC0460Ek3 = interfaceC0460Ek2;
                        enumC4762hf2 = enumC4762hf3;
                        c8511vf2 = c8511vf3;
                        c3958ef2 = abstractC4226ff2;
                        ((C0772Hk1) interfaceC0460Ek3).f(null);
                        if (c3958ef2 instanceof C3691df2) {
                            if (enumC4762hf2 == EnumC4762hf2.O) {
                                try {
                                    C9203yF c9203yF = C9203yF.a;
                                    interfaceC0035Ai0 = C9203yF.y;
                                    if (interfaceC0035Ai0 != null) {
                                        interfaceC0035Ai0.a();
                                    }
                                } catch (Throwable unused) {
                                }
                                c8511vf2.n((C3691df2) c3958ef2);
                            } else {
                                p.c();
                            }
                            c8511vf2.getClass();
                            jCurrentTimeMillis = System.currentTimeMillis();
                            if (jCurrentTimeMillis - t >= 60000) {
                                t = jCurrentTimeMillis;
                                try {
                                    C7051qC2 c7051qC2 = C7051qC2.a;
                                    C7051qC2.a(s);
                                } catch (Throwable unused2) {
                                }
                            }
                            b();
                        }
                        return c3958ef2;
                    } catch (Throwable th) {
                        th = th;
                        ((C0772Hk1) interfaceC0460Ek2).f(null);
                        throw th;
                    }
                }
                boolean z3 = c7439rf3.U;
                InterfaceC0460Ek1 interfaceC0460Ek4 = c7439rf3.T;
                EnumC4762hf2 enumC4762hf4 = c7439rf3.S;
                C8511vf2 c8511vf4 = c7439rf3.R;
                Gg3.i(obj);
                interfaceC0460Ek1 = interfaceC0460Ek4;
                z2 = z3;
                enumC4762hf2 = enumC4762hf4;
                c8511vf2 = c8511vf4;
            }
            QX1 qx1 = g.a;
            if (qx1 == null || (c3696dg2 = h) == null) {
                c3958ef2 = new C3958ef2(1);
                interfaceC0460Ek3 = interfaceC0460Ek1;
            } else if (c3696dg2.a.b()) {
                c3958ef2 = new C3958ef2(3);
                interfaceC0460Ek3 = interfaceC0460Ek1;
            } else if (c3696dg2.a.c != 0) {
                c3958ef2 = new C3958ef2(2);
                interfaceC0460Ek3 = interfaceC0460Ek1;
            } else {
                C8511vf2 c8511vf5 = a;
                int iG = n.g(1, 7);
                c7439rf3.R = c8511vf2;
                c7439rf3.S = enumC4762hf2;
                c7439rf3.T = interfaceC0460Ek1;
                c7439rf3.X = 2;
                Object objH = c8511vf5.h(qx1, c3696dg2, iG, z2, c7439rf3);
                if (objH == xu) {
                    return xu;
                }
                c8511vf3 = c8511vf2;
                enumC4762hf3 = enumC4762hf2;
                interfaceC0460Ek2 = interfaceC0460Ek1;
                obj = objH;
                AbstractC4226ff2 abstractC4226ff3 = (AbstractC4226ff2) obj;
                interfaceC0460Ek3 = interfaceC0460Ek2;
                enumC4762hf2 = enumC4762hf3;
                c8511vf2 = c8511vf3;
                c3958ef2 = abstractC4226ff3;
            }
            ((C0772Hk1) interfaceC0460Ek3).f(null);
            if (c3958ef2 instanceof C3691df2) {
                if (enumC4762hf2 == EnumC4762hf2.O) {
                    C9203yF c9203yF2 = C9203yF.a;
                    interfaceC0035Ai0 = C9203yF.y;
                    if (interfaceC0035Ai0 != null) {
                        interfaceC0035Ai0.a();
                    }
                    c8511vf2.n((C3691df2) c3958ef2);
                } else {
                    p.c();
                }
                c8511vf2.getClass();
                jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - t >= 60000) {
                    t = jCurrentTimeMillis;
                    C7051qC2 c7051qC3 = C7051qC2.a;
                    C7051qC2.a(s);
                }
                b();
            }
            return c3958ef2;
        } catch (Throwable th2) {
            th = th2;
            interfaceC0460Ek2 = interfaceC0460Ek1;
            ((C0772Hk1) interfaceC0460Ek2).f(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object m(InterfaceC4174fU interfaceC4174fU) {
        C8243uf2 c8243uf2;
        C0772Hk1 c0772Hk1;
        if (interfaceC4174fU instanceof C8243uf2) {
            c8243uf2 = (C8243uf2) interfaceC4174fU;
            int i2 = c8243uf2.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c8243uf2.U = i2 - Integer.MIN_VALUE;
            } else {
                c8243uf2 = new C8243uf2(this, interfaceC4174fU);
            }
        } else {
            c8243uf2 = new C8243uf2(this, interfaceC4174fU);
        }
        Object obj = c8243uf2.S;
        XU xu = XU.O;
        int i3 = c8243uf2.U;
        if (i3 == 0) {
            Gg3.i(obj);
            C0772Hk1 c0772Hk2 = c;
            c8243uf2.R = c0772Hk2;
            c8243uf2.U = 1;
            if (c0772Hk2.d(c8243uf2, null) == xu) {
                return xu;
            }
            c0772Hk1 = c0772Hk2;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0772Hk1 = c8243uf2.R;
            Gg3.i(obj);
        }
        try {
            return (C4494gf2) d.getValue();
        } finally {
            c0772Hk1.f(null);
        }
    }

    public final void n(C3691df2 c3691df2) {
        p.a(c3691df2.a, c3691df2.b, c3691df2.c, c3691df2.d);
        synchronized (this) {
            r = System.nanoTime();
            C2020Tk2 c2020Tk2 = q;
            if (c2020Tk2 == null || !c2020Tk2.c()) {
                q = AbstractC5030if3.f(b, null, 0, new C7975tf2(2, null), 3);
            }
        }
    }
}
