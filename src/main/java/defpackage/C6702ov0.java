package defpackage;

import android.content.Context;
import java.io.File;

/* JADX INFO: renamed from: ov0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6702ov0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ Object U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6702ov0(Context context, Object obj, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
        this.U = obj;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C6702ov0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C6702ov0(this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C4545gr1 c4545gr1 = C4545gr1.a;
            Context context = this.T;
            Object obj2 = this.U;
            this.S = 1;
            Context applicationContext = context.getApplicationContext();
            if (!C4545gr1.b) {
                C4545gr1.h(applicationContext);
            }
            InterfaceC0096Ax1 interfaceC0096Ax1A = C4545gr1.a(c4545gr1, applicationContext);
            if (interfaceC0096Ax1A instanceof C9658zx1) {
                obj = C8770wd3.Y.t(applicationContext, C7345rJ1.a, ((C9658zx1) interfaceC0096Ax1A).a, obj2, this);
            } else {
                if (!(interfaceC0096Ax1A instanceof C9390yx1)) {
                    throw new C6288nN();
                }
                try {
                    File file = AbstractC3806e6.a;
                    AbstractC3806e6.c("TTS-LOCAL speed not run: " + ((C9390yx1) interfaceC0096Ax1A).a.b());
                } catch (Throwable unused) {
                }
                C9390yx1 c9390yx1 = (C9390yx1) interfaceC0096Ax1A;
                obj = new C7758sr1(c9390yx1.a.b(), c9390yx1.a);
            }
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
