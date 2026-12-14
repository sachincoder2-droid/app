package defpackage;

import android.content.Context;
import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: xB1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8921xB1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ int U;
    public final /* synthetic */ C8322uy1 V;
    public final /* synthetic */ InterfaceC6123mk1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8921xB1(Context context, int i, C8322uy1 c8322uy1, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
        this.U = i;
        this.V = c8322uy1;
        this.W = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8921xB1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C8921xB1(this.T, this.U, this.V, this.W, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        AbstractC0929Ix2 c0825Hx2;
        C0513Ex2 c0513Ex2;
        XU xu = XU.O;
        int i = this.S;
        try {
            if (i == 0) {
                Gg3.i(obj);
                C0409Dx2 c0409Dx2 = C0409Dx2.a;
                Context context = this.T;
                this.S = 1;
                obj = c0409Dx2.c(context, this);
                if (obj == xu) {
                    return xu;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            c0825Hx2 = (AbstractC0929Ix2) obj;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            String message = e2.getMessage();
            if (message == null) {
                message = "";
            }
            c0825Hx2 = new C0825Hx2(message);
        }
        C8322uy1 c8322uy1 = this.V;
        if (c8322uy1.h() == this.U) {
            if (c0825Hx2.equals(C0721Gx2.g)) {
                c0513Ex2 = new C0513Ex2("Working: Termux took a command from Maya and answered.", 7, "Test again");
            } else if (c0825Hx2.equals(C0721Gx2.b)) {
                c0513Ex2 = new C0513Ex2("Termux is installed and allowed, but it is still set to refuse other apps. That is switched on once, inside Termux, and no app can do it for you. Tap the button: the line is copied and Termux opens. Press and hold on its screen, tap Paste, then Enter. Then come back and tap Test.", 8, "Copy line, open Termux");
            } else if (c0825Hx2.equals(C0721Gx2.f)) {
                c0513Ex2 = new C0513Ex2("Termux is installed and allowed, but it is not running and Android would not let Maya start it. Open Termux once and leave it in the background, then tap Test. If this keeps happening, set Termux's battery use to Unrestricted.", 9, "Open Termux");
            } else if (c0825Hx2.equals(C0721Gx2.c)) {
                c0513Ex2 = new C0513Ex2("Termux took the command and did not answer in time. Open Termux once so it can finish setting itself up, then tap Test.", 9, "Open Termux");
            } else if (c0825Hx2.equals(C0721Gx2.d)) {
                c0513Ex2 = C0675Gm0.r(C1137Kx2.d);
            } else if (c0825Hx2.equals(C0721Gx2.e)) {
                c0513Ex2 = C0675Gm0.r(C1137Kx2.f);
            } else {
                if (!(c0825Hx2 instanceof C0825Hx2)) {
                    throw new C6288nN();
                }
                String str = ((C0825Hx2) c0825Hx2).b;
                c0513Ex2 = new C0513Ex2(AbstractC6079mb1.e("Termux did not run the test command", AbstractC8011tn2.o(str) ? "." : ": ".concat(AbstractC5868ln2.p0(160, AbstractC5868ln2.s0(str).toString())), " Open Termux and look, then tap Test."), 9, "Open Termux");
            }
            this.W.setValue(c0513Ex2);
            c8322uy1.i(0);
        }
        return UG2.a;
    }
}
