package defpackage;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

/* JADX INFO: renamed from: xF1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C8937xF1 extends AbstractC5918m0 {
    @Override // defpackage.PN1
    public final int g(int i, int i2) {
        return ThreadLocalRandom.current().nextInt(i, i2);
    }

    @Override // defpackage.PN1
    public final long i(long j) {
        return ThreadLocalRandom.current().nextLong(j);
    }

    @Override // defpackage.PN1
    public final long j(long j, long j2) {
        return ThreadLocalRandom.current().nextLong(j, j2);
    }

    @Override // defpackage.AbstractC5918m0
    public final Random k() {
        return ThreadLocalRandom.current();
    }
}
