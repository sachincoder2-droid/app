package defpackage;

import java.util.concurrent.ExecutorService;

/* JADX INFO: renamed from: q90, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7036q90 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ ExecutorService Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7036q90(ExecutorService executorService, int i) {
        super(1);
        this.P = i;
        this.Q = executorService;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                return new C6768p90(this.Q, 0);
            case 1:
                return new C6768p90(this.Q, 1);
            default:
                return new C6768p90(this.Q, 2);
        }
    }
}
