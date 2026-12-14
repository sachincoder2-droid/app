package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class B8 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P = 0;
    public final /* synthetic */ long Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ Object S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B8(long j, long j2, String str) {
        super(1);
        C7324rE0 c7324rE0 = EnumC7142qZ1.P;
        this.S = str;
        this.Q = j;
        this.R = j2;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                return new C7409rZ1(((Number) obj).longValue(), EnumC7142qZ1.WAKEUP, AbstractC5868ln2.s0((String) this.S).toString(), this.Q, 0L, this.R, false, 0, 0, 131024);
            default:
                ((C1750Qv0) this.S).d.k("MEMSEARCH query embed landed late waited_ms=" + this.Q + " more_ms=" + Rg3.m(this.R));
                return UG2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B8(C1750Qv0 c1750Qv0, long j, long j2) {
        super(1);
        this.S = c1750Qv0;
        this.Q = j;
        this.R = j2;
    }
}
