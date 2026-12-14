package defpackage;

import java.util.Arrays;

/* JADX INFO: renamed from: ti3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7991ti3 {
    public final AbstractC9415z23 a;

    public /* synthetic */ C7991ti3(C1563Pa1 c1563Pa1) {
        this.a = (AbstractC9415z23) c1563Pa1.P;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C7991ti3) {
            return I73.c(this.a, ((C7991ti3) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }
}
