package defpackage;

/* JADX INFO: renamed from: Mf2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1272Mf2 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C2893ag2 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1272Mf2(C2893ag2 c2893ag2, int i) {
        super(1);
        this.P = i;
        this.Q = c2893ag2;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                return this.Q.c(((Number) obj).intValue());
            default:
                return this.Q.c(((Number) obj).intValue());
        }
    }
}
