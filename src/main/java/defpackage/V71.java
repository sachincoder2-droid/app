package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class V71 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ MayaForegroundService T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V71(MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((V71) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new V71(this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        String strI2 = null;
        if (i == 0) {
            Gg3.i(obj);
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            U71 u71 = new U71(this.T, null);
            this.S = 1;
            obj = AbstractC5030if3.h(executorC8203uX, u71, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        C4142fM c4142fM = (C4142fM) AbstractC6552oM.K((List) obj);
        UG2 ug2 = UG2.a;
        if (c4142fM == null) {
            return ug2;
        }
        File file = AbstractC3806e6.a;
        AbstractC7896tN0.l("CODE RESUME available: '", c4142fM.a.a, "' at ", c4142fM.a());
        MayaForegroundService.y2(this.T, "Code: ".concat(AbstractC5868ln2.p0(48, c4142fM.a.b)), AbstractC6079mb1.e("Interrupted at ", c4142fM.a(), " steps — say continue to carry on."), 3, null, 8);
        MayaForegroundService mayaForegroundService = this.T;
        C5911ly1 c5911ly1 = new C5911ly1("name", c4142fM.a.b);
        C5911ly1 c5911ly2 = new C5911ly1("doneOf", c4142fM.a());
        PE1 pe1D = c4142fM.b.d();
        if (pe1D != null) {
            MayaForegroundService mayaForegroundService2 = this.T;
            C5911ly1[] c5911ly1Arr = {new C5911ly1("step", AbstractC5868ln2.p0(80, pe1D.b))};
            mayaForegroundService2.getClass();
            strI2 = MayaForegroundService.I2("serviceCodingResumeStep", c5911ly1Arr);
        }
        if (strI2 == null) {
            strI2 = "";
        }
        C5911ly1[] c5911ly1Arr2 = {c5911ly1, c5911ly2, new C5911ly1("nextStep", strI2)};
        mayaForegroundService.getClass();
        mayaForegroundService.w3 = MayaForegroundService.I2("serviceCodingResume", c5911ly1Arr2);
        return ug2;
    }
}
