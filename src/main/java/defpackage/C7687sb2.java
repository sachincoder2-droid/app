package defpackage;

import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: sb2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7687sb2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7687sb2(String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C7687sb2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C7687sb2 c7687sb2 = new C7687sb2(this.T, interfaceC4174fU);
        c7687sb2.S = obj;
        return c7687sb2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Gg3.i(obj);
        String str = this.T;
        try {
            C4005eq1 c4005eq1A = C4516gk0.b.a();
            TimeUnit timeUnit = TimeUnit.SECONDS;
            c4005eq1A.b(8L, timeUnit);
            c4005eq1A.e(8L, timeUnit);
            c4005eq1A.a(12L, timeUnit);
            C4273fq1 c4273fq1 = new C4273fq1(c4005eq1A);
            KT1 kt1 = new KT1();
            kt1.f(str);
            kt1.b();
            GU1 gu1F = c4273fq1.b(kt1.a()).f();
            try {
                boolean z = gu1F.R == 200;
                AbstractC8254uh3.a(gu1F, null);
                nu1 = Boolean.valueOf(z);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC8254uh3.a(gu1F, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            nu1 = new NU1(th3);
        }
        return nu1 instanceof NU1 ? Boolean.FALSE : nu1;
    }
}
