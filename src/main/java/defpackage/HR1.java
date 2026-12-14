package defpackage;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class HR1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ NR1 S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HR1(InterfaceC4174fU interfaceC4174fU, NR1 nr1, String str) {
        super(2, interfaceC4174fU);
        this.S = nr1;
        this.T = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((HR1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new HR1(interfaceC4174fU, this.S, this.T);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        Jf3 jf3 = this.S.B;
        C0922Iw c0922Iw = jf3 instanceof C0922Iw ? (C0922Iw) jf3 : null;
        UG2 ug2 = UG2.a;
        if (c0922Iw != null && c0922Iw.d.b() && c0922Iw.d.g && !AbstractC2894ag3.b(c0922Iw.b, "ring")) {
            NR1 nr1 = this.S;
            if (nr1.K == 0) {
                nr1.K = nr1.J.incrementAndGet();
            }
            this.S.H(new JSONObject().put("to_device", c0922Iw.d.a).put("type", "voice.call.line").put("payload", new JSONObject().put("call_id", c0922Iw.a).put("seq", this.S.K).put("text", this.T).put("final", false).put("cut", false)));
        }
        return ug2;
    }
}
