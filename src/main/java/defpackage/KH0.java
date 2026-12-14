package defpackage;

import java.util.List;
import javax.net.SocketFactory;

/* JADX INFO: loaded from: classes.dex */
public final class KH0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ int T;
    public final /* synthetic */ List U;
    public final /* synthetic */ int V;
    public final /* synthetic */ int W;
    public final /* synthetic */ SocketFactory X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KH0(int i, List list, int i2, int i3, SocketFactory socketFactory, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = i;
        this.U = list;
        this.V = i2;
        this.W = i3;
        this.X = socketFactory;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((KH0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new KH0(this.T, this.U, this.V, this.W, this.X, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            JH0 jh0 = new JH0(this.U, A42.a(this.T), this.V, this.W, this.X, null);
            this.S = 1;
            obj = AbstractC8746wY2.h(jh0, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return obj;
    }
}
