package defpackage;

/* JADX INFO: renamed from: oQ1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6570oQ1 implements InterfaceC4137fK2 {
    public final int O;
    public long P;
    public long Q;
    public final Object R;

    public C6570oQ1(InterfaceC4405gK2 interfaceC4405gK2, int i, long j) {
        this.R = interfaceC4405gK2;
        this.O = i;
        this.P = ((long) (interfaceC4405gK2.s() + interfaceC4405gK2.j())) * 1000000;
        this.Q = j * 1000000;
    }

    @Override // defpackage.InterfaceC4137fK2
    public boolean a() {
        return true;
    }

    @Override // defpackage.InterfaceC4137fK2
    public long b(AbstractC0430Ed abstractC0430Ed, AbstractC0430Ed abstractC0430Ed2, AbstractC0430Ed abstractC0430Ed3) {
        return Long.MAX_VALUE;
    }

    public long c(long j) {
        long j2 = j + this.Q;
        if (j2 <= 0) {
            return 0L;
        }
        long j3 = this.P;
        long j4 = j2 / j3;
        return (this.O == 1 || j4 % ((long) 2) == 0) ? j2 - (j4 * j3) : ((j4 + 1) * j3) - j2;
    }

    public AbstractC0430Ed d(long j, AbstractC0430Ed abstractC0430Ed, AbstractC0430Ed abstractC0430Ed2, AbstractC0430Ed abstractC0430Ed3) {
        long j2 = this.Q;
        long j3 = j + j2;
        long j4 = this.P;
        return j3 > j4 ? ((InterfaceC4405gK2) this.R).r(j4 - j2, abstractC0430Ed, abstractC0430Ed3, abstractC0430Ed2) : abstractC0430Ed2;
    }

    @Override // defpackage.InterfaceC4137fK2
    public AbstractC0430Ed r(long j, AbstractC0430Ed abstractC0430Ed, AbstractC0430Ed abstractC0430Ed2, AbstractC0430Ed abstractC0430Ed3) {
        return ((InterfaceC4405gK2) this.R).r(c(j), abstractC0430Ed, abstractC0430Ed2, d(j, abstractC0430Ed, abstractC0430Ed3, abstractC0430Ed2));
    }

    @Override // defpackage.InterfaceC4137fK2
    public AbstractC0430Ed t(long j, AbstractC0430Ed abstractC0430Ed, AbstractC0430Ed abstractC0430Ed2, AbstractC0430Ed abstractC0430Ed3) {
        return ((InterfaceC4405gK2) this.R).t(c(j), abstractC0430Ed, abstractC0430Ed2, d(j, abstractC0430Ed, abstractC0430Ed3, abstractC0430Ed2));
    }

    public C6570oQ1(int i) {
        this.O = i;
        this.R = new byte[i * 2];
    }
}
