package defpackage;

import com.getmaya.android.R;

/* JADX INFO: renamed from: Or, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1525Or extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C5286jd2 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1525Or(C5286jd2 c5286jd2, int i) {
        super(2);
        this.P = i;
        this.Q = c5286jd2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    String strJ = AbstractC5952m63.j(R.string.toolsui_home_share_title, new Object[]{this.Q.b()}, c7639sQ);
                    C4506gi.a.a();
                    DA2.b(strJ, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ, 0, 0, 131066);
                }
                break;
            case 1:
                C7639sQ c7639sQ2 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    String str = this.Q.a;
                    ZA2 za2N = C6536oI.N();
                    C4506gi.a.a();
                    DA2.b(str, null, C4506gi.c().l, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2N, c7639sQ2, 0, 0, 65530);
                }
                break;
            default:
                C7639sQ c7639sQ3 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    String strJ2 = AbstractC5952m63.j(R.string.toolsui_home_manage_title, new Object[]{this.Q.b()}, c7639sQ3);
                    C4506gi.a.a();
                    DA2.b(strJ2, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ3, 0, 0, 131066);
                }
                break;
        }
        return UG2.a;
    }
}
