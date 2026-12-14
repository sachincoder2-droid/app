package defpackage;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: nh0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C6376nh0 extends PB2 {
    public PB2 e;

    public C6376nh0(PB2 pb2) {
        this.e = pb2;
    }

    @Override // defpackage.PB2
    public final PB2 a() {
        return this.e.a();
    }

    @Override // defpackage.PB2
    public final PB2 b() {
        return this.e.b();
    }

    @Override // defpackage.PB2
    public final long c() {
        return this.e.c();
    }

    @Override // defpackage.PB2
    public final PB2 d(long j) {
        return this.e.d(j);
    }

    @Override // defpackage.PB2
    public final boolean e() {
        return this.e.e();
    }

    @Override // defpackage.PB2
    public final void f() throws InterruptedIOException {
        this.e.f();
    }

    @Override // defpackage.PB2
    public final PB2 g(long j, TimeUnit timeUnit) {
        return this.e.g(j, timeUnit);
    }

    @Override // defpackage.PB2
    public final long h() {
        return this.e.h();
    }
}
