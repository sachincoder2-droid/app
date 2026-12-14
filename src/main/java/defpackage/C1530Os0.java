package defpackage;

import java.io.IOException;

/* JADX INFO: renamed from: Os0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1530Os0 extends AbstractC2064Tv2 {
    public final /* synthetic */ int e;
    public final /* synthetic */ C2466Xs0 f;
    public final /* synthetic */ int g;
    public final /* synthetic */ int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1530Os0(String str, C2466Xs0 c2466Xs0, int i, int i2, int i3) {
        super(str, true);
        this.e = i3;
        this.f = c2466Xs0;
        this.g = i;
        this.h = i2;
    }

    @Override // defpackage.AbstractC2064Tv2
    public final long a() {
        switch (this.e) {
            case 0:
                int i = this.g;
                int i2 = this.h;
                C2466Xs0 c2466Xs0 = this.f;
                c2466Xs0.getClass();
                try {
                    c2466Xs0.m0.w(i, i2, true);
                } catch (IOException e) {
                    c2466Xs0.c(2, 2, e);
                    return -1L;
                }
                break;
            default:
                C2466Xs0 c2466Xs1 = this.f;
                try {
                    c2466Xs1.m0.y(this.g, this.h);
                } catch (IOException e2) {
                    c2466Xs1.c(2, 2, e2);
                    return -1L;
                }
                break;
        }
        return -1L;
    }
}
