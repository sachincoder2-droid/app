package defpackage;

import java.io.File;

/* JADX INFO: renamed from: yE2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9202yE2 extends AbstractC9470zE2 {
    public final File a;

    public C9202yE2(File file) {
        this.a = file;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C9202yE2) && AbstractC2894ag3.b(this.a, ((C9202yE2) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Verified(part=" + this.a + ")";
    }
}
