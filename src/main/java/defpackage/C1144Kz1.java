package defpackage;

/* JADX INFO: renamed from: Kz1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1144Kz1 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C5434kA1 Q;
    public final /* synthetic */ String R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1144Kz1(C5434kA1 c5434kA1, String str, int i) {
        super(0);
        this.P = i;
        this.Q = c5434kA1;
        this.R = str;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                break;
            case 1:
                break;
        }
        return Boolean.valueOf(this.Q.l.contains(this.R));
    }
}
