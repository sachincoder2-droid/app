package defpackage;

import java.util.List;

/* JADX INFO: renamed from: um0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8273um0 extends C5855lk1 {
    /* JADX WARN: Illegal instructions before constructor call */
    public C8273um0(int i, C0549Fg2 c0549Fg2) {
        InterfaceC0139Bi0 c2393Xa;
        synchronized (AbstractC0757Hg2.b) {
            List list = AbstractC0757Hg2.h;
            c2393Xa = (InterfaceC0139Bi0) AbstractC6552oM.i0(list);
            c2393Xa = c2393Xa == null ? new C2393Xa(15, list) : c2393Xa;
        }
        super(i, c0549Fg2, null, c2393Xa);
    }

    @Override // defpackage.C5855lk1
    public final C5855lk1 B(InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0139Bi0 interfaceC0139Bi1) {
        return (C5855lk1) ((AbstractC0133Bg2) AbstractC0757Hg2.f(new C2265Vu(15, new C8005tm0(interfaceC0139Bi0, interfaceC0139Bi1, 0))));
    }

    @Override // defpackage.C5855lk1, defpackage.AbstractC0133Bg2
    public final void c() {
        synchronized (AbstractC0757Hg2.b) {
            int i = this.d;
            if (i >= 0) {
                AbstractC0757Hg2.u(i);
                this.d = -1;
            }
        }
    }

    @Override // defpackage.C5855lk1, defpackage.AbstractC0133Bg2
    public final void k() {
        L63.c();
        throw null;
    }

    @Override // defpackage.C5855lk1, defpackage.AbstractC0133Bg2
    public final void l() {
        L63.c();
        throw null;
    }

    @Override // defpackage.C5855lk1, defpackage.AbstractC0133Bg2
    public final void m() {
        AbstractC0757Hg2.a();
    }

    @Override // defpackage.C5855lk1, defpackage.AbstractC0133Bg2
    public final AbstractC0133Bg2 t(InterfaceC0139Bi0 interfaceC0139Bi0) {
        return (AbstractC0133Bg2) AbstractC0757Hg2.f(new C2265Vu(15, new C2265Vu(6, interfaceC0139Bi0)));
    }

    @Override // defpackage.C5855lk1
    public final G03 v() {
        throw new IllegalStateException("Cannot apply the global snapshot directly. Call Snapshot.advanceGlobalSnapshot".toString());
    }
}
