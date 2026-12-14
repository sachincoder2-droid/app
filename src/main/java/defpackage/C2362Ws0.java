package defpackage;

import java.io.IOException;

/* JADX INFO: renamed from: Ws0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2362Ws0 extends AbstractC2064Tv2 {
    public final /* synthetic */ C2466Xs0 e;
    public final /* synthetic */ int f;
    public final /* synthetic */ long g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2362Ws0(String str, C2466Xs0 c2466Xs0, int i, long j) {
        super(str, true);
        this.e = c2466Xs0;
        this.f = i;
        this.g = j;
    }

    @Override // defpackage.AbstractC2064Tv2
    public final long a() {
        C2466Xs0 c2466Xs0 = this.e;
        try {
            c2466Xs0.m0.C(this.f, this.g);
            return -1L;
        } catch (IOException e) {
            c2466Xs0.d(e);
            return -1L;
        }
    }
}
