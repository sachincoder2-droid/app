package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class K30 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ N30 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K30(N30 n30, String str, String str2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = n30;
        this.T = str;
        this.U = str2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((K30) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new K30(this.S, this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        String strY;
        Gg3.i(obj);
        N30 n30 = this.S;
        String str = this.T;
        String str2 = this.U;
        n30.getClass();
        try {
            KT1 kt1 = new KT1();
            kt1.f(str);
            kt1.c.g("User-Agent", str2);
            kt1.c.g("Accept-Language", "en-IN,en;q=0.9,hi;q=0.8");
            GU1 gu1F = n30.b.b(kt1.a()).f();
            try {
                if (gu1F.c()) {
                    C6026mO1 c6026mO1 = gu1F.U;
                    if (c6026mO1 != null) {
                        strY = c6026mO1.y();
                    }
                    AbstractC8254uh3.a(gu1F, null);
                    return strY;
                }
                n30.a = "HTTP " + gu1F.R;
                strY = null;
                AbstractC8254uh3.a(gu1F, null);
                return strY;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC8254uh3.a(gu1F, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = e.getClass().getSimpleName();
            }
            n30.a = message;
            return null;
        }
    }
}
