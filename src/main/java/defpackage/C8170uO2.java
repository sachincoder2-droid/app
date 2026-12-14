package defpackage;

import android.media.AudioTrack;

/* JADX INFO: renamed from: uO2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8170uO2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ AO2 U;
    public final /* synthetic */ int V;
    public final /* synthetic */ AudioTrack W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8170uO2(AO2 ao2, int i, AudioTrack audioTrack, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = ao2;
        this.V = i;
        this.W = audioTrack;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8170uO2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C8170uO2 c8170uO2 = new C8170uO2(this.U, this.V, this.W, interfaceC4174fU);
        c8170uO2.T = obj;
        return c8170uO2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        byte[] bArr;
        Object nu1;
        XU xu = XU.O;
        int i = this.S;
        UG2 ug2 = UG2.a;
        try {
            if (i == 0) {
                Gg3.i(obj);
                WU wu = (WU) this.T;
                if (!this.U.s && this.U.Q0.get() <= 0) {
                    AO2 ao2 = this.U;
                    int i2 = this.V;
                    this.T = wu;
                    this.S = 1;
                    if (AO2.e(ao2, i2, this) == xu) {
                        return xu;
                    }
                }
                return ug2;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
            nu1 = new Integer(this.W.write(bArr, 0, bArr.length));
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        bArr = (byte[]) AbstractC5135j40.a.getValue();
        this.U.w0 = System.currentTimeMillis() + ((long) 180) + 200;
        Object num = new Integer(-1);
        if (nu1 instanceof NU1) {
            nu1 = num;
        }
        int iIntValue = ((Number) nu1).intValue();
        if (this.U.X0) {
            AO2.f(this.U, bArr, iIntValue, this.W, false);
        }
        AbstractC5733lI0.c("earcon", "filler-played");
        return ug2;
    }
}
