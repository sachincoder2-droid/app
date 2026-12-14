package defpackage;

import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class VP0 implements XP0 {
    public final File a;

    public VP0(File file) {
        this.a = file;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof VP0) && AbstractC2894ag3.b(this.a, ((VP0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Ok(file=" + this.a + ")";
    }
}
