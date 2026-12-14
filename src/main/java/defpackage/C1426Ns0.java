package defpackage;

import java.io.IOException;

/* JADX INFO: renamed from: Ns0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1426Ns0 extends AbstractC2064Tv2 {
    public final /* synthetic */ int e;
    public final /* synthetic */ C2466Xs0 f;
    public final /* synthetic */ Object g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1426Ns0(String str, C2466Xs0 c2466Xs0, Object obj, int i) {
        super(str, true);
        this.e = i;
        this.f = c2466Xs0;
        this.g = obj;
    }

    @Override // defpackage.AbstractC2064Tv2
    public final long a() {
        switch (this.e) {
            case 0:
                this.f.P.a((E52) ((C5766lQ1) this.g).O);
                break;
            default:
                try {
                    this.f.P.b((C4016et0) this.g);
                } catch (IOException e) {
                    ZE1 ze1 = ZE1.a;
                    ZE1 ze2 = ZE1.a;
                    String str = "Http2Connection.Listener failure for " + this.f.R;
                    ze2.getClass();
                    ZE1.i(4, str, e);
                    try {
                        ((C4016et0) this.g).c(2, e);
                    } catch (IOException unused) {
                    }
                }
                break;
        }
        return -1L;
    }
}
