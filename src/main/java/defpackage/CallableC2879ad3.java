package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: renamed from: ad3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CallableC2879ad3 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ C3933ea2 b;

    public /* synthetic */ CallableC2879ad3(C3933ea2 c3933ea2, int i) {
        this.a = i;
        this.b = c3933ea2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.a) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.b.a();
    }
}
