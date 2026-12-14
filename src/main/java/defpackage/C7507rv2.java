package defpackage;

import android.content.Context;
import com.getmaya.android.tapsend.TapSendActivity;
import com.getmaya.android.tapsend.TapShareActivity;
import java.util.Set;

/* JADX INFO: renamed from: rv2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7507rv2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public C5230jQ1 S;
    public int T;
    public final /* synthetic */ TapShareActivity U;
    public final /* synthetic */ Context V;
    public final /* synthetic */ String W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7507rv2(TapShareActivity tapShareActivity, Context context, String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = tapShareActivity;
        this.V = context;
        this.W = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C7507rv2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C7507rv2(this.U, this.V, this.W, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:42:0x0104 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x010f  */
    /* JADX WARN: Code duplicated, block: B:47:0x0113  */
    /* JADX WARN: Code duplicated, block: B:49:0x0125 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:51:0x0127  */
    /* JADX WARN: Code duplicated, block: B:53:0x012b  */
    /* JADX WARN: Code duplicated, block: B:54:0x013d  */
    /* JADX WARN: Code duplicated, block: B:56:0x0141  */
    /* JADX WARN: Code duplicated, block: B:57:0x0147  */
    /* JADX WARN: Code duplicated, block: B:59:0x014f  */
    /* JADX WARN: Code duplicated, block: B:60:0x0155  */
    /* JADX WARN: Code duplicated, block: B:62:0x015d  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C5230jQ1 c5230jQ1;
        Object objH;
        AbstractC0493Es2 abstractC0493Es2;
        Object objL;
        Object objH2;
        AbstractC0297Cv2 abstractC0297Cv2;
        ExecutorC8203uX executorC8203uX;
        C6704ov2 c6704ov2;
        XU xu = XU.O;
        int i = this.T;
        U92 u92 = U92.a;
        UG2 ug2 = UG2.a;
        Context context = this.V;
        TapShareActivity tapShareActivity = this.U;
        if (i != 0) {
            if (i == 1) {
                c5230jQ1 = this.S;
                Gg3.i(obj);
            } else if (i == 2) {
                Gg3.i(obj);
                objH = obj;
                abstractC0493Es2 = (AbstractC0493Es2) objH;
                if (!AbstractC2894ag3.b(abstractC0493Es2, C8299us2.b) || AbstractC2894ag3.b(abstractC0493Es2, C5352js2.b) || AbstractC2894ag3.b(abstractC0493Es2, C9103xs2.b)) {
                    R92 r92 = new R92(abstractC0493Es2);
                    int i2 = TapShareActivity.n0;
                    tapShareActivity.m(r92);
                    return ug2;
                }
                this.T = 3;
                objL = TapShareActivity.l(this, context, tapShareActivity);
                if (objL == xu) {
                    return xu;
                }
                if (!((Boolean) objL).booleanValue()) {
                    W92 w92 = W92.a;
                    int i3 = TapShareActivity.n0;
                    tapShareActivity.m(w92);
                    return ug2;
                }
                T92 t92 = T92.a;
                int i4 = TapShareActivity.n0;
                tapShareActivity.m(t92);
                ExecutorC8203uX executorC8203uX2 = AbstractC5651l00.b;
                C7240qv2 c7240qv2 = new C7240qv2(null, context, tapShareActivity);
                this.T = 4;
                objH2 = AbstractC5030if3.h(executorC8203uX2, c7240qv2, this);
                if (objH2 == xu) {
                    return xu;
                }
                abstractC0297Cv2 = (AbstractC0297Cv2) objH2;
                if (!tapShareActivity.j0.get()) {
                    if (abstractC0297Cv2 instanceof C0089Av2) {
                        Set set = TapSendActivity.n0;
                        C0089Av2 c0089Av2 = (C0089Av2) abstractC0297Cv2;
                        AbstractC3553d83.j(context, c0089Av2.b, c0089Av2.c, false, c0089Av2.d);
                        tapShareActivity.finish();
                    } else if (abstractC0297Cv2 instanceof C9651zv2) {
                        tapShareActivity.m(V92.a);
                    } else if (AbstractC2894ag3.b(abstractC0297Cv2, C0193Bv2.a)) {
                        tapShareActivity.m(X92.a);
                    } else if (AbstractC2894ag3.b(abstractC0297Cv2, C9383yv2.a)) {
                        tapShareActivity.m(u92);
                    }
                    return ug2;
                }
                if (abstractC0297Cv2 instanceof C0089Av2) {
                    executorC8203uX = AbstractC5651l00.b;
                    c6704ov2 = new C6704ov2((C0089Av2) abstractC0297Cv2, null);
                    this.T = 5;
                    if (AbstractC5030if3.h(executorC8203uX, c6704ov2, this) == xu) {
                        return xu;
                    }
                }
            } else if (i == 3) {
                Gg3.i(obj);
                objL = obj;
                if (!((Boolean) objL).booleanValue()) {
                    W92 w93 = W92.a;
                    int i5 = TapShareActivity.n0;
                    tapShareActivity.m(w93);
                    return ug2;
                }
                T92 t93 = T92.a;
                int i6 = TapShareActivity.n0;
                tapShareActivity.m(t93);
                ExecutorC8203uX executorC8203uX3 = AbstractC5651l00.b;
                C7240qv2 c7240qv3 = new C7240qv2(null, context, tapShareActivity);
                this.T = 4;
                objH2 = AbstractC5030if3.h(executorC8203uX3, c7240qv3, this);
                if (objH2 == xu) {
                    return xu;
                }
                abstractC0297Cv2 = (AbstractC0297Cv2) objH2;
                if (!tapShareActivity.j0.get()) {
                    if (abstractC0297Cv2 instanceof C0089Av2) {
                        Set set2 = TapSendActivity.n0;
                        C0089Av2 c0089Av3 = (C0089Av2) abstractC0297Cv2;
                        AbstractC3553d83.j(context, c0089Av3.b, c0089Av3.c, false, c0089Av3.d);
                        tapShareActivity.finish();
                    } else if (abstractC0297Cv2 instanceof C9651zv2) {
                        tapShareActivity.m(V92.a);
                    } else if (AbstractC2894ag3.b(abstractC0297Cv2, C0193Bv2.a)) {
                        tapShareActivity.m(X92.a);
                    } else if (AbstractC2894ag3.b(abstractC0297Cv2, C9383yv2.a)) {
                        tapShareActivity.m(u92);
                    }
                    return ug2;
                }
                if (abstractC0297Cv2 instanceof C0089Av2) {
                    executorC8203uX = AbstractC5651l00.b;
                    c6704ov2 = new C6704ov2((C0089Av2) abstractC0297Cv2, null);
                    this.T = 5;
                    if (AbstractC5030if3.h(executorC8203uX, c6704ov2, this) == xu) {
                        return xu;
                    }
                }
            } else if (i == 4) {
                Gg3.i(obj);
                objH2 = obj;
                abstractC0297Cv2 = (AbstractC0297Cv2) objH2;
                if (!tapShareActivity.j0.get()) {
                    if (abstractC0297Cv2 instanceof C0089Av2) {
                        Set set3 = TapSendActivity.n0;
                        C0089Av2 c0089Av4 = (C0089Av2) abstractC0297Cv2;
                        AbstractC3553d83.j(context, c0089Av4.b, c0089Av4.c, false, c0089Av4.d);
                        tapShareActivity.finish();
                    } else if (abstractC0297Cv2 instanceof C9651zv2) {
                        tapShareActivity.m(V92.a);
                    } else if (AbstractC2894ag3.b(abstractC0297Cv2, C0193Bv2.a)) {
                        tapShareActivity.m(X92.a);
                    } else if (AbstractC2894ag3.b(abstractC0297Cv2, C9383yv2.a)) {
                        tapShareActivity.m(u92);
                    }
                    return ug2;
                }
                if (abstractC0297Cv2 instanceof C0089Av2) {
                    executorC8203uX = AbstractC5651l00.b;
                    c6704ov2 = new C6704ov2((C0089Av2) abstractC0297Cv2, null);
                    this.T = 5;
                    if (AbstractC5030if3.h(executorC8203uX, c6704ov2, this) == xu) {
                        return xu;
                    }
                }
            } else {
                if (i != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            return ug2;
        }
        Gg3.i(obj);
        c5230jQ1 = new C5230jQ1();
        ExecutorC8203uX executorC8203uX4 = AbstractC5651l00.b;
        C6436nv2 c6436nv2 = new C6436nv2(this.U, c5230jQ1, this.V, this.W, null);
        this.S = c5230jQ1;
        this.T = 1;
        if (AbstractC5030if3.h(executorC8203uX4, c6436nv2, this) == xu) {
            return xu;
        }
        int size = tapShareActivity.k0.size();
        int size2 = tapShareActivity.l0.size();
        int i7 = c5230jQ1.O;
        StringBuilder sbK = AbstractC1329Mu.k(size, size2, "share in files=", " taken=", " granted=");
        sbK.append(i7);
        AbstractC9172y73.d(sbK.toString());
        if (tapShareActivity.l0.isEmpty()) {
            tapShareActivity.m(u92);
            return ug2;
        }
        ExecutorC8203uX executorC8203uX5 = AbstractC5651l00.b;
        C6972pv2 c6972pv2 = new C6972pv2(context, null);
        this.S = null;
        this.T = 2;
        objH = AbstractC5030if3.h(executorC8203uX5, c6972pv2, this);
        if (objH == xu) {
            return xu;
        }
        abstractC0493Es2 = (AbstractC0493Es2) objH;
        if (AbstractC2894ag3.b(abstractC0493Es2, C8299us2.b)) {
        }
        R92 r93 = new R92(abstractC0493Es2);
        int i8 = TapShareActivity.n0;
        tapShareActivity.m(r93);
        return ug2;
    }
}
