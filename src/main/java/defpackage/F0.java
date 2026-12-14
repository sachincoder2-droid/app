package defpackage;

import com.getmaya.android.R;

/* JADX INFO: loaded from: classes.dex */
public final class F0 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ long Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ F0(int i, long j) {
        super(3);
        this.P = i;
        this.Q = j;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.shell_common_try_again, c7639sQ), null, this.Q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ, 0, 0, 131066);
                }
                break;
            case 1:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    Sg3.c(this.Q, c7639sQ2, 0);
                }
                break;
            case 2:
                C7639sQ c7639sQ3 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    Sg3.c(this.Q, c7639sQ3, 0);
                }
                break;
            case 3:
                C7639sQ c7639sQ4 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ4.F()) {
                    c7639sQ4.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.shell_common_save, c7639sQ4), null, this.Q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ4, 0, 0, 131066);
                }
                break;
            case 4:
                C7639sQ c7639sQ5 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ5.F()) {
                    c7639sQ5.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.shell_common_save, c7639sQ5), null, this.Q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ5, 0, 0, 131066);
                }
                break;
            default:
                C7639sQ c7639sQ6 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ6.F()) {
                    c7639sQ6.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.shell_common_save, c7639sQ6), null, this.Q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ6, 0, 0, 131066);
                }
                break;
        }
        return UG2.a;
    }
}
