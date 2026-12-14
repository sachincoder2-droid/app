package defpackage;

import java.util.Locale;

/* JADX INFO: renamed from: Gr0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0695Gr0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ String S;
    public final /* synthetic */ C1526Or0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0695Gr0(String str, C1526Or0 c1526Or0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = str;
        this.T = c1526Or0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0695Gr0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C0695Gr0(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        String str = this.S;
        Gg3.i(obj);
        try {
            KT1 kt1 = new KT1();
            kt1.f("https://sync.hunterislive.online/home/genuine/".concat(str.toUpperCase(Locale.ROOT)));
            kt1.b();
            GU1 gu1F = this.T.d.b(kt1.a()).f();
            try {
                LQ1 lq1 = AbstractC2950au0.a;
                Integer num = new Integer(gu1F.R);
                C6026mO1 c6026mO1 = gu1F.U;
                InterfaceC0287Ct0 interfaceC0287Ct0C = AbstractC2950au0.c(num, c6026mO1 != null ? c6026mO1.y() : null, str);
                AbstractC8254uh3.a(gu1F, null);
                return interfaceC0287Ct0C;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC8254uh3.a(gu1F, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            e.getMessage();
            return C0079At0.a;
        }
    }
}
