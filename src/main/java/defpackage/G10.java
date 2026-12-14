package defpackage;

import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class G10 extends I10 {
    public final File a;

    public G10(File file) {
        this.a = file;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof G10) && AbstractC2894ag3.b(this.a, ((G10) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Ready(apk=" + this.a + ")";
    }
}
