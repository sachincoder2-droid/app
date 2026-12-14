package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: Gk1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0668Gk1 implements InterfaceC2077Tz, XP2 {
    public final C2181Uz O;
    public final Object P;
    public final /* synthetic */ C0772Hk1 Q;

    public C0668Gk1(C0772Hk1 c0772Hk1, C2181Uz c2181Uz, Object obj) {
        this.Q = c0772Hk1;
        this.O = c2181Uz;
        this.P = obj;
    }

    @Override // defpackage.InterfaceC2077Tz
    public final C2659Zo1 D(Throwable th) {
        return this.O.D(th);
    }

    @Override // defpackage.InterfaceC2077Tz
    public final void J(Object obj) {
        this.O.J(obj);
    }

    @Override // defpackage.XP2
    public final void a(B22 b22, int i) {
        this.O.a(b22, i);
    }

    @Override // defpackage.InterfaceC2077Tz
    public final boolean c() {
        return this.O.c();
    }

    @Override // defpackage.InterfaceC2077Tz
    public final void f(QU qu) {
        this.O.f(qu);
    }

    @Override // defpackage.InterfaceC4174fU
    public final PU h() {
        return this.O.S;
    }

    @Override // defpackage.InterfaceC4174fU
    public final void l(Object obj) {
        this.O.l(obj);
    }

    @Override // defpackage.InterfaceC2077Tz
    public final boolean o(Throwable th) {
        return this.O.o(th);
    }

    @Override // defpackage.InterfaceC2077Tz
    public final C2659Zo1 t(Object obj, InterfaceC0139Bi0 interfaceC0139Bi0) {
        C0772Hk1 c0772Hk1 = this.Q;
        C0564Fk1 c0564Fk1 = new C0564Fk1(c0772Hk1, this, 1);
        C2659Zo1 c2659Zo1H = this.O.H((UG2) obj, c0564Fk1);
        if (c2659Zo1H != null) {
            C0772Hk1.h.set(c0772Hk1, this.P);
        }
        return c2659Zo1H;
    }

    @Override // defpackage.InterfaceC2077Tz
    public final void v(Object obj, InterfaceC0139Bi0 interfaceC0139Bi0) {
        UG2 ug2 = UG2.a;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C0772Hk1.h;
        Object obj2 = this.P;
        C0772Hk1 c0772Hk1 = this.Q;
        atomicReferenceFieldUpdater.set(c0772Hk1, obj2);
        this.O.v(ug2, new C0564Fk1(c0772Hk1, this, 0));
    }
}
