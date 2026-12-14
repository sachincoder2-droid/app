package defpackage;

/* JADX INFO: renamed from: ca1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3397ca1 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ boolean Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3397ca1(boolean z, int i) {
        super(0);
        this.P = i;
        this.Q = z;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                return this.Q ? "live_hunter_stt" : "live";
            case 1:
                return T03.h(Boolean.valueOf(this.Q), H53.Y);
            default:
                return T03.h(Boolean.valueOf(!this.Q), H53.Y);
        }
    }
}
