package defpackage;

import java.util.Arrays;

/* JADX INFO: renamed from: q53, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7019q53 {
    public final Uf3 a;
    public final Boolean b;
    public final C7991ti3 c;
    public final AbstractC9415z23 d;
    public final AbstractC9415z23 e;

    public /* synthetic */ C7019q53(C8890x5 c8890x5) {
        this.a = (Uf3) c8890x5.b;
        this.b = (Boolean) c8890x5.c;
        this.c = (C7991ti3) c8890x5.d;
        this.d = (AbstractC9415z23) c8890x5.e;
        this.e = (AbstractC9415z23) c8890x5.f;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C7019q53)) {
            return false;
        }
        C7019q53 c7019q53 = (C7019q53) obj;
        return I73.c(this.a, c7019q53.a) && I73.c(null, null) && I73.c(this.b, c7019q53.b) && I73.c(null, null) && I73.c(this.c, c7019q53.c) && I73.c(this.d, c7019q53.d) && I73.c(this.e, c7019q53.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, null, this.b, null, this.c, this.d, this.e});
    }
}
