package defpackage;

/* JADX INFO: renamed from: eA2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3829eA2 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C4365gA2 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3829eA2(C4365gA2 c4365gA2, int i) {
        super(0);
        this.P = i;
        this.Q = c4365gA2;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                return Boolean.valueOf(this.Q.a() > 0.0f);
            default:
                C4365gA2 c4365gA2 = this.Q;
                return Boolean.valueOf(c4365gA2.a.h() < c4365gA2.b.h());
        }
    }
}
