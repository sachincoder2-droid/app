package defpackage;

import java.io.IOException;

/* JADX INFO: renamed from: Rs0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1842Rs0 extends AbstractC2064Tv2 {
    public final /* synthetic */ C2466Xs0 e;
    public final /* synthetic */ int f;
    public final /* synthetic */ C0702Gt g;
    public final /* synthetic */ int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1842Rs0(String str, C2466Xs0 c2466Xs0, int i, C0702Gt c0702Gt, int i2, boolean z) {
        super(str, true);
        this.e = c2466Xs0;
        this.f = i;
        this.g = c0702Gt;
        this.h = i2;
    }

    @Override // defpackage.AbstractC2064Tv2
    public final long a() {
        try {
            Rg3 rg3 = this.e.Z;
            C0702Gt c0702Gt = this.g;
            int i = this.h;
            rg3.getClass();
            c0702Gt.r(i);
            this.e.m0.y(this.f, 9);
            synchronized (this.e) {
                this.e.o0.remove(Integer.valueOf(this.f));
            }
            return -1L;
        } catch (IOException unused) {
            return -1L;
        }
    }
}
