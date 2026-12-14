package defpackage;

import android.content.Context;
import java.io.File;
import java.util.Iterator;

/* JADX INFO: renamed from: kR2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5503kR2 {
    public final Context a;
    public final WU b;
    public final InterfaceC0659Gi0 c;
    public final C6039mR2 d;
    public SD0 e;
    public volatile String f;

    public C5503kR2(Context context, WU wu, C1682Qe0 c1682Qe0) {
        this.a = context;
        this.b = wu;
        this.c = c1682Qe0;
        C7324rE0 c7324rE0 = C6039mR2.g;
        C6039mR2 c6039mR2 = C6039mR2.h;
        if (c6039mR2 == null) {
            synchronized (c7324rE0) {
                c6039mR2 = C6039mR2.h;
                if (c6039mR2 == null) {
                    c6039mR2 = new C6039mR2(new File(context.getApplicationContext().getFilesDir(), "watches.json"));
                    C6039mR2.h = c6039mR2;
                }
            }
        }
        this.d = c6039mR2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    public static final Object a(C5503kR2 c5503kR2, ZQ2 zq2, String str, InterfaceC4174fU interfaceC4174fU) {
        C3897eR2 c3897eR2;
        Object nu1;
        C3897eR2 c3897eR3;
        c5503kR2.getClass();
        if (interfaceC4174fU instanceof C3897eR2) {
            c3897eR2 = (C3897eR2) interfaceC4174fU;
            int i = c3897eR2.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                c3897eR2.T = i - Integer.MIN_VALUE;
            } else {
                c3897eR2 = new C3897eR2(c5503kR2, interfaceC4174fU);
            }
        } else {
            c3897eR2 = new C3897eR2(c5503kR2, interfaceC4174fU);
        }
        Object obj = c3897eR2.R;
        XU xu = XU.O;
        int i2 = c3897eR2.T;
        try {
            if (i2 == 0) {
                Gg3.i(obj);
                C6039mR2 c6039mR2 = c5503kR2.d;
                long j = zq2.a;
                long jCurrentTimeMillis = System.currentTimeMillis();
                synchronized (c6039mR2.b) {
                    c6039mR2.b();
                    Iterator it = c6039mR2.c.iterator();
                    int i3 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            c3897eR3 = c3897eR2;
                            i3 = -1;
                            break;
                        }
                        c3897eR3 = c3897eR2;
                        if (((ZQ2) it.next()).a == j) {
                            break;
                        }
                        i3++;
                        c3897eR2 = c3897eR3;
                    }
                    int i4 = i3;
                    if (i4 >= 0) {
                        ZQ2 zq3 = (ZQ2) c6039mR2.c.get(i4);
                        if (zq3.i) {
                            c6039mR2.c.remove(i4);
                        } else {
                            c6039mR2.c.set(i4, ZQ2.a(zq3, 0L, jCurrentTimeMillis, 511));
                        }
                        c6039mR2.c();
                    }
                }
                File file = AbstractC3806e6.a;
                AbstractC3806e6.c("WATCH fired id=" + zq2.a + " kind=" + zq2.b.O);
                InterfaceC0659Gi0 interfaceC0659Gi0 = c5503kR2.c;
                C3897eR2 c3897eR4 = c3897eR3;
                c3897eR4.T = 1;
                if (interfaceC0659Gi0.i(zq2, str, c3897eR4) == xu) {
                    return xu;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            nu1 = UG2.a;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Throwable thA = OU1.a(nu1);
        if (thA != null) {
            File file2 = AbstractC3806e6.a;
            AbstractC1258Mc0.m("WATCH announce failed: ", thA);
        }
        return UG2.a;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object b(YQ2 yq2, String str, String str2, String str3, String str4, boolean z, long j, InterfaceC4174fU interfaceC4174fU) {
        C2827aR2 c2827aR2;
        C5503kR2 c5503kR2;
        if (interfaceC4174fU instanceof C2827aR2) {
            c2827aR2 = (C2827aR2) interfaceC4174fU;
            int i = c2827aR2.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c2827aR2.U = i - Integer.MIN_VALUE;
            } else {
                c2827aR2 = new C2827aR2(this, interfaceC4174fU);
            }
        } else {
            c2827aR2 = new C2827aR2(this, interfaceC4174fU);
        }
        C2827aR2 c2827aR3 = c2827aR2;
        Object objH = c2827aR3.S;
        XU xu = XU.O;
        int i2 = c2827aR3.U;
        if (i2 == 0) {
            Gg3.i(objH);
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            C3095bR2 c3095bR2 = new C3095bR2(this, yq2, str, str2, str3, str4, z, j, null);
            c2827aR3.R = this;
            c2827aR3.U = 1;
            objH = AbstractC5030if3.h(executorC8203uX, c3095bR2, c2827aR3);
            if (objH == xu) {
                return xu;
            }
            c5503kR2 = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c5503kR2 = c2827aR3.R;
            Gg3.i(objH);
        }
        ZQ2 zq2 = (ZQ2) objH;
        File file = AbstractC3806e6.a;
        StringBuilder sbL = AbstractC0094Ax.l("WATCH added id=", zq2.a, " kind=", zq2.b.O);
        sbL.append(" once=");
        sbL.append(zq2.i);
        AbstractC3806e6.c(sbL.toString());
        c5503kR2.d();
        return objH;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(String str, InterfaceC4174fU interfaceC4174fU) {
        C3362cR2 c3362cR2;
        C5503kR2 c5503kR2;
        if (interfaceC4174fU instanceof C3362cR2) {
            c3362cR2 = (C3362cR2) interfaceC4174fU;
            int i = c3362cR2.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c3362cR2.U = i - Integer.MIN_VALUE;
            } else {
                c3362cR2 = new C3362cR2(this, interfaceC4174fU);
            }
        } else {
            c3362cR2 = new C3362cR2(this, interfaceC4174fU);
        }
        Object objH = c3362cR2.S;
        XU xu = XU.O;
        int i2 = c3362cR2.U;
        if (i2 == 0) {
            Gg3.i(objH);
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            C3630dR2 c3630dR2 = new C3630dR2(str, this, null);
            c3362cR2.R = this;
            c3362cR2.U = 1;
            objH = AbstractC5030if3.h(executorC8203uX, c3630dR2, c3362cR2);
            if (objH == xu) {
                return xu;
            }
            c5503kR2 = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c5503kR2 = c3362cR2.R;
            Gg3.i(objH);
        }
        ((Number) objH).intValue();
        c5503kR2.d();
        return objH;
    }

    public final void d() {
        AbstractC5030if3.f(this.b, AbstractC5651l00.b, 0, new C4969iR2(this, null), 2);
    }
}
