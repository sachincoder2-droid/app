package defpackage;

import android.content.Context;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: Ew2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0509Ew2 {
    public static final C0509Ew2 a = new C0509Ew2();
    public static final C0772Hk1 b = AbstractC9162y53.a();
    public static final C2544Yl2 c;
    public static final C2544Yl2 d;
    public static volatile boolean e;
    public static boolean f;

    static {
        C2544Yl2 c2544Yl2A = U63.a(Q50.O);
        c = c2544Yl2A;
        d = c2544Yl2A;
    }

    public static QO0 c(C0717Gw2 c0717Gw2) {
        QO0 qo0;
        synchronized (c0717Gw2) {
            try {
                C6708ow2 c6708ow2I = c0717Gw2.k.i(SystemClock.elapsedRealtime() - c0717Gw2.j);
                long j = c0717Gw2.i;
                String str = c0717Gw2.c.O;
                String str2 = c0717Gw2.x;
                List list = (List) c0717Gw2.A.getValue();
                String strB = AbstractC9355yo2.b(c0717Gw2.B);
                String lowerCase = AbstractC9355yo2.o(c0717Gw2.C).toLowerCase(Locale.ROOT);
                Integer num = c0717Gw2.m;
                Long l = c0717Gw2.n;
                long j2 = c0717Gw2.i;
                ZB0 zb0O = AbstractC9316yf3.o(0, c6708ow2I.a());
                ArrayList arrayList = new ArrayList(AbstractC7088qM.r(zb0O, 10));
                YB0 it = zb0O.iterator();
                while (it.Q) {
                    arrayList.add(c6708ow2I.c(it.a()));
                }
                qo0 = new QO0(j, str, str2, list, strB, lowerCase, num, l, j2, arrayList, (List) ((C5911ly1) c0717Gw2.z.getValue()).P, c6708ow2I.e);
            } catch (Throwable th) {
                throw th;
            }
        }
        return qo0;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00a5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [QO0] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v3, types: [QO0] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3, types: [QO0] */
    /* JADX WARN: Type inference failed for: r12v7 */
    public final Object a(InterfaceC4174fU interfaceC4174fU, QO0 qo0, Context context) throws Throwable {
        C0093Aw2 c0093Aw2;
        ?? r11;
        InterfaceC0460Ek1 interfaceC0460Ek1;
        Object objH;
        Context context2;
        ?? r12;
        InterfaceC0460Ek1 interfaceC0460Ek2;
        ExecutorC8203uX executorC8203uX;
        C0197Bw2 c0197Bw2;
        InterfaceC0460Ek1 interfaceC0460Ek3;
        if (interfaceC4174fU instanceof C0093Aw2) {
            c0093Aw2 = (C0093Aw2) interfaceC4174fU;
            int i = c0093Aw2.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0093Aw2.W = i - Integer.MIN_VALUE;
            } else {
                c0093Aw2 = new C0093Aw2(this, interfaceC4174fU);
            }
        } else {
            c0093Aw2 = new C0093Aw2(this, interfaceC4174fU);
        }
        Object obj = c0093Aw2.U;
        XU xu = XU.O;
        int i2 = c0093Aw2.W;
        UG2 ug2 = UG2.a;
        try {
            try {
                if (i2 != 0) {
                    if (i2 == 1) {
                        InterfaceC0460Ek1 interfaceC0460Ek4 = c0093Aw2.T;
                        QO0 qo1 = c0093Aw2.S;
                        Context context3 = (Context) c0093Aw2.R;
                        Gg3.i(obj);
                        interfaceC0460Ek1 = interfaceC0460Ek4;
                        r11 = qo1;
                        context = context3;
                    } else if (i2 == 2) {
                        InterfaceC0460Ek1 interfaceC0460Ek5 = c0093Aw2.T;
                        QO0 qo2 = c0093Aw2.S;
                        context2 = (Context) c0093Aw2.R;
                        Gg3.i(obj);
                        interfaceC0460Ek2 = interfaceC0460Ek5;
                        r12 = qo2;
                        executorC8203uX = AbstractC5651l00.b;
                        c0197Bw2 = new C0197Bw2(null, r12, context2);
                        c0093Aw2.R = interfaceC0460Ek2;
                        c0093Aw2.S = null;
                        c0093Aw2.T = null;
                        c0093Aw2.W = 3;
                        interfaceC0460Ek3 = interfaceC0460Ek2;
                        if (AbstractC5030if3.h(executorC8203uX, c0197Bw2, c0093Aw2) == xu) {
                            return xu;
                        }
                    } else {
                        if (i2 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        InterfaceC0460Ek1 interfaceC0460Ek6 = (InterfaceC0460Ek1) c0093Aw2.R;
                        Gg3.i(obj);
                        interfaceC0460Ek3 = interfaceC0460Ek6;
                    }
                    ((C0772Hk1) interfaceC0460Ek3).f(null);
                    return ug2;
                }
                Gg3.i(obj);
                C0772Hk1 c0772Hk1 = b;
                c0093Aw2.R = context;
                c0093Aw2.S = qo0;
                c0093Aw2.T = c0772Hk1;
                c0093Aw2.W = 1;
                Object objD = c0772Hk1.d(c0093Aw2, null);
                interfaceC0460Ek1 = c0772Hk1;
                r11 = qo0;
                if (objD == xu) {
                    return xu;
                }
                c0093Aw2.R = context;
                c0093Aw2.S = r11;
                c0093Aw2.T = interfaceC0460Ek1;
                c0093Aw2.W = 2;
                if (e || (objH = AbstractC5030if3.h(AbstractC5651l00.b, new C0405Dw2(context, null), c0093Aw2)) != xu) {
                    objH = ug2;
                }
                if (objH == xu) {
                    return xu;
                }
                context2 = context;
                r12 = r11;
                interfaceC0460Ek2 = interfaceC0460Ek1;
                executorC8203uX = AbstractC5651l00.b;
                c0197Bw2 = new C0197Bw2(null, r12, context2);
                c0093Aw2.R = interfaceC0460Ek2;
                c0093Aw2.S = null;
                c0093Aw2.T = null;
                c0093Aw2.W = 3;
                interfaceC0460Ek3 = interfaceC0460Ek2;
                if (AbstractC5030if3.h(executorC8203uX, c0197Bw2, c0093Aw2) == xu) {
                    return xu;
                }
                ((C0772Hk1) interfaceC0460Ek3).f(null);
                return ug2;
            } catch (Throwable th) {
                qo0 = interfaceC0460Ek1;
                th = th;
                ((C0772Hk1) qo0).f(null);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(Context context, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C0301Cw2 c0301Cw2;
        C0772Hk1 c0772Hk1;
        Throwable th;
        InterfaceC0460Ek1 interfaceC0460Ek1;
        Object objH;
        if (interfaceC4174fU instanceof C0301Cw2) {
            c0301Cw2 = (C0301Cw2) interfaceC4174fU;
            int i = c0301Cw2.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0301Cw2.V = i - Integer.MIN_VALUE;
            } else {
                c0301Cw2 = new C0301Cw2(this, interfaceC4174fU);
            }
        } else {
            c0301Cw2 = new C0301Cw2(this, interfaceC4174fU);
        }
        Object obj = c0301Cw2.T;
        XU xu = XU.O;
        int i2 = c0301Cw2.V;
        UG2 ug2 = UG2.a;
        try {
            if (i2 == 0) {
                Gg3.i(obj);
                c0772Hk1 = b;
                c0301Cw2.R = context;
                c0301Cw2.S = c0772Hk1;
                c0301Cw2.V = 1;
                if (c0772Hk1.d(c0301Cw2, null) == xu) {
                    return xu;
                }
            } else {
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC0460Ek1 = (InterfaceC0460Ek1) c0301Cw2.R;
                    try {
                        Gg3.i(obj);
                        ((C0772Hk1) interfaceC0460Ek1).f(null);
                        return ug2;
                    } catch (Throwable th2) {
                        th = th2;
                        ((C0772Hk1) interfaceC0460Ek1).f(null);
                        throw th;
                    }
                }
                C0772Hk1 c0772Hk2 = c0301Cw2.S;
                Context context2 = (Context) c0301Cw2.R;
                Gg3.i(obj);
                c0772Hk1 = c0772Hk2;
                context = context2;
            }
            c0301Cw2.R = c0772Hk1;
            c0301Cw2.S = null;
            c0301Cw2.V = 2;
            if (e || (objH = AbstractC5030if3.h(AbstractC5651l00.b, new C0405Dw2(context, null), c0301Cw2)) != xu) {
                objH = ug2;
            }
            if (objH == xu) {
                return xu;
            }
            interfaceC0460Ek1 = c0772Hk1;
            ((C0772Hk1) interfaceC0460Ek1).f(null);
            return ug2;
        } catch (Throwable th3) {
            C0772Hk1 c0772Hk3 = c0772Hk1;
            th = th3;
            interfaceC0460Ek1 = c0772Hk3;
            ((C0772Hk1) interfaceC0460Ek1).f(null);
            throw th;
        }
    }
}
