package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class BG0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C9368ys S;
    public final /* synthetic */ LT1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BG0(C9368ys c9368ys, LT1 lt1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c9368ys;
        this.T = lt1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((BG0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new BG0(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C9368ys c9368ys = this.S;
        LT1 lt1 = this.T;
        c9368ys.getClass();
        try {
            GU1 gu1F = c9368ys.c.b(lt1).f();
            try {
                C6026mO1 c6026mO1 = gu1F.U;
                String strY = c6026mO1 != null ? c6026mO1.y() : null;
                if (strY == null) {
                    strY = "";
                }
                if (gu1F.c()) {
                    if (AbstractC8011tn2.o(strY)) {
                    }
                    AbstractC8254uh3.a(gu1F, null);
                    return strY;
                }
                c9368ys.b = "HTTP " + gu1F.R + ": " + AbstractC5868ln2.p0(120, strY);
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
            c9368ys.b = message;
            return null;
        }
    }
}
