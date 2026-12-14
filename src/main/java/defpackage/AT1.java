package defpackage;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class AT1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ IT1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AT1(IT1 it1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = it1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((AT1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new AT1(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        List<C9529zT1> listH = this.S.a.h();
        if (listH.isEmpty()) {
            return AbstractC0094Ax.r("success", "message", "Koi report format save nahi hai. Settings → WhatsApp groups & reports me add ho sakta hai, ya user format bol de to main `save_report_format` se save kar dun.", true);
        }
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(listH, 10));
        for (C9529zT1 c9529zT1 : listH) {
            LQ1 lq1 = AbstractC7653sT1.a;
            List listE = AbstractC7653sT1.e(c9529zT1.e);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : listE) {
                if (AbstractC7653sT1.a((String) obj2) == null) {
                    arrayList2.add(obj2);
                }
            }
            long j = c9529zT1.g;
            String strH = j == 0 ? "kabhi nahi bheji" : AbstractC1329Mu.h("last ", NK.e(j, new SimpleDateFormat("dd-MM-yyyy HH:mm", Locale.ENGLISH)));
            String str = c9529zT1.d ? " (group)" : "";
            String strQ = AbstractC6552oM.Q(arrayList2, ", ", null, null, null, 62);
            if (strQ.length() == 0) {
                strQ = "kuch nahi";
            }
            arrayList.add("- " + c9529zT1.b + " → " + c9529zT1.c + str + "; chahiye: " + ((Object) strQ) + "; " + strH);
        }
        return AbstractC0094Ax.r("success", "message", "Saved report formats:\n".concat(AbstractC6552oM.Q(arrayList, "\n", null, null, null, 62)), true);
    }
}
