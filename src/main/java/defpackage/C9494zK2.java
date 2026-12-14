package defpackage;

import java.io.File;

/* JADX INFO: renamed from: zK2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9494zK2 implements AK2 {
    public final File a;

    public C9494zK2(File file) {
        this.a = file;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C9494zK2) && AbstractC2894ag3.b(this.a, ((C9494zK2) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Ok(file=" + this.a + ")";
    }
}
