package defpackage;

import android.speech.SpeechRecognizer;

/* JADX INFO: renamed from: kv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5629kv extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C7504rv S;
    public final /* synthetic */ InterfaceC0139Bi0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5629kv(C7504rv c7504rv, C11 c11, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c7504rv;
        this.T = c11;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C5629kv c5629kv = (C5629kv) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c5629kv.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C5629kv(this.S, (C11) this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C7504rv c7504rv = this.S;
        InterfaceC0139Bi0 interfaceC0139Bi0 = this.T;
        if (SpeechRecognizer.isRecognitionAvailable(c7504rv.a)) {
            c7504rv.h = false;
            c7504rv.i = 0;
            c7504rv.j = false;
            c7504rv.k = interfaceC0139Bi0;
            c7504rv.b.postDelayed(c7504rv.v, 700L);
            c7504rv.b.postDelayed(c7504rv.w, 28700L);
        } else {
            c7504rv.e();
            interfaceC0139Bi0.k(EnumC4827hv.Q);
        }
        return UG2.a;
    }
}
