package defpackage;

import com.getmaya.android.R;
import java.util.Map;

/* JADX INFO: renamed from: cX0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3384cX0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C8322uy1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3384cX0(int i, C8322uy1 c8322uy1) {
        super(2);
        this.P = i;
        this.Q = c8322uy1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        UG2 ug2 = UG2.a;
        C8322uy1 c8322uy1 = this.Q;
        C6536oI c6536oI = C6300nQ.a;
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    int i = 0;
                    for (Object obj3 : AbstractC6820pM.i(Integer.valueOf(R.string.toolsui_mkt_tab_business), Integer.valueOf(R.string.toolsui_mkt_tab_content), Integer.valueOf(R.string.toolsui_mkt_tab_calendar), Integer.valueOf(R.string.toolsui_mkt_tab_leads), Integer.valueOf(R.string.toolsui_mkt_tab_numbers), Integer.valueOf(R.string.toolsui_mkt_tab_research))) {
                        int i2 = i + 1;
                        if (i < 0) {
                            AbstractC6820pM.q();
                            throw null;
                        }
                        int iIntValue = ((Number) obj3).intValue();
                        Map map = AbstractC5257jX0.a;
                        boolean z = c8322uy1.h() == i;
                        c7639sQ.b0(-1964821280);
                        boolean zE = c7639sQ.e(i);
                        Object objQ = c7639sQ.Q();
                        if (zE || objQ == c6536oI) {
                            objQ = new C3117bX0(i, c8322uy1);
                            c7639sQ.l0(objQ);
                        }
                        c7639sQ.r(false);
                        AbstractC0385Dr2.b(z, (InterfaceC0035Ai0) objQ, null, false, ZF2.m(-1600402074, c7639sQ, new C7524s(iIntValue, 26)), null, 0L, 0L, null, c7639sQ, 24576);
                        i = i2;
                    }
                }
                return ug2;
            default:
                C7639sQ c7639sQ2 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    c7639sQ2.b0(-366071315);
                    Object objQ2 = c7639sQ2.Q();
                    if (objQ2 == c6536oI) {
                        objQ2 = new C8250uh(22, c8322uy1);
                        c7639sQ2.l0(objQ2);
                    }
                    c7639sQ2.r(false);
                    IH.c((InterfaceC0035Ai0) objQ2, null, false, null, null, null, null, null, null, AbstractC7100qP.d, c7639sQ2, 805306374, 510);
                }
                return ug2;
        }
    }
}
