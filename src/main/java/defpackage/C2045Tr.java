package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import com.getmaya.android.R;
import com.getmaya.android.ui.facelock.WatchmanActivity;
import java.io.File;
import java.util.List;
import java.util.concurrent.ExecutorService;

/* JADX INFO: renamed from: Tr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2045Tr extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2045Tr(C8590vy1 c8590vy1, SC0 sc0, C7856tD0 c7856tD0, C7180qh0 c7180qh0, List list, C0482Eq c0482Eq) {
        super(1);
        this.P = 3;
        this.Q = c8590vy1;
        this.S = sc0;
        this.T = c7856tD0;
        this.U = c7180qh0;
        this.R = list;
        this.V = c0482Eq;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        Path path;
        float f;
        float f2;
        int i = 3;
        UG2 ug2 = UG2.a;
        Object obj2 = this.V;
        Object obj3 = this.U;
        Object obj4 = this.R;
        Object obj5 = this.Q;
        Object obj6 = this.T;
        Object obj7 = this.S;
        switch (this.P) {
            case 0:
                int i2 = 0;
                AbstractC4112fE1 abstractC4112fE1 = (AbstractC4112fE1) obj;
                AbstractC4380gE1[] abstractC4380gE1Arr = (AbstractC4380gE1[]) obj5;
                int length = abstractC4380gE1Arr.length;
                int i3 = 0;
                while (i3 < length) {
                    AbstractC1837Rr.b(abstractC4112fE1, abstractC4380gE1Arr[i3], (InterfaceC2299Wc1) ((List) obj4).get(i2), ((InterfaceC3145bd1) obj7).getLayoutDirection(), ((C5230jQ1) obj6).O, ((C5230jQ1) obj3).O, ((C2149Ur) obj2).a);
                    i3++;
                    i2++;
                }
                return ug2;
            case 1:
                InterfaceC2990b30 interfaceC2990b30 = (InterfaceC2990b30) obj;
                float fFloor = (float) Math.floor(interfaceC2990b30.C(AbstractC7591sE.c));
                long j = ((C8427vM) ((InterfaceC2232Vl2) obj5).getValue()).a;
                long j2 = ((C8427vM) ((InterfaceC2232Vl2) obj4).getValue()).a;
                float fC = interfaceC2990b30.C(AbstractC7591sE.d);
                float f3 = fFloor / 2.0f;
                C8279un2 c8279un2 = new C8279un2(fFloor, 0.0f, 0, 0, null, 30);
                float fD = C2088Ub2.d(interfaceC2990b30.d());
                boolean zC = C8427vM.c(j, j2);
                C6892pd0 c6892pd0 = C6892pd0.a;
                if (zC) {
                    InterfaceC2990b30.d0(interfaceC2990b30, j, 0L, AbstractC4986iW.a(fD, fD), AbstractC6923pj1.a(fC, fC), c6892pd0, 226);
                } else {
                    long jA = R73.a(fFloor, fFloor);
                    float f4 = fD - (2 * fFloor);
                    long jA2 = AbstractC4986iW.a(f4, f4);
                    float fMax = Math.max(0.0f, fC - fFloor);
                    InterfaceC2990b30.d0(interfaceC2990b30, j, jA, jA2, AbstractC6923pj1.a(fMax, fMax), c6892pd0, 224);
                    float f5 = fD - fFloor;
                    float f6 = fC - f3;
                    InterfaceC2990b30.d0(interfaceC2990b30, j2, R73.a(f3, f3), AbstractC4986iW.a(f5, f5), AbstractC6923pj1.a(f6, f6), c8279un2, 224);
                }
                long j3 = ((C8427vM) ((InterfaceC2232Vl2) obj7).getValue()).a;
                float fFloatValue = ((Number) ((InterfaceC2232Vl2) obj6).getValue()).floatValue();
                float fFloatValue2 = ((Number) ((InterfaceC2232Vl2) obj3).getValue()).floatValue();
                C8279un2 c8279un3 = new C8279un2(fFloor, 0.0f, 2, 0, null, 26);
                float fD2 = C2088Ub2.d(interfaceC2990b30.d());
                float fJ = ZF2.j(0.4f, 0.5f, fFloatValue2);
                float fJ2 = ZF2.j(0.7f, 0.5f, fFloatValue2);
                float fJ3 = ZF2.j(0.5f, 0.5f, fFloatValue2);
                float fJ4 = ZF2.j(0.3f, 0.5f, fFloatValue2);
                C6520oE c6520oE = (C6520oE) obj2;
                ((C1461Ob) c6520oE.a).k();
                InterfaceC0620Fy1 interfaceC0620Fy1 = c6520oE.a;
                C1461Ob c1461Ob = (C1461Ob) interfaceC0620Fy1;
                c1461Ob.i(0.2f * fD2, fJ3 * fD2);
                c1461Ob.h(fJ * fD2, fJ2 * fD2);
                c1461Ob.h(0.8f * fD2, fD2 * fJ4);
                C1669Qb c1669Qb = c6520oE.b;
                if (interfaceC0620Fy1 != null) {
                    c1669Qb.getClass();
                    if (!(interfaceC0620Fy1 instanceof C1461Ob)) {
                        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
                    }
                    path = ((C1461Ob) interfaceC0620Fy1).a;
                } else {
                    path = null;
                }
                c1669Qb.a.setPath(path, false);
                InterfaceC0620Fy1 interfaceC0620Fy2 = c6520oE.c;
                ((C1461Ob) interfaceC0620Fy2).k();
                c1669Qb.a(0.0f, c1669Qb.a.getLength() * fFloatValue, interfaceC0620Fy2);
                InterfaceC2990b30.Q(interfaceC2990b30, c6520oE.c, j3, c8279un3, 52);
                return ug2;
            case 2:
                ((InterfaceC6123mk1) obj4).setValue(null);
                C9465zD1 c9465zD1 = (C9465zD1) AbstractC6552oM.K((List) obj);
                if (c9465zD1 != null) {
                    WU wu = (WU) obj5;
                    AbstractC5030if3.f(wu, null, 0, new C1047Kb0((C1404Nm2) obj7, c9465zD1, (C3639dU) wu, (C2628Zg2) obj6, (Context) obj3, (InterfaceC6123mk1) obj2, null), 3);
                }
                return ug2;
            case 3:
                InterfaceC2990b30 interfaceC2990b31 = (InterfaceC2990b30) obj;
                ((C8590vy1) obj5).h();
                float fD3 = C2088Ub2.d(interfaceC2990b31.d());
                float fB = C2088Ub2.b(interfaceC2990b31.d());
                float fA = interfaceC2990b31.a();
                SC0 sc0 = (SC0) obj7;
                C7588sD0 c7588sD0 = sc0.a;
                if (c7588sD0 == null || c7588sD0.a != fD3 || c7588sD0.b != fB) {
                    C7588sD0 c7588sD0A = AbstractC5570kg3.a(fD3, fB, fA);
                    sc0.a = c7588sD0A;
                    sc0.d = new float[c7588sD0A.k * 2];
                    sc0.e = new float[c7588sD0A.q * 4];
                    sc0.A.setStrokeWidth(fA * 2.0f);
                    sc0.B.setStrokeWidth(0.8f * fA);
                    sc0.D.setStrokeWidth(fA * 1.2f);
                    sc0.c = true;
                }
                float fA2 = interfaceC2990b31.a() * 22.0f;
                float f7 = fA2 / 2.0f;
                C7856tD0 c7856tD0 = (C7856tD0) obj6;
                float fA3 = interfaceC2990b31.a() * c7856tD0.r;
                float fA4 = interfaceC2990b31.a() * c7856tD0.s;
                C7180qh0 c7180qh0 = (C7180qh0) obj3;
                List list = (List) obj4;
                C0482Eq c0482Eq = (C0482Eq) obj2;
                ((LW1) interfaceC2990b31.H().P).M(fA3, fA4);
                try {
                    InterfaceC3024bA interfaceC3024bAT = interfaceC2990b31.H().t();
                    Canvas canvas = R9.a;
                    sc0.a(((Q9) interfaceC3024bAT).a, c7856tD0, c7180qh0.a);
                    int i4 = 0;
                    while (i4 < 7) {
                        float f8 = sc0.q[i4];
                        if (f8 > 0.004f) {
                            float f9 = sc0.o[i4] - f7;
                            float f10 = sc0.p[i4] - f7;
                            ((LW1) interfaceC2990b31.H().P).M(f9, f10);
                            try {
                                float f11 = sc0.r[i4];
                                long jA3 = R73.a(f7, f7);
                                C7398rW2 c7398rW2H = interfaceC2990b31.H();
                                try {
                                    long jC = c7398rW2H.C();
                                    c7398rW2H.t().o();
                                    try {
                                        ((LW1) c7398rW2H.P).J(f11, f11, jA3);
                                        ((C3334cK2) list.get(i4)).c(interfaceC2990b31, AbstractC4986iW.a(fA2, fA2), f8, c0482Eq);
                                        c7398rW2H.t().k();
                                        c7398rW2H.W(jC);
                                        ((LW1) interfaceC2990b31.H().P).M(-f9, -f10);
                                    } catch (Throwable th) {
                                        f2 = f10;
                                        try {
                                            c7398rW2H.t().k();
                                            c7398rW2H.W(jC);
                                            throw th;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            ((LW1) interfaceC2990b31.H().P).M(-f9, -f2);
                                            throw th;
                                        }
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    f2 = f10;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                f2 = f10;
                            }
                        }
                        i4++;
                        sc0 = sc0;
                        c7856tD0 = c7856tD0;
                        ug2 = ug2;
                        f7 = f7;
                    }
                    UG2 ug3 = ug2;
                    C7856tD0 c7856tD1 = c7856tD0;
                    SC0 sc1 = sc0;
                    sc1.c(((Q9) interfaceC2990b31.H().t()).a, c7856tD1, c7180qh0.a);
                    ((LW1) interfaceC2990b31.H().P).M(-fA3, -fA4);
                    Canvas canvas2 = ((Q9) interfaceC2990b31.H().t()).a;
                    C7588sD0 c7588sD1 = sc1.a;
                    if (c7588sD1 != null) {
                        float f12 = c7856tD1.q;
                        if (f12 > 0.001f) {
                            Paint paint = sc1.E;
                            if (f12 < 0.0f) {
                                f = 0.0f;
                            } else {
                                f = f12 > 1.0f ? 1.0f : f12;
                            }
                            paint.setAlpha((int) (255.0f * f));
                            canvas2.drawRect(0.0f, 0.0f, c7588sD1.a, c7588sD1.b, paint);
                        }
                    }
                    return ug3;
                } catch (Throwable th5) {
                    ((LW1) interfaceC2990b31.H().P).M(-fA3, -fA4);
                    throw th5;
                }
            case 4:
                C5137j42 c5137j42 = (C5137j42) obj;
                K4 k4 = new K4(9, (InterfaceC0035Ai0) obj3);
                InterfaceC2777aF0[] interfaceC2777aF0Arr = AbstractC8084u42.a;
                c5137j42.f(AbstractC4871i42.t, new I0((String) obj4, k4));
                C6343na2 c6343na2 = (C6343na2) obj5;
                EnumC6611oa2 enumC6611oa2 = (EnumC6611oa2) ((C9126xy1) c6343na2.c.g).getValue();
                EnumC6611oa2 enumC6611oa3 = EnumC6611oa2.Q;
                WU wu2 = (WU) obj2;
                if (enumC6611oa2 == enumC6611oa3) {
                    c5137j42.f(AbstractC4871i42.r, new I0((String) obj7, new TW0(c6343na2, (C3639dU) wu2, c6343na2, 8)));
                } else if (c6343na2.c.f().a.containsKey(enumC6611oa3)) {
                    c5137j42.f(AbstractC4871i42.s, new I0((String) obj6, new C5806la1(i, c6343na2, (C3639dU) wu2)));
                }
                return ug2;
            case 5:
                char cCharValue = ((Character) obj).charValue();
                InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) obj5;
                interfaceC6123mk1.setValue(null);
                InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) obj7;
                if (MD1.c((InterfaceC6123mk1) obj4)) {
                    InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) obj6;
                    if (((String) interfaceC6123mk3.getValue()).length() < ((String) interfaceC6123mk2.getValue()).length()) {
                        interfaceC6123mk3.setValue(((String) interfaceC6123mk3.getValue()) + cCharValue);
                    }
                    if (((String) interfaceC6123mk3.getValue()).length() == ((String) interfaceC6123mk2.getValue()).length()) {
                        MD1.i((InterfaceC0555Fi0) obj3, interfaceC6123mk3, interfaceC6123mk2, interfaceC6123mk1, (InterfaceC6123mk1) obj2);
                    }
                } else if (((String) interfaceC6123mk2.getValue()).length() < 6) {
                    interfaceC6123mk2.setValue(((String) interfaceC6123mk2.getValue()) + cCharValue);
                }
                return ug2;
            case 6:
                AbstractC2874ac3.c((WU) obj5, (InterfaceC6123mk1) obj4, (C5730lH1) obj7, (String) obj6, (InterfaceC6123mk1) obj3, (InterfaceC6123mk1) obj2, (String) obj, false);
                return ug2;
            case 7:
                EnumC0847Id0 enumC0847Id0 = (EnumC0847Id0) obj;
                if (enumC0847Id0 == EnumC0847Id0.O) {
                    Kf3.h((WU) obj4, (InterfaceC6123mk1) obj7, (InterfaceC6123mk1) obj6, (Context) obj3, (InterfaceC6123mk1) obj2, "finger");
                } else if (enumC0847Id0 != EnumC0847Id0.P) {
                    ((InterfaceC6123mk1) obj6).setValue(AbstractC8765wc3.h((Context) obj5, R.string.settings_safety_applock_finger_unavailable, new Object[0]));
                }
                return ug2;
            case 8:
                H52 h52 = (H52) obj;
                OZ0 oz0 = (OZ0) ((InterfaceC0139Bi0) obj4);
                C3639dU c3639dU = (C3639dU) ((WU) obj7);
                String str = (String) ((InterfaceC6123mk1) obj6).getValue();
                if (!AbstractC8011tn2.o(str)) {
                    AbstractC5030if3.f(c3639dU, null, 0, new C5157j82((Context) obj3, str, (InterfaceC6123mk1) obj2, null), 3);
                }
                InterfaceC0141Bi2 interfaceC0141Bi2 = (InterfaceC0141Bi2) obj5;
                if (interfaceC0141Bi2 != null) {
                    ((C7671sY) interfaceC0141Bi2).a();
                }
                oz0.k(h52);
                return ug2;
            default:
                final C7526s00 c7526s00 = (C7526s00) obj;
                final C5766lQ1 c5766lQ1 = new C5766lQ1();
                final HK1 hk1D = new C8849ww0(1).d();
                C7575sA c7575sA = new C7575sA(1);
                c7575sA.e();
                c7575sA.f();
                final C6170mw0 c6170mw0C = c7575sA.c();
                Context context = (Context) obj5;
                final RunnableC6784pD runnableC6784pDB = C6014mL1.b(context);
                final ExecutorService executorService = (ExecutorService) obj7;
                final String str2 = (String) obj6;
                final WK1 wk1 = (WK1) obj4;
                final InterfaceC6289nN0 interfaceC6289nN0 = (InterfaceC6289nN0) obj3;
                final WatchmanActivity watchmanActivity = (WatchmanActivity) obj2;
                runnableC6784pDB.a(new Runnable(c7526s00, runnableC6784pDB, c5766lQ1, hk1D, wk1, c6170mw0C, executorService, str2, interfaceC6289nN0, watchmanActivity) { // from class: AR2
                    public final /* synthetic */ InterfaceFutureC7364rO0 O;
                    public final /* synthetic */ C5766lQ1 P;
                    public final /* synthetic */ HK1 Q;
                    public final /* synthetic */ WK1 R;
                    public final /* synthetic */ C6170mw0 S;
                    public final /* synthetic */ ExecutorService T;
                    public final /* synthetic */ String U;
                    public final /* synthetic */ InterfaceC6289nN0 V;
                    public final /* synthetic */ WatchmanActivity W;

                    {
                        this.O = runnableC6784pDB;
                        this.P = c5766lQ1;
                        this.Q = hk1D;
                        this.R = wk1;
                        this.S = c6170mw0C;
                        this.T = executorService;
                        this.U = str2;
                        this.V = interfaceC6289nN0;
                        this.W = watchmanActivity;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        Object nu1;
                        Object value;
                        InterfaceFutureC7364rO0 interfaceFutureC7364rO0 = this.O;
                        C5766lQ1 c5766lQ2 = this.P;
                        HK1 hk1 = this.Q;
                        WK1 wk2 = this.R;
                        C6170mw0 c6170mw0 = this.S;
                        ExecutorService executorService2 = this.T;
                        String str3 = this.U;
                        InterfaceC6289nN0 interfaceC6289nN1 = this.V;
                        WatchmanActivity watchmanActivity2 = this.W;
                        try {
                            C6014mL1 c6014mL1 = (C6014mL1) interfaceFutureC7364rO0.get();
                            c5766lQ2.O = c6014mL1;
                            hk1.E(wk2.getSurfaceProvider());
                            c6170mw0.F(executorService2, new C1445Nx(17, watchmanActivity2, str3));
                            C7520rz c7520rz = str3.equals("front") ? C7520rz.b : C7520rz.c;
                            c6014mL1.d(hk1, c6170mw0);
                            nu1 = c6014mL1.a(interfaceC6289nN1, c7520rz, hk1, c6170mw0);
                        } catch (Throwable th6) {
                            nu1 = new NU1(th6);
                        }
                        Throwable thA = OU1.a(nu1);
                        if (thA != null) {
                            C2544Yl2 c2544Yl2 = watchmanActivity2.i0;
                            do {
                                value = c2544Yl2.getValue();
                            } while (!c2544Yl2.h(value, C9522zR2.a((C9522zR2) value, 0, 0, null, 0, Integer.valueOf(R.string.settings_safety_watchman_camera_busy), 15)));
                            File file = AbstractC3806e6.a;
                            AbstractC1258Mc0.m("WATCHMAN bind failed ", thA);
                        }
                    }
                }, AbstractC4986iW.i(context));
                return new C6695ot1(c6170mw0C, c7526s00, (ExecutorService) obj7, c5766lQ1, hk1D);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2045Tr(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, int i) {
        super(1);
        this.P = i;
        this.Q = obj;
        this.R = obj2;
        this.S = obj3;
        this.T = obj4;
        this.U = obj5;
        this.V = obj6;
    }
}
