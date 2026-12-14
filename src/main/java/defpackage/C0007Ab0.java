package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: Ab0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0007Ab0 {
    public final List a;
    public final boolean b;

    public C0007Ab0(ArrayList arrayList, boolean z) {
        this.a = arrayList;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0007Ab0)) {
            return false;
        }
        C0007Ab0 c0007Ab0 = (C0007Ab0) obj;
        return AbstractC2894ag3.b(this.a, c0007Ab0.a) && this.b == c0007Ab0.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Decoded(people=" + this.a + ", healed=" + this.b + ")";
    }
}
