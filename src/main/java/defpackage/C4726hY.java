package defpackage;

/* JADX INFO: renamed from: hY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4726hY extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C2546Ym0 S;
    public final /* synthetic */ String T = "You are mini-Maya, a fast helper for the main Maya assistant. Answer the task directly and concisely. Reply in the same language/tone as the task (Hinglish if it's Hinglish). Plain text only.";
    public final /* synthetic */ String U;
    public final /* synthetic */ C2055Tt1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4726hY(C2546Ym0 c2546Ym0, String str, C2055Tt1 c2055Tt1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c2546Ym0;
        this.U = str;
        this.V = c2055Tt1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4726hY) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4726hY(this.S, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C2546Ym0 c2546Ym0 = this.S;
        boolean zI = c2546Ym0.i();
        String str = this.U;
        String str2 = this.T;
        String strA = null;
        String strA2 = zI ? c2546Ym0.a(str2, str) : null;
        if (strA2 == null) {
            C2055Tt1 c2055Tt1 = this.V;
            if (c2055Tt1.i()) {
                strA = c2055Tt1.a(str2, str);
            }
        } else {
            strA = strA2;
        }
        return (strA == null || AbstractC8011tn2.o(strA)) ? AbstractC0094Ax.r("success", "message", "Sub-agent se jawab nahi aaya — key galat ho sakti hai ya net issue.", false) : AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("Sub-agent result:\n", strA), true);
    }
}
