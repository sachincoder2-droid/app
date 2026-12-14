package defpackage;

import com.getmaya.android.automation.MayaAccessibilityService;

/* JADX INFO: loaded from: classes.dex */
public final class NG0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C4542gq2 T;
    public final /* synthetic */ MayaAccessibilityService U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NG0(InterfaceC4174fU interfaceC4174fU, C4542gq2 c4542gq2, MayaAccessibilityService mayaAccessibilityService) {
        super(2, interfaceC4174fU);
        this.T = c4542gq2;
        this.U = mayaAccessibilityService;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((NG0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new NG0(interfaceC4174fU, this.T, this.U);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C4542gq2 c4542gq2 = this.T;
            MayaAccessibilityService mayaAccessibilityService = this.U;
            this.S = 1;
            C2181Uz c2181Uz = new C2181Uz(1, AbstractC3162bg3.d(this));
            c2181Uz.w();
            if (!mayaAccessibilityService.l(AbstractC6820pM.i(new C5911ly1(new Float(c4542gq2.a), new Float(c4542gq2.b)), new C5911ly1(new Float(c4542gq2.c), new Float(c4542gq2.d))), c4542gq2.e, new MG0(c2181Uz, 0)) && c2181Uz.c()) {
                c2181Uz.l(Boolean.FALSE);
            }
            obj = c2181Uz.u();
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return obj;
    }
}
