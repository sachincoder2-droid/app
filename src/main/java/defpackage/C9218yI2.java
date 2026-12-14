package defpackage;

/* JADX INFO: renamed from: yI2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9218yI2 implements NU {
    public final C9218yI2 O;
    public final PW P;

    public C9218yI2(C9218yI2 c9218yI2, PW pw) {
        this.O = c9218yI2;
        this.P = pw;
    }

    @Override // defpackage.PU
    public final Object C(Object obj, InterfaceC0555Fi0 interfaceC0555Fi0) {
        return interfaceC0555Fi0.j(obj, this);
    }

    @Override // defpackage.PU
    public final PU H(PU pu) {
        return AbstractC1743Qt1.b(this, pu);
    }

    @Override // defpackage.PU
    public final NU N(OU ou) {
        return UN1.b(this, ou);
    }

    public final void a(InterfaceC6324nW interfaceC6324nW) {
        if (this.P == interfaceC6324nW) {
            throw new IllegalStateException("Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.".toString());
        }
        C9218yI2 c9218yI2 = this.O;
        if (c9218yI2 != null) {
            c9218yI2.a(interfaceC6324nW);
        }
    }

    @Override // defpackage.PU
    public final PU f0(OU ou) {
        return UN1.c(this, ou);
    }

    @Override // defpackage.NU
    public final OU getKey() {
        return C7191qj1.h0;
    }
}
