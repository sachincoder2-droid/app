package defpackage;

import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: dA1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3561dA1 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C5434kA1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3561dA1(C5434kA1 c5434kA1, int i) {
        super(0);
        this.P = i;
        this.Q = c5434kA1;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                C5434kA1 c5434kA1 = this.Q;
                c5434kA1.getClass();
                return C5124j2.f.l(c5434kA1.a).e();
            default:
                C4005eq1 c4005eq1 = new C4005eq1();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                c4005eq1.b(15L, timeUnit);
                c4005eq1.e(60L, timeUnit);
                c4005eq1.f(60L, timeUnit);
                C4273fq1 c4273fq1 = new C4273fq1(c4005eq1);
                C5434kA1 c5434kA2 = this.Q;
                return new C5970mA1(new C2231Vl1(c4273fq1, new C3561dA1(c5434kA2, 0), new C8006tm1(c5434kA2, 6), 1));
        }
    }
}
