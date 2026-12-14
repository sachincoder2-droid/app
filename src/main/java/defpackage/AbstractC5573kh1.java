package defpackage;

import java.io.Closeable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: kh1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5573kh1 implements Closeable, InterfaceC6021mN0 {
    public static final RA0 S = new RA0("MobileVisionBase", "");
    public final AtomicBoolean O = new AtomicBoolean(false);
    public final Mb3 P;
    public final LS1 Q;
    public final Executor R;

    public AbstractC5573kh1(Mb3 mb3, Executor executor) {
        this.P = mb3;
        LS1 ls1 = new LS1(9);
        this.Q = ls1;
        this.R = executor;
        mb3.b.incrementAndGet();
        C8795wi3 c8795wi3A = mb3.a(executor, J03.a, (C1563Pa1) ls1.O);
        C6536oI c6536oI = C6536oI.n0;
        c8795wi3A.getClass();
        c8795wi3A.b(AbstractC2376Wv2.a, c6536oI);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, defpackage.InterfaceC2033To
    @InterfaceC2675Zs1(EnumC3077bN0.ON_DESTROY)
    public synchronized void close() {
        if (this.O.getAndSet(true)) {
            return;
        }
        this.Q.d();
        Mb3 mb3 = this.P;
        Executor executor = this.R;
        if (mb3.b.get() <= 0) {
            throw new IllegalStateException();
        }
        mb3.a.m(new RunnableC2218Vi0(25, mb3, new C2272Vv2()), executor);
    }
}
