package defpackage;

import java.io.IOException;

/* JADX INFO: renamed from: pO1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C6830pO1 extends AbstractC2064Tv2 {
    public final /* synthetic */ int e = 0;
    public final /* synthetic */ C7098qO1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6830pO1(C7098qO1 c7098qO1, String str) {
        super(str, true);
        this.f = c7098qO1;
    }

    @Override // defpackage.AbstractC2064Tv2
    public final long a() {
        switch (this.e) {
            case 0:
                C7098qO1 c7098qO1 = this.f;
                try {
                    return c7098qO1.k() ? 0L : -1L;
                } catch (IOException e) {
                    c7098qO1.d(e, null);
                }
                break;
            default:
                this.f.a();
                return -1L;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6830pO1(C7098qO1 c7098qO1) {
        super(NK.h(new StringBuilder(), c7098qO1.l, " writer"), true);
        this.f = c7098qO1;
    }
}
