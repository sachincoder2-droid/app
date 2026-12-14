package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: i00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4849i00 extends AbstractRunnableC2168Uv2 {
    public int Q;

    public AbstractC4849i00(int i) {
        super(0L, AbstractC2960aw2.g);
        this.Q = i;
    }

    public abstract void b(Object obj, CancellationException cancellationException);

    public abstract InterfaceC4174fU d();

    public Throwable g(Object obj) {
        C5752lN c5752lN = obj instanceof C5752lN ? (C5752lN) obj : null;
        if (c5752lN != null) {
            return c5752lN.a;
        }
        return null;
    }

    public Object i(Object obj) {
        return obj;
    }

    public final void j(Throwable th, Throwable th2) {
        if (th == null && th2 == null) {
            return;
        }
        if (th != null && th2 != null) {
            AbstractC4887i73.a(th, th2);
        }
        if (th == null) {
            th = th2;
        }
        AbstractC6327nW2.d(d().h(), new C3108bV("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object k();

    @Override // java.lang.Runnable
    public final void run() {
        Object nu1 = UG2.a;
        C3731dp c3731dp = this.P;
        try {
            C4313g00 c4313g00 = (C4313g00) d();
            InterfaceC4174fU interfaceC4174fU = c4313g00.S;
            Object obj = c4313g00.U;
            PU puH = interfaceC4174fU.h();
            Object objE = AbstractC5957m73.e(puH, obj);
            NG2 ng2P = objE != AbstractC5957m73.a ? ZF2.p(interfaceC4174fU, puH, objE) : null;
            try {
                PU puH2 = interfaceC4174fU.h();
                Object objK = k();
                Throwable thG = g(objK);
                SD0 sd0 = (thG == null && AbstractC4857i13.c(this.Q)) ? (SD0) puH2.N(Rg3.X) : null;
                if (sd0 != null && !sd0.c()) {
                    CancellationException cancellationExceptionV = sd0.V();
                    b(objK, cancellationExceptionV);
                    interfaceC4174fU.l(new NU1(cancellationExceptionV));
                } else if (thG != null) {
                    interfaceC4174fU.l(new NU1(thG));
                } else {
                    interfaceC4174fU.l(i(objK));
                }
                if (ng2P == null || ng2P.y0()) {
                    AbstractC5957m73.b(puH, objE);
                }
                try {
                    c3731dp.getClass();
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                j(null, OU1.a(nu1));
            } catch (Throwable th2) {
                if (ng2P == null || ng2P.y0()) {
                    AbstractC5957m73.b(puH, objE);
                }
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                c3731dp.getClass();
            } catch (Throwable th4) {
                nu1 = new NU1(th4);
            }
            j(th3, OU1.a(nu1));
        }
    }
}
