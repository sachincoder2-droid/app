package defpackage;

/* JADX INFO: renamed from: Pz1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1663Pz1 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P = 0;
    public final /* synthetic */ String Q;
    public final /* synthetic */ C5434kA1 R;
    public final /* synthetic */ EnumC0323Dc0 S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1663Pz1(String str, EnumC0323Dc0 enumC0323Dc0, C5434kA1 c5434kA1, String str2) {
        super(2);
        this.Q = str;
        this.S = enumC0323Dc0;
        this.R = c5434kA1;
        this.T = str2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                LA1 la1 = (LA1) obj;
                long jLongValue = ((Number) obj2).longValue();
                EnumC0323Dc0 enumC0323Dc0 = this.S;
                C1559Oz1 c1559Oz1 = new C1559Oz1(enumC0323Dc0, this.T, 0);
                String str = this.Q;
                la1.b(jLongValue, c1559Oz1, str);
                return new C5911ly1(enumC0323Dc0 == EnumC0323Dc0.S ? null : C5434kA1.a(this.R, la1, str, jLongValue), Boolean.TRUE);
            default:
                LA1 la2 = (LA1) obj;
                long jLongValue2 = ((Number) obj2).longValue();
                C1559Oz1 c1559Oz2 = new C1559Oz1(this.S, this.T, 1);
                String str2 = this.Q;
                la2.b(jLongValue2, c1559Oz2, str2);
                return new C5911ly1(C5434kA1.a(this.R, la2, str2, jLongValue2), Boolean.TRUE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1663Pz1(String str, C5434kA1 c5434kA1, EnumC0323Dc0 enumC0323Dc0, String str2) {
        super(2);
        this.Q = str;
        this.R = c5434kA1;
        this.S = enumC0323Dc0;
        this.T = str2;
    }
}
