package defpackage;

import com.getmaya.android.R;

/* JADX INFO: renamed from: Ib0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0839Ib0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C1404Nm2 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0839Ib0(C1404Nm2 c1404Nm2, int i) {
        super(2);
        this.P = i;
        this.Q = c1404Nm2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    DA2.b(AbstractC5952m63.j(R.string.settings_safety_faces_remove_title, new Object[]{this.Q.b}, c7639sQ), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ, 0, 0, 131070);
                }
                break;
            case 1:
                C7639sQ c7639sQ2 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    DA2.b(AbstractC5952m63.j(R.string.settings_safety_faces_remove_body, new Object[]{this.Q.b}, c7639sQ2), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ2, 0, 0, 131070);
                }
                break;
            default:
                C7639sQ c7639sQ3 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    C6986pz0 c6986pz0Y = AbstractC6726p03.y();
                    String strI = AbstractC5952m63.i(AbstractC8011tn2.o(this.Q.g) ? R.string.settings_safety_faces_link_contact : R.string.settings_safety_faces_change_contact, c7639sQ3);
                    C4506gi.a.a();
                    AbstractC3760dw0.a(c6986pz0Y, strI, null, C4506gi.c().q, c7639sQ3, 0, 4);
                }
                break;
        }
        return UG2.a;
    }
}
