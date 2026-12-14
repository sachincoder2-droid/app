package defpackage;

/* JADX INFO: renamed from: mt0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6158mt0 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ C7230qt0 P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ C4696hQ1 R;
    public final /* synthetic */ long S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6158mt0(C7230qt0 c7230qt0, int i, C4696hQ1 c4696hQ1, long j, String str, String str2) {
        super(1);
        this.P = c7230qt0;
        this.Q = i;
        this.R = c4696hQ1;
        this.S = j;
        this.T = str;
        this.U = str2;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        byte[] bArr = (byte[]) obj;
        if (this.P.X.get() == this.Q && !this.P.Z) {
            C4696hQ1 c4696hQ1 = this.R;
            if (!c4696hQ1.O) {
                c4696hQ1.O = true;
                C7230qt0 c7230qt0 = this.P;
                InterfaceC0139Bi0 interfaceC0139Bi0 = c7230qt0.R;
                String name = c7230qt0.P.getName();
                long jLongValue = ((Number) this.P.T.a()).longValue() - this.S;
                int length = this.T.length();
                StringBuilder sbM = AbstractC0094Ax.m("VOICE ", name, " first-audio ms=", jLongValue);
                sbM.append(" chars=");
                sbM.append(length);
                interfaceC0139Bi0.k(sbM.toString());
                this.P.V.k(this.U);
            }
            this.P.Q.k(bArr);
        }
        return UG2.a;
    }
}
