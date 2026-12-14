package defpackage;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class GR1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ NR1 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ boolean U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GR1(NR1 nr1, String str, boolean z, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = nr1;
        this.T = str;
        this.U = z;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((GR1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new GR1(this.S, this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        Jf3 jf3 = this.S.B;
        C0922Iw c0922Iw = jf3 instanceof C0922Iw ? (C0922Iw) jf3 : null;
        UG2 ug2 = UG2.a;
        if (c0922Iw != null && c0922Iw.d.b() && !AbstractC2894ag3.b(c0922Iw.b, "ring")) {
            NR1 nr1 = this.S;
            int iIncrementAndGet = nr1.K;
            if (iIncrementAndGet == 0) {
                iIncrementAndGet = nr1.J.incrementAndGet();
            }
            NR1 nr2 = this.S;
            nr2.K = 0;
            nr2.H(new JSONObject().put("to_device", c0922Iw.d.a).put("type", "voice.call.line").put("payload", new JSONObject().put("call_id", c0922Iw.a).put("seq", iIncrementAndGet).put("text", this.T).put("final", true).put("cut", this.U)));
        }
        return ug2;
    }
}
