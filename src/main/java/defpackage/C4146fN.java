package defpackage;

/* JADX INFO: renamed from: fN, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4146fN implements InterfaceC4988iW1 {
    public static final C4146fN b = new C4146fN(0);
    public static final C4146fN c = new C4146fN(1);
    public final /* synthetic */ int a;

    public /* synthetic */ C4146fN(int i) {
        this.a = i;
    }

    @Override // defpackage.InterfaceC4988iW1
    public final OV1 a(C7639sQ c7639sQ) {
        switch (this.a) {
            case 0:
                c7639sQ.b0(-290975286);
                OV1 ov1 = AbstractC6136mn2.a;
                c7639sQ.r(false);
                return ov1;
            default:
                c7639sQ.b0(-1629816343);
                OV1 ov2 = ((double) Qh3.m(C8427vM.b)) > 0.5d ? AbstractC5254jW1.b : AbstractC5254jW1.c;
                c7639sQ.r(false);
                return ov2;
        }
    }

    @Override // defpackage.InterfaceC4988iW1
    public final long b(C7639sQ c7639sQ) {
        switch (this.a) {
            case 0:
                c7639sQ.b0(-1844533201);
                long j = ((C8427vM) c7639sQ.l(RS.a)).a;
                c7639sQ.r(false);
                return j;
            default:
                c7639sQ.b0(2042140174);
                long j2 = C8427vM.b;
                Qh3.m(j2);
                c7639sQ.r(false);
                return j2;
        }
    }
}
