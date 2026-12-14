package defpackage;

import java.util.concurrent.ExecutorService;

/* JADX INFO: renamed from: p90, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6768p90 implements InterfaceC7258r00 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ExecutorService b;

    public /* synthetic */ C6768p90(ExecutorService executorService, int i) {
        this.a = i;
        this.b = executorService;
    }

    @Override // defpackage.InterfaceC7258r00
    public final void a() {
        switch (this.a) {
            case 0:
                this.b.shutdown();
                break;
            case 1:
                this.b.shutdown();
                break;
            default:
                this.b.shutdown();
                break;
        }
    }
}
