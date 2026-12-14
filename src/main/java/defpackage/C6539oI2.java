package defpackage;

import android.content.Context;
import com.getmaya.android.R;
import java.io.File;
import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: oI2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6539oI2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C8682wI2 T;
    public final /* synthetic */ C4665hI2 U;
    public final /* synthetic */ Context V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6539oI2(C8682wI2 c8682wI2, C4665hI2 c4665hI2, Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c8682wI2;
        this.U = c4665hI2;
        this.V = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C6539oI2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C6539oI2(this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        C8682wI2 c8682wI2 = this.T;
        try {
            if (i != 0) {
                if (i == 1) {
                    Gg3.i(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj);
                }
                return UG2.a;
            }
            Gg3.i(obj);
            C4665hI2 c4665hI2 = this.U;
            this.S = 1;
            obj = C8682wI2.a(c8682wI2, c4665hI2, this);
            if (obj == xu) {
                return xu;
            }
            File file = (File) obj;
            C2544Yl2 c2544Yl2 = c8682wI2.e;
            G10 g10 = new G10(file);
            c2544Yl2.getClass();
            c2544Yl2.j(null, g10);
            Context context = this.V;
            this.S = 2;
            if (C8682wI2.b(c8682wI2, file, context, this) == xu) {
                return xu;
            }
        } catch (C5199jI2 e) {
            e.getMessage();
            C2544Yl2 c2544Yl3 = c8682wI2.e;
            D10 d10 = new D10(e.O, e.P);
            c2544Yl3.getClass();
            c2544Yl3.j(null, d10);
        } catch (CancellationException unused) {
            C2544Yl2 c2544Yl4 = c8682wI2.e;
            D10 d11 = new D10(7, AbstractC8765wc3.h(c8682wI2.a, R.string.system_update_err_cancelled, new Object[0]));
            c2544Yl4.getClass();
            c2544Yl4.j(null, d11);
        } catch (Throwable unused2) {
            C2544Yl2 c2544Yl5 = c8682wI2.e;
            D10 d12 = new D10(9, AbstractC8765wc3.h(c8682wI2.a, R.string.system_update_err_unknown, new Object[0]));
            c2544Yl5.getClass();
            c2544Yl5.j(null, d12);
        }
        return UG2.a;
    }
}
