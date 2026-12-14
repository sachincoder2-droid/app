package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.provider.Settings;
import java.io.File;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public final class M3 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P = 1;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M3(C3875eM0 c3875eM0, boolean z, SU2 su2, C4901iA2 c4901iA2, C6775pA2 c6775pA2, InterfaceC2247Vp1 interfaceC2247Vp1) {
        super(1);
        this.R = c3875eM0;
        this.Q = z;
        this.S = su2;
        this.T = c4901iA2;
        this.U = c6775pA2;
        this.V = interfaceC2247Vp1;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        AA2 aa2;
        InterfaceC7876tI0 interfaceC7876tI0;
        InterfaceC7876tI0 interfaceC7876tI1;
        switch (this.P) {
            case 0:
                Boolean bool = (Boolean) obj;
                boolean zBooleanValue = bool.booleanValue();
                ((InterfaceC6123mk1) this.T).setValue(bool);
                boolean z = this.Q;
                if (z) {
                    ((InterfaceC6123mk1) this.U).setValue(bool);
                }
                AbstractC5030if3.f((WU) this.R, null, 0, new L3((S72) this.V, zBooleanValue, z, null), 3);
                if (zBooleanValue) {
                    Context context = (Context) this.S;
                    if (!Settings.canDrawOverlays(context)) {
                        try {
                            context.startActivity(new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + context.getPackageName())).addFlags(268435456));
                            break;
                        } catch (Throwable unused) {
                        }
                    }
                }
                return UG2.a;
            case 1:
                InterfaceC7876tI0 interfaceC7876tI2 = (InterfaceC7876tI0) obj;
                C3875eM0 c3875eM0 = (C3875eM0) this.R;
                c3875eM0.h = interfaceC7876tI2;
                HA2 ha2D = c3875eM0.d();
                if (ha2D != null) {
                    ha2D.b = interfaceC7876tI2;
                }
                if (this.Q) {
                    EnumC6410np0 enumC6410np0A = c3875eM0.a();
                    EnumC6410np0 enumC6410np0 = EnumC6410np0.P;
                    C9126xy1 c9126xy1 = c3875eM0.o;
                    C6775pA2 c6775pA2 = (C6775pA2) this.U;
                    C4901iA2 c4901iA2 = (C4901iA2) this.T;
                    if (enumC6410np0A == enumC6410np0) {
                        if (((Boolean) c3875eM0.l.getValue()).booleanValue() && ((TU2) ((SU2) this.S)).a()) {
                            c4901iA2.t();
                        } else {
                            c4901iA2.m();
                        }
                        c3875eM0.m.setValue(Boolean.valueOf(AbstractC7951ta3.f(c4901iA2, true)));
                        c3875eM0.n.setValue(Boolean.valueOf(AbstractC7951ta3.f(c4901iA2, false)));
                        c9126xy1.setValue(Boolean.valueOf(SA2.b(c6775pA2.b)));
                    } else if (c3875eM0.a() == EnumC6410np0.Q) {
                        c9126xy1.setValue(Boolean.valueOf(AbstractC7951ta3.f(c4901iA2, true)));
                    }
                    AbstractC7404rY0.i(c3875eM0, c6775pA2, (InterfaceC2247Vp1) this.V);
                    HA2 ha2D2 = c3875eM0.d();
                    if (ha2D2 != null && (aa2 = c3875eM0.e) != null && c3875eM0.b() && (interfaceC7876tI0 = ha2D2.b) != null && interfaceC7876tI0.J() && (interfaceC7876tI1 = ha2D2.c) != null) {
                        C2316Wg2 c2316Wg2 = new C2316Wg2(interfaceC7876tI0, 9);
                        C6298nP1 c6298nP1E = AbstractC8363v63.e(interfaceC7876tI0);
                        C6298nP1 c6298nP1P = interfaceC7876tI0.P(interfaceC7876tI1, false);
                        if (AbstractC2894ag3.b((AA2) aa2.a.b.get(), aa2)) {
                            aa2.b.a((C6775pA2) this.U, (InterfaceC2247Vp1) this.V, ha2D2.a, c2316Wg2, c6298nP1E, c6298nP1P);
                        }
                    }
                }
                return UG2.a;
            case 2:
                C7526s00 c7526s00 = (C7526s00) obj;
                final C5766lQ1 c5766lQ1 = new C5766lQ1();
                final HK1 hk1D = new C8849ww0(1).d();
                C7575sA c7575sA = new C7575sA(1);
                c7575sA.e();
                c7575sA.f();
                final C6170mw0 c6170mw0C = c7575sA.c();
                if (this.Q) {
                    Context context2 = (Context) this.S;
                    final RunnableC6784pD runnableC6784pDB = C6014mL1.b(context2);
                    final ExecutorService executorService = (ExecutorService) this.T;
                    final C1 c1 = (C1) ((InterfaceC0139Bi0) this.V);
                    final WK1 wk1 = (WK1) this.R;
                    final InterfaceC6289nN0 interfaceC6289nN0 = (InterfaceC6289nN0) this.U;
                    runnableC6784pDB.a(new Runnable() { // from class: Ca0
                        @Override // java.lang.Runnable
                        public final void run() {
                            InterfaceFutureC7364rO0 interfaceFutureC7364rO0 = runnableC6784pDB;
                            C5766lQ1 c5766lQ2 = c5766lQ1;
                            HK1 hk1 = hk1D;
                            WK1 wk2 = wk1;
                            C6170mw0 c6170mw0 = c6170mw0C;
                            ExecutorService executorService2 = executorService;
                            InterfaceC6289nN0 interfaceC6289nN1 = interfaceC6289nN0;
                            InterfaceC0139Bi0 interfaceC0139Bi0 = c1;
                            try {
                                C6014mL1 c6014mL1 = (C6014mL1) interfaceFutureC7364rO0.get();
                                c5766lQ2.O = c6014mL1;
                                hk1.E(wk2.getSurfaceProvider());
                                c6170mw0.F(executorService2, new C7571s90((C1) interfaceC0139Bi0, 1));
                                c6014mL1.d(hk1, c6170mw0);
                                c6014mL1.a(interfaceC6289nN1, C7520rz.b, hk1, c6170mw0);
                            } catch (Exception e) {
                                File file = AbstractC3806e6.a;
                                String simpleName = e.getClass().getSimpleName();
                                String message = e.getMessage();
                                AbstractC7896tN0.l("FACELOCK bind failed ", simpleName, ": ", message != null ? AbstractC5868ln2.p0(120, message) : null);
                            }
                        }
                    }, AbstractC4986iW.i(context2));
                }
                return new C7839t90(c6170mw0C, c7526s00, c5766lQ1, hk1D, 1);
            default:
                C6009mK0 c6009mK0 = (C6009mK0) obj;
                for (AbstractC5418k70 abstractC5418k70 : (List) this.R) {
                    boolean z2 = abstractC5418k70 instanceof C5150j70;
                    ZA2 za2 = (ZA2) this.U;
                    if (z2) {
                        C6009mK0.i(c6009mK0, AbstractC6494o8.j("m", ((C5150j70) abstractC5418k70).b.a), new JN(new C4064f4(28, (C5150j70) abstractC5418k70, za2), true, 1229645131), 2);
                    } else if (abstractC5418k70 instanceof C4884i70) {
                        C1029Jw2 c1029Jw2 = ((C4884i70) abstractC5418k70).b;
                        boolean zB = AbstractC2894ag3.b(((Map) this.T).get(Integer.valueOf(c1029Jw2.a)), Boolean.TRUE);
                        StringBuilder sb = new StringBuilder("h");
                        int i = c1029Jw2.a;
                        sb.append(i);
                        C6009mK0.i(c6009mK0, sb.toString(), new JN(new C0858Ig((HashMap) this.V, c1029Jw2, za2, 25), true, -1732725324), 2);
                        if (!zB) {
                            int i2 = 0;
                            for (Object obj2 : c1029Jw2.m) {
                                int i3 = i2 + 1;
                                if (i2 < 0) {
                                    AbstractC6820pM.q();
                                    throw null;
                                }
                                C6009mK0.i(c6009mK0, AbstractC1258Mc0.h(i, i2, "e", ":"), new JN(new C8583vw2((PO0) obj2, this.Q, 1), true, -611279713), 2);
                                i2 = i3;
                            }
                            C6708ow2 c6708ow2 = c1029Jw2.i;
                            if (c6708ow2.e > 0) {
                                C6009mK0.i(c6009mK0, AbstractC6494o8.j("d", i), new JN(new C4034ex2(c1029Jw2, 0), true, 406284842), 2);
                            }
                            if (c1029Jw2.j > 0) {
                                C6009mK0.i(c6009mK0, AbstractC6494o8.j("s", i), new JN(new C4034ex2(c1029Jw2, 1), true, 1512350881), 2);
                            }
                            int iA = c6708ow2.a();
                            C6009mK0.k(c6009mK0, iA, new C2316Wg2(c1029Jw2, 7), new JN(new C4302fx2(c1029Jw2, za2, (!AbstractC8051tx2.p(c1029Jw2) || iA <= 0) ? -1 : c6708ow2.b + c6708ow2.d), true, -218465000), 4);
                            if (AbstractC8051tx2.p(c1029Jw2) && iA == 0) {
                                C6009mK0.i(c6009mK0, AbstractC6494o8.j("c", i), new JN(new C4570gx2(za2, 0), true, -1292047710), 2);
                            }
                            if (c1029Jw2.k) {
                                C6009mK0.i(c6009mK0, AbstractC6494o8.j("n", i), EP.a, 2);
                            }
                        }
                        C6009mK0.i(c6009mK0, AbstractC6494o8.j("f", i), new JN(new C4064f4(29, c1029Jw2, (Context) this.S), true, 61744043), 2);
                    } else {
                        continue;
                    }
                }
                return UG2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M3(List list, LinkedHashMap linkedHashMap, ZA2 za2, HashMap map, boolean z, Context context) {
        super(1);
        this.R = list;
        this.T = linkedHashMap;
        this.U = za2;
        this.V = map;
        this.Q = z;
        this.S = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M3(boolean z, C3639dU c3639dU, Context context, NM nm, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, S72 s72) {
        super(1);
        this.Q = z;
        this.R = c3639dU;
        this.S = context;
        this.T = interfaceC6123mk1;
        this.U = interfaceC6123mk2;
        this.V = s72;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M3(boolean z, Context context, WK1 wk1, ExecutorService executorService, InterfaceC6289nN0 interfaceC6289nN0, C1 c1) {
        super(1);
        this.Q = z;
        this.S = context;
        this.R = wk1;
        this.T = executorService;
        this.U = interfaceC6289nN0;
        this.V = c1;
    }
}
