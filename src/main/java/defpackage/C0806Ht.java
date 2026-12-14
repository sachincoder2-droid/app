package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: Ht, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0806Ht implements InterfaceC3496cx {
    public final /* synthetic */ int O;
    public final /* synthetic */ AtomicReference P;

    public /* synthetic */ C0806Ht(AtomicReference atomicReference, int i) {
        this.O = i;
        this.P = atomicReference;
    }

    @Override // defpackage.InterfaceC3496cx
    public final Object s(C3229bx c3229bx) {
        switch (this.O) {
            case 0:
                this.P.set(c3229bx);
                return "Data closed";
            case 1:
                this.P.set(c3229bx);
                return "Data closed";
            case 2:
                this.P.set(c3229bx);
                return "acquireInputBuffer";
            case 3:
                this.P.set(c3229bx);
                return "mReleasedFuture";
            default:
                this.P.set(c3229bx);
                return "Terminate InputBuffer";
        }
    }
}
