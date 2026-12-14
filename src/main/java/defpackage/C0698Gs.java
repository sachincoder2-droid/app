package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: Gs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0698Gs extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C1010Js T;
    public final /* synthetic */ InterfaceC7876tI0 U;
    public final /* synthetic */ InterfaceC0035Ai0 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0698Gs(C1010Js c1010Js, InterfaceC7876tI0 interfaceC7876tI0, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c1010Js;
        this.U = interfaceC7876tI0;
        this.V = interfaceC0035Ai0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0698Gs) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C0698Gs(this.T, this.U, this.V, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00d0  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object objU;
        XU xu = XU.O;
        int i = this.S;
        UG2 ug2 = UG2.a;
        if (i == 0) {
            Gg3.i(obj);
            C1010Js c1010Js = this.T;
            WS ws = c1010Js.b0;
            TX0 tx0 = new TX0(c1010Js, this.U, this.V);
            this.S = 1;
            ws.getClass();
            C6298nP1 c6298nP1 = (C6298nP1) tx0.a();
            if (c6298nP1 == null || ws.S0(c6298nP1, ws.j0)) {
                objU = ug2;
            } else {
                C2181Uz c2181Uz = new C2181Uz(1, AbstractC3162bg3.d(this));
                c2181Uz.w();
                TS ts = new TS(tx0, c2181Uz);
                C0282Cs c0282Cs = ws.f0;
                c0282Cs.getClass();
                C6298nP1 c6298nP2 = (C6298nP1) tx0.a();
                if (c6298nP2 == null) {
                    c2181Uz.l(ug2);
                } else {
                    c2181Uz.y(new C1(18, c0282Cs, ts));
                    C8266uk1 c8266uk1 = c0282Cs.a;
                    int i2 = new ZB0(0, c8266uk1.Q - 1, 1).P;
                    if (i2 < 0) {
                        c8266uk1.a(0, ts);
                        break;
                    }
                    while (true) {
                        C6298nP1 c6298nP3 = (C6298nP1) ((TS) c8266uk1.O[i2]).a.a();
                        if (c6298nP3 != null) {
                            C6298nP1 c6298nP1H = c6298nP2.h(c6298nP3);
                            if (!c6298nP1H.equals(c6298nP2)) {
                                if (!c6298nP1H.equals(c6298nP3)) {
                                    CancellationException cancellationException = new CancellationException("bringIntoView call interrupted by a newer, non-overlapping call");
                                    int i3 = c8266uk1.Q - 1;
                                    if (i3 <= i2) {
                                        while (true) {
                                            ((TS) c8266uk1.O[i2]).b.o(cancellationException);
                                            if (i3 == i2) {
                                                break;
                                            }
                                            i3++;
                                        }
                                    }
                                }
                            } else {
                                c8266uk1.a(i2 + 1, ts);
                                break;
                            }
                        }
                        if (i2 == 0) {
                            c8266uk1.a(0, ts);
                            break;
                        }
                        i2--;
                    }
                    if (!ws.k0) {
                        ws.T0();
                    }
                }
                objU = c2181Uz.u();
                if (objU != xu) {
                    objU = ug2;
                }
            }
            if (objU == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return ug2;
    }
}
