package defpackage;

import android.os.SystemClock;

/* JADX INFO: renamed from: it1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5087it1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ EnumC9374yt1 U;
    public final /* synthetic */ long V;
    public final /* synthetic */ UU1 W;
    public final /* synthetic */ InterfaceC6123mk1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5087it1(boolean z, EnumC9374yt1 enumC9374yt1, long j, UU1 uu1, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = z;
        this.U = enumC9374yt1;
        this.V = j;
        this.W = uu1;
        this.X = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5087it1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C5087it1(this.T, this.U, this.V, this.W, this.X, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0029  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        long j;
        XU xu = XU.O;
        int i = this.S;
        UG2 ug2 = UG2.a;
        if (i == 0) {
            Gg3.i(obj);
            if (!this.T) {
                return ug2;
            }
            EnumC9374yt1 enumC9374yt1 = EnumC9374yt1.HOME_HELLO;
            EnumC9374yt1 enumC9374yt2 = this.U;
            long j2 = this.V;
            if (enumC9374yt2 != enumC9374yt1) {
                j = j2 + 8000;
            } else {
                UU1 uu1 = this.W;
                if (uu1 instanceof TU1) {
                    TU1 tu1 = (TU1) uu1;
                    j = tu1.a + ((long) (tu1.b * 0.86f)) + 700;
                } else if (uu1 instanceof SU1) {
                    j = 1400 + j2;
                } else {
                    j = j2 + 8000;
                }
            }
            long jC = AbstractC9316yf3.c(Math.min(j, j2 + 8000) - SystemClock.uptimeMillis(), 0L);
            this.S = 1;
            if (R03.b(jC, this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        this.X.setValue(Boolean.TRUE);
        return ug2;
    }
}
