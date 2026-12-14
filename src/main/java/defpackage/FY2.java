package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class FY2 {
    public final C9307ye a;
    public final C7958tc0 b;

    public /* synthetic */ FY2(C9307ye c9307ye, C7958tc0 c7958tc0) {
        this.a = c9307ye;
        this.b = c7958tc0;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof FY2)) {
            FY2 fy2 = (FY2) obj;
            if (I73.c(this.a, fy2.a) && I73.c(this.b, fy2.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        RA0 ra0 = new RA0(this);
        ra0.k(this.a, "key");
        ra0.k(this.b, "feature");
        return ra0.toString();
    }
}
