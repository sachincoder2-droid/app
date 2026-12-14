package defpackage;

import android.content.Context;
import android.os.PowerManager;
import com.getmaya.android.ui.UnlockActivity;
import java.io.Serializable;

/* JADX INFO: renamed from: cH2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3322cH2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public Serializable S;
    public int T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ EH2 V;
    public final /* synthetic */ long W;
    public final /* synthetic */ String X;
    public final /* synthetic */ PowerManager.WakeLock Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3322cH2(Context context, EH2 eh2, long j, String str, PowerManager.WakeLock wakeLock, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = context;
        this.V = eh2;
        this.W = j;
        this.X = str;
        this.Y = wakeLock;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3322cH2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C3322cH2(this.U, this.V, this.W, this.X, this.Y, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws Throwable {
        Object objD;
        XU xu = XU.O;
        int i = this.T;
        PowerManager.WakeLock wakeLock = this.Y;
        Context context = this.U;
        try {
            if (i == 0) {
                Gg3.i(obj);
                C5731lH2 c5731lH2 = UnlockActivity.P;
                EH2 eh2 = this.V;
                long j = this.W;
                String str = this.X;
                PowerManager.WakeLock wakeLock2 = this.Y;
                this.T = 1;
                objD = c5731lH2.d(context, eh2, j, str, wakeLock2, this);
                if (objD == xu) {
                    return xu;
                }
            } else {
                if (i != 1) {
                    if (i == 2) {
                        CH2 ch2 = (CH2) this.S;
                        Gg3.i(obj);
                        return ch2;
                    }
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Throwable th = (Throwable) this.S;
                    Gg3.i(obj);
                    throw th;
                }
                Gg3.i(obj);
                objD = obj;
            }
            CH2 ch3 = (CH2) objD;
            if (ch3 == null) {
                ch3 = CH2.TIMED_OUT;
            }
            C1303Mn1 c1303Mn1 = C1303Mn1.P;
            C3055bH2 c3055bH2 = new C3055bH2(context, wakeLock, null);
            this.S = ch3;
            this.T = 2;
            return AbstractC5030if3.h(c1303Mn1, c3055bH2, this) == xu ? xu : ch3;
        } catch (Throwable th2) {
            C1303Mn1 c1303Mn2 = C1303Mn1.P;
            C3055bH2 c3055bH3 = new C3055bH2(context, wakeLock, null);
            this.S = th2;
            this.T = 3;
            if (AbstractC5030if3.h(c1303Mn2, c3055bH3, this) == xu) {
                return xu;
            }
            throw th2;
        }
    }
}
