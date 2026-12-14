package defpackage;

import com.getmaya.android.R;

/* JADX INFO: renamed from: zS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9523zS extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C2628Zg2 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C9523zS(C2628Zg2 c2628Zg2, int i) {
        super(3);
        this.P = i;
        this.Q = c2628Zg2;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    String strJ = AbstractC5952m63.j(R.string.settings_safety_contacts_add_n, new Object[]{String.valueOf(this.Q.size())}, c7639sQ);
                    C4506gi.a.a();
                    DA2.b(strJ, null, C4506gi.c().k, 0L, null, C1794Rg0.V, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ, 196608, 0, 131034);
                }
                break;
            default:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    String strI = AbstractC5952m63.i(this.Q.isEmpty() ? R.string.settings_voice_guardian_record_owner : R.string.settings_voice_guardian_add_voice, c7639sQ2);
                    C4506gi.a.a();
                    DA2.b(strI, null, C4506gi.c().k, 0L, null, C1794Rg0.V, null, 0L, null, null, 0L, 0, false, 1, 0, null, null, c7639sQ2, 196608, 3072, 122842);
                }
                break;
        }
        return UG2.a;
    }
}
