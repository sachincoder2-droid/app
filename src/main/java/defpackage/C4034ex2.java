package defpackage;

import com.getmaya.android.R;

/* JADX INFO: renamed from: ex2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4034ex2 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C1029Jw2 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4034ex2(C1029Jw2 c1029Jw2, int i) {
        super(3);
        this.P = i;
        this.Q = c1029Jw2;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        String strF;
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    AbstractC8051tx2.f(0, c7639sQ, AbstractC5952m63.j(R.string.toolsui_term_dropped, new Object[]{String.valueOf(this.Q.i.e)}, c7639sQ));
                }
                break;
            default:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    long j = this.Q.j;
                    if (j >= 1048576) {
                        long j2 = 10;
                        long j3 = (j * j2) / 1048576;
                        strF = (j3 / j2) + "." + (j3 % j2) + " MB";
                    } else {
                        strF = j >= 1024 ? AbstractC1329Mu.f(j / 1024, " KB") : AbstractC1329Mu.f(j, " B");
                    }
                    AbstractC8051tx2.f(0, c7639sQ2, AbstractC5952m63.j(R.string.toolsui_term_skipped, new Object[]{strF}, c7639sQ2));
                }
                break;
        }
        return UG2.a;
    }
}
