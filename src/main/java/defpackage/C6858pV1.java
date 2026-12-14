package defpackage;

/* JADX INFO: renamed from: pV1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C6858pV1 extends AbstractC2706a0 {
    public int Q;
    public int R;
    public final /* synthetic */ C7126qV1 S;

    public C6858pV1(C7126qV1 c7126qV1) {
        this.S = c7126qV1;
        this.Q = c7126qV1.d();
        this.R = c7126qV1.Q;
    }

    @Override // defpackage.AbstractC2706a0
    public final void a() {
        int i = this.Q;
        if (i == 0) {
            this.O = 3;
            return;
        }
        C7126qV1 c7126qV1 = this.S;
        Object[] objArr = c7126qV1.O;
        int i2 = this.R;
        this.P = objArr[i2];
        this.O = 1;
        this.R = (i2 + 1) % c7126qV1.P;
        this.Q = i - 1;
    }
}
