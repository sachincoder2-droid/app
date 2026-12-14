package defpackage;

import java.io.File;
import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: sI2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7610sI2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C8682wI2 T;
    public final /* synthetic */ C4665hI2 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7610sI2(C8682wI2 c8682wI2, C4665hI2 c4665hI2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c8682wI2;
        this.U = c4665hI2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C7610sI2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C7610sI2(this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        Object d10 = E10.a;
        C4665hI2 c4665hI2 = this.U;
        C8682wI2 c8682wI2 = this.T;
        try {
            if (i == 0) {
                Gg3.i(obj);
                this.S = 1;
                obj = C8682wI2.a(c8682wI2, c4665hI2, this);
                if (obj == xu) {
                    return xu;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            File file = (File) obj;
            C2544Yl2 c2544Yl2 = c8682wI2.e;
            G10 g10 = new G10(file);
            c2544Yl2.getClass();
            c2544Yl2.j(null, g10);
            C8682wI2.n("UPDATE auto v" + c4665hI2.a + ": ready " + (file.length() / ((long) 1024)) + " KB");
            c8682wI2.h();
        } catch (C5199jI2 e) {
            int i2 = c4665hI2.a;
            String message = e.getMessage();
            StringBuilder sbH = AbstractC6079mb1.h("UPDATE auto v", i2, ": failed ");
            int i3 = e.O;
            sbH.append(NK.q(i3));
            sbH.append(" ");
            sbH.append(message);
            String string = sbH.toString();
            c8682wI2.getClass();
            C8682wI2.n(string);
            int iC = AbstractC0094Ax.C(i3);
            if (iC == 3 || iC == 4) {
                d10 = new D10(i3, e.P);
            }
            C2544Yl2 c2544Yl3 = c8682wI2.e;
            c2544Yl3.getClass();
            c2544Yl3.j(null, d10);
        } catch (CancellationException unused) {
            C2544Yl2 c2544Yl4 = c8682wI2.e;
            c2544Yl4.getClass();
            c2544Yl4.j(null, d10);
        } catch (Throwable th) {
            String str = "UPDATE auto v" + c4665hI2.a + ": failed " + th.getClass().getSimpleName();
            c8682wI2.getClass();
            C8682wI2.n(str);
            C2544Yl2 c2544Yl5 = c8682wI2.e;
            c2544Yl5.getClass();
            c2544Yl5.j(null, d10);
        }
        return UG2.a;
    }
}
