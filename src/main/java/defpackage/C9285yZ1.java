package defpackage;

/* JADX INFO: renamed from: yZ1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9285yZ1 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ String P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ long S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ C6606oZ1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9285yZ1(String str, long j, long j2, long j3, boolean z, C6606oZ1 c6606oZ1) {
        super(1);
        this.P = str;
        this.Q = j;
        this.R = j2;
        this.S = j3;
        this.T = z;
        this.U = c6606oZ1;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        long jLongValue = ((Number) obj).longValue();
        EnumC7142qZ1 enumC7142qZ1 = EnumC7142qZ1.TASK;
        C6606oZ1 c6606oZ1 = this.U;
        int i = c6606oZ1 != null ? c6606oZ1.a : -1;
        int i2 = c6606oZ1 != null ? c6606oZ1.b : -1;
        return new C7409rZ1(jLongValue, enumC7142qZ1, this.P, this.Q, this.R, this.S, this.T, i, i2, 24512);
    }
}
