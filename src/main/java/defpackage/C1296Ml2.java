package defpackage;

/* JADX INFO: renamed from: Ml2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1296Ml2 implements InterfaceC4137fK2 {
    public final InterfaceC4137fK2 O;
    public final long P;

    public C1296Ml2(InterfaceC4137fK2 interfaceC4137fK2, long j) {
        this.O = interfaceC4137fK2;
        this.P = j;
    }

    @Override // defpackage.InterfaceC4137fK2
    public final boolean a() {
        return this.O.a();
    }

    @Override // defpackage.InterfaceC4137fK2
    public final long b(AbstractC0430Ed abstractC0430Ed, AbstractC0430Ed abstractC0430Ed2, AbstractC0430Ed abstractC0430Ed3) {
        return this.O.b(abstractC0430Ed, abstractC0430Ed2, abstractC0430Ed3) + this.P;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1296Ml2)) {
            return false;
        }
        C1296Ml2 c1296Ml2 = (C1296Ml2) obj;
        return c1296Ml2.P == this.P && AbstractC2894ag3.b(c1296Ml2.O, this.O);
    }

    public final int hashCode() {
        return Long.hashCode(this.P) + (this.O.hashCode() * 31);
    }

    @Override // defpackage.InterfaceC4137fK2
    public final AbstractC0430Ed r(long j, AbstractC0430Ed abstractC0430Ed, AbstractC0430Ed abstractC0430Ed2, AbstractC0430Ed abstractC0430Ed3) {
        long j2 = this.P;
        return j < j2 ? abstractC0430Ed3 : this.O.r(j - j2, abstractC0430Ed, abstractC0430Ed2, abstractC0430Ed3);
    }

    @Override // defpackage.InterfaceC4137fK2
    public final AbstractC0430Ed t(long j, AbstractC0430Ed abstractC0430Ed, AbstractC0430Ed abstractC0430Ed2, AbstractC0430Ed abstractC0430Ed3) {
        long j2 = this.P;
        return j < j2 ? abstractC0430Ed : this.O.t(j - j2, abstractC0430Ed, abstractC0430Ed2, abstractC0430Ed3);
    }
}
