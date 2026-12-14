package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class F51 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ MayaForegroundService T;
    public final /* synthetic */ List U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F51(MayaForegroundService mayaForegroundService, List list, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = mayaForegroundService;
        this.U = list;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((F51) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new F51(this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        List list = this.U;
        MayaForegroundService mayaForegroundService = this.T;
        if (i == 0) {
            Gg3.i(obj);
            if (mayaForegroundService.P != null) {
                this.S = 1;
                if (mayaForegroundService.B1(6000L, this) == xu) {
                    return xu;
                }
            } else if (!mayaForegroundService.n2()) {
                P70 p70M2 = mayaForegroundService.m2();
                ArrayList arrayList = new ArrayList(AbstractC7088qM.r(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    AbstractC0094Ax.w((String) it.next(), arrayList);
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : arrayList) {
                    String str = (String) obj2;
                    if (str.length() > 0 && !AbstractC5868ln2.x(str, "maya", true)) {
                        arrayList2.add(obj2);
                    }
                }
                p70M2.e(arrayList2.isEmpty() ? "Darwaze pe koi anjaan aaya hai." : AbstractC6079mb1.e("Darwaze pe koi anjaan aaya hai, ", AbstractC6552oM.Q(arrayList2, " aur ", null, null, null, 62), " ke saath."));
            }
            return UG2.a;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Gg3.i(obj);
        C5911ly1[] c5911ly1Arr = {new C5911ly1("names", list.isEmpty() ? "" : ", saath me saved: ".concat(AbstractC6552oM.Q(list, ", ", null, null, null, 62)))};
        GD0 gd0 = MayaForegroundService.T5;
        mayaForegroundService.getClass();
        String strI2 = MayaForegroundService.I2("serviceWatchmanStranger", c5911ly1Arr);
        if (strI2 == null) {
            strI2 = AbstractC6079mb1.e("[SYSTEM EVENT — Boss ne nahi bheja] Watchman camera ne darwaze pe ek ANJAAN chehra dekha", list.isEmpty() ? "" : ", saath me saved: ".concat(AbstractC6552oM.Q(list, ", ", null, null, null, 62)), ". Boss ko ek chhoti line me batao, jaise 'Darwaze pe koi anjaan aaya hai'. Tool mat chalao, sirf bolo.");
        }
        C3937eb1 c3937eb1 = mayaForegroundService.P;
        if (c3937eb1 != null) {
            C3937eb1.z0(c3937eb1, strI2, false, false, 6);
        }
        return UG2.a;
    }
}
