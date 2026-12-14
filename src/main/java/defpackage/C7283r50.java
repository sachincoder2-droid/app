package defpackage;

import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: renamed from: r50, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7283r50 extends AbstractC7291r63 {
    public final /* synthetic */ AbstractC7291r63 c;
    public final /* synthetic */ ThreadPoolExecutor d;

    public C7283r50(AbstractC7291r63 abstractC7291r63, ThreadPoolExecutor threadPoolExecutor) {
        this.c = abstractC7291r63;
        this.d = threadPoolExecutor;
    }

    @Override // defpackage.AbstractC7291r63
    public final void b(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.d;
        try {
            this.c.b(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // defpackage.AbstractC7291r63
    public final void c(C6956pr2 c6956pr2) {
        ThreadPoolExecutor threadPoolExecutor = this.d;
        try {
            this.c.c(c6956pr2);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
