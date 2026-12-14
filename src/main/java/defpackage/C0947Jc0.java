package defpackage;

import java.io.File;
import java.util.List;

/* JADX INFO: renamed from: Jc0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0947Jc0 {
    public final File a;
    public final List b;

    public C0947Jc0(File file, List list) {
        this.a = file;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0947Jc0)) {
            return false;
        }
        C0947Jc0 c0947Jc0 = (C0947Jc0) obj;
        return AbstractC2894ag3.b(this.a, c0947Jc0.a) && AbstractC2894ag3.b(this.b, c0947Jc0.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "FilePathComponents(root=" + this.a + ", segments=" + this.b + ')';
    }
}
