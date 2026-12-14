package defpackage;

import android.hardware.SensorManager;
import android.view.inputmethod.BaseInputConnection;

/* JADX INFO: renamed from: xA2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8918xA2 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8918xA2(Object obj, int i) {
        super(0);
        this.P = i;
        this.Q = obj;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                return new BaseInputConnection(((C9186yA2) this.Q).a, false);
            case 1:
                C2765aC0 c2765aC0 = (C2765aC0) this.Q;
                return new WB0(Kf3.a(c2765aC0.a, c2765aC0.b));
            case 2:
                YA2 ya2 = (YA2) this.Q;
                ya2.m0 = null;
                AbstractC6820pM.g(ya2);
                Ug3.d(ya2);
                B53.a(ya2);
                return Boolean.TRUE;
            case 3:
                ZB2 zb2 = (ZB2) this.Q;
                zb2.w0.k(Boolean.valueOf(!zb2.v0));
                return UG2.a;
            case 4:
                Object systemService = ((C6787pD2) this.Q).a.getSystemService("sensor");
                if (systemService instanceof SensorManager) {
                    return (SensorManager) systemService;
                }
                return null;
            case 5:
                return Float.valueOf(AbstractC9316yf3.h(((C10) ((I10) this.Q)).a, 0.0f, 1.0f));
            case 6:
                C3334cK2 c3334cK2 = (C3334cK2) this.Q;
                int i = c3334cK2.k;
                C8322uy1 c8322uy1 = c3334cK2.h;
                if (i == c8322uy1.h()) {
                    c8322uy1.i(c8322uy1.h() + 1);
                }
                return UG2.a;
            case 7:
                C2238Vn0.a.g(((C1199Ln0) this.Q).a);
                return UG2.a;
            case 8:
                AO2.C((AO2) this.Q);
                return UG2.a;
            default:
                return new AbstractC6844pS[((InterfaceC9308ye0[]) this.Q).length];
        }
    }
}
