package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: zL1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C9497zL1 extends M implements AL1, InterfaceC8659wD {
    public final InterfaceC8659wD R;

    public C9497zL1(PU pu, C2053Tt c2053Tt) {
        super(pu, true);
        this.R = c2053Tt;
    }

    @Override // defpackage.C5181jE0
    public final void E(CancellationException cancellationException) {
        this.R.g(cancellationException);
        B(cancellationException);
    }

    @Override // defpackage.AO1
    public final Object a(InterfaceC4174fU interfaceC4174fU) {
        return this.R.a(interfaceC4174fU);
    }

    @Override // defpackage.C42
    public final boolean b(Throwable th) {
        return this.R.b(th);
    }

    @Override // defpackage.C5181jE0, defpackage.SD0
    public final void g(CancellationException cancellationException) {
        if (e0()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new UD0(I(), null, this);
        }
        E(cancellationException);
    }

    @Override // defpackage.AO1
    public final C1533Ot iterator() {
        return this.R.iterator();
    }

    @Override // defpackage.C42
    public final Object k(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return this.R.k(interfaceC4174fU, obj);
    }

    @Override // defpackage.AO1
    public final Object n(InterfaceC4174fU interfaceC4174fU) {
        return this.R.n(interfaceC4174fU);
    }

    @Override // defpackage.C42
    public final void q(MG0 mg0) {
        this.R.q(mg0);
    }

    @Override // defpackage.AO1
    public final Object r() {
        return this.R.r();
    }

    @Override // defpackage.C42
    public final Object s(Object obj) {
        return this.R.s(obj);
    }

    @Override // defpackage.C42
    public final boolean u() {
        return this.R.u();
    }

    @Override // defpackage.M
    public final void v0(Throwable th, boolean z) {
        if (this.R.b(th) || z) {
            return;
        }
        AbstractC6327nW2.d(this.Q, th);
    }

    @Override // defpackage.M
    public final void w0(Object obj) {
        this.R.b(null);
    }
}
