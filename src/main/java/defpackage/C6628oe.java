package defpackage;

import android.text.SegmentFinder;

/* JADX INFO: renamed from: oe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6628oe extends SegmentFinder {
    public final /* synthetic */ C22 a;

    public C6628oe(C22 c22) {
        this.a = c22;
    }

    public final int nextEndBoundary(int i) {
        return this.a.f(i);
    }

    public final int nextStartBoundary(int i) {
        return this.a.h(i);
    }

    public final int previousEndBoundary(int i) {
        return this.a.i(i);
    }

    public final int previousStartBoundary(int i) {
        return this.a.d(i);
    }
}
