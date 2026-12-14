package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: g00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4313g00 extends AbstractC4849i00 implements YU, InterfaceC4174fU {
    public static final /* synthetic */ AtomicReferenceFieldUpdater V = AtomicReferenceFieldUpdater.newUpdater(C4313g00.class, Object.class, "_reusableCancellableContinuation$volatile");
    public final QU R;
    public final InterfaceC4174fU S;
    public Object T;
    public final Object U;
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;

    public C4313g00(QU qu, AbstractC4710hU abstractC4710hU) {
        super(-1);
        this.R = qu;
        this.S = abstractC4710hU;
        this.T = AbstractC7797t03.a;
        this.U = abstractC4710hU.h().C(0, C3924eY1.r0);
    }

    @Override // defpackage.AbstractC4849i00
    public final void b(Object obj, CancellationException cancellationException) {
        if (obj instanceof C6020mN) {
            ((C6020mN) obj).b.k(cancellationException);
        }
    }

    @Override // defpackage.AbstractC4849i00
    public final InterfaceC4174fU d() {
        return this;
    }

    @Override // defpackage.YU
    public final YU e() {
        InterfaceC4174fU interfaceC4174fU = this.S;
        if (interfaceC4174fU instanceof YU) {
            return (YU) interfaceC4174fU;
        }
        return null;
    }

    @Override // defpackage.InterfaceC4174fU
    public final PU h() {
        return this.S.h();
    }

    @Override // defpackage.AbstractC4849i00
    public final Object k() {
        Object obj = this.T;
        this.T = AbstractC7797t03.a;
        return obj;
    }

    @Override // defpackage.InterfaceC4174fU
    public final void l(Object obj) {
        InterfaceC4174fU interfaceC4174fU = this.S;
        PU puH = interfaceC4174fU.h();
        Throwable thA = OU1.a(obj);
        Object c5752lN = thA == null ? obj : new C5752lN(thA, false);
        QU qu = this.R;
        if (qu.u0()) {
            this.T = c5752lN;
            this.Q = 0;
            qu.s0(puH, this);
            return;
        }
        J70 j70A = AbstractC6511oB2.a();
        if (j70A.z0()) {
            this.T = c5752lN;
            this.Q = 0;
            j70A.w0(this);
            return;
        }
        j70A.y0(true);
        try {
            PU puH2 = interfaceC4174fU.h();
            Object objE = AbstractC5957m73.e(puH2, this.U);
            try {
                interfaceC4174fU.l(obj);
                AbstractC5957m73.b(puH2, objE);
                while (j70A.B0()) {
                }
            } catch (Throwable th) {
                AbstractC5957m73.b(puH2, objE);
                throw th;
            }
        } catch (Throwable th2) {
            try {
                j(th2, null);
            } finally {
                j70A.v0(true);
            }
        }
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.R + ", " + WW.h(this.S) + ']';
    }
}
