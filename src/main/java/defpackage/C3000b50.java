package defpackage;

import com.getmaya.android.R;

/* JADX INFO: renamed from: b50, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3000b50 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Q40 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3000b50(Q40 q40, int i) {
        super(2);
        this.P = i;
        this.Q = q40;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    Q40 q40 = this.Q;
                    String strI = q40 != null ? q40.a : null;
                    c7639sQ.b0(-1396166208);
                    if (strI == null) {
                        strI = AbstractC5952m63.i(R.string.settings_safety_email_host_placeholder, c7639sQ);
                    }
                    c7639sQ.r(false);
                    DA2.b(strI, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ, 0, 0, 131070);
                }
                break;
            default:
                C7639sQ c7639sQ2 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    Q40 q41 = this.Q;
                    DA2.b(String.valueOf(q41 != null ? q41.b : 465), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ2, 0, 0, 131070);
                }
                break;
        }
        return UG2.a;
    }
}
