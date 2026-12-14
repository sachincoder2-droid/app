package defpackage;

import java.io.IOException;
import java.util.List;

/* JADX INFO: renamed from: Ss0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1946Ss0 extends AbstractC2064Tv2 {
    public final /* synthetic */ int e = 1;
    public final /* synthetic */ C2466Xs0 f;
    public final /* synthetic */ int g;
    public final /* synthetic */ List h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1946Ss0(String str, C2466Xs0 c2466Xs0, int i, List list) {
        super(str, true);
        this.f = c2466Xs0;
        this.g = i;
        this.h = list;
    }

    @Override // defpackage.AbstractC2064Tv2
    public final long a() {
        switch (this.e) {
            case 0:
                this.f.Z.getClass();
                try {
                    this.f.m0.y(this.g, 9);
                    synchronized (this.f) {
                        this.f.o0.remove(Integer.valueOf(this.g));
                    }
                    return -1L;
                } catch (IOException unused) {
                    return -1L;
                }
            default:
                this.f.Z.getClass();
                try {
                    this.f.m0.y(this.g, 9);
                    synchronized (this.f) {
                        this.f.o0.remove(Integer.valueOf(this.g));
                    }
                    return -1L;
                } catch (IOException unused2) {
                    return -1L;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1946Ss0(String str, C2466Xs0 c2466Xs0, int i, List list, boolean z) {
        super(str, true);
        this.f = c2466Xs0;
        this.g = i;
        this.h = list;
    }
}
