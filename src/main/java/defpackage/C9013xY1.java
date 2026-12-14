package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: renamed from: xY1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9013xY1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ InterfaceC2232Vl2 S;
    public final /* synthetic */ InterfaceC6123mk1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9013xY1(InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = interfaceC6123mk1;
        this.T = interfaceC6123mk2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C9013xY1 c9013xY1 = (C9013xY1) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c9013xY1.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C9013xY1((InterfaceC6123mk1) this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        InterfaceC2232Vl2 interfaceC2232Vl2 = this.S;
        if (!AbstractC8011tn2.o((String) interfaceC2232Vl2.getValue())) {
            this.T.setValue((String) interfaceC2232Vl2.getValue());
            C2544Yl2 c2544Yl2 = MayaForegroundService.K6;
            c2544Yl2.getClass();
            c2544Yl2.j(null, "");
        }
        return UG2.a;
    }
}
