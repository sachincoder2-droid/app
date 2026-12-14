package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes2.dex */
public final class B42 extends B22 {
    public final /* synthetic */ AtomicReferenceArray S;

    public B42(long j, B42 b42, int i) {
        super(j, b42, i);
        this.S = new AtomicReferenceArray(A42.f);
    }

    @Override // defpackage.B22
    public final int g() {
        return A42.f;
    }

    @Override // defpackage.B22
    public final void h(int i, PU pu) {
        this.S.set(i, A42.e);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.Q + ", hashCode=" + hashCode() + ']';
    }
}
