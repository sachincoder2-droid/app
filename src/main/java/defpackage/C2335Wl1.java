package defpackage;

import android.os.Bundle;

/* JADX INFO: renamed from: Wl1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2335Wl1 implements Comparable {
    public final AbstractC2439Xl1 O;
    public final Bundle P;
    public final boolean Q;
    public final int R;
    public final boolean S;

    public C2335Wl1(AbstractC2439Xl1 abstractC2439Xl1, Bundle bundle, boolean z, int i, boolean z2) {
        this.O = abstractC2439Xl1;
        this.P = bundle;
        this.Q = z;
        this.R = i;
        this.S = z2;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(C2335Wl1 c2335Wl1) {
        boolean z = c2335Wl1.Q;
        boolean z2 = this.Q;
        if (z2 && !z) {
            return 1;
        }
        if (!z2 && z) {
            return -1;
        }
        int i = this.R - c2335Wl1.R;
        if (i > 0) {
            return 1;
        }
        if (i < 0) {
            return -1;
        }
        Bundle bundle = c2335Wl1.P;
        Bundle bundle2 = this.P;
        if (bundle2 != null && bundle == null) {
            return 1;
        }
        if (bundle2 == null && bundle != null) {
            return -1;
        }
        if (bundle2 != null) {
            int size = bundle2.size() - bundle.size();
            if (size > 0) {
                return 1;
            }
            if (size < 0) {
                return -1;
            }
        }
        boolean z3 = c2335Wl1.S;
        boolean z4 = this.S;
        if (!z4 || z3) {
            return (z4 || !z3) ? 0 : -1;
        }
        return 1;
    }
}
