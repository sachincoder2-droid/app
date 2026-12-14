package defpackage;

import android.os.SystemClock;

/* JADX INFO: renamed from: pR1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6842pR1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public long S;
    public int T;
    public int U;
    public final /* synthetic */ NR1 V;
    public final /* synthetic */ String W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6842pR1(InterfaceC4174fU interfaceC4174fU, NR1 nr1, String str) {
        super(2, interfaceC4174fU);
        this.V = nr1;
        this.W = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C6842pR1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C6842pR1(interfaceC4174fU, this.V, this.W);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        long jElapsedRealtime;
        int i;
        boolean z;
        XU xu = XU.O;
        int i2 = this.U;
        boolean z2 = true;
        try {
            if (i2 == 0) {
                Gg3.i(obj);
                if (!this.V.h) {
                    NR1 nr1 = this.V;
                    String str = "RING relay kick (" + this.W + "): relay not running, starting it";
                    nr1.getClass();
                    NR1.F(str);
                    this.V.R();
                    return UG2.a;
                }
                if (this.V.v) {
                    jElapsedRealtime = SystemClock.elapsedRealtime();
                    if (jElapsedRealtime - this.V.b0 >= 5000 && this.V.c0.compareAndSet(false, true)) {
                        int i3 = this.V.p;
                        this.V.N();
                        this.S = jElapsedRealtime;
                        this.T = i3;
                        this.U = 1;
                        if (R03.b(3000L, this) == xu) {
                            return xu;
                        }
                        i = i3;
                    }
                    return UG2.a;
                }
                NR1 nr2 = this.V;
                synchronized (nr2.o) {
                    z = nr2.g == null;
                }
                NR1 nr3 = this.V;
                String str2 = "RING relay kick (" + this.W + "): not open" + (z ? ", dialling now" : ", handshake in progress");
                nr3.getClass();
                NR1.F(str2);
                if (z) {
                    this.V.i = 1000L;
                    this.V.j();
                }
                return UG2.a;
            }
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = this.T;
            jElapsedRealtime = this.S;
            Gg3.i(obj);
            if (this.V.b0 < jElapsedRealtime) {
                z2 = false;
            }
            if (!z2 && this.V.v && i == this.V.p) {
                NR1 nr4 = this.V;
                String str3 = "RING relay kick (" + this.W + "): no pong in 3000ms, reconnecting";
                nr4.getClass();
                NR1.F(str3);
                this.V.A("ring: socket silent");
            } else if (z2) {
                NR1 nr5 = this.V;
                String str4 = "RING relay kick (" + this.W + "): socket answers";
                nr5.getClass();
                NR1.F(str4);
            }
            this.V.c0.set(false);
            return UG2.a;
        } catch (Throwable th) {
            this.V.c0.set(false);
            throw th;
        }
    }
}
