package defpackage;

import java.util.List;

/* JADX INFO: renamed from: uz2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8327uz2 extends T93 {
    public final List a;
    public final EnumC7256qz2 b;

    public C8327uz2(List list, EnumC7256qz2 enumC7256qz2) {
        this.a = list;
        this.b = enumC7256qz2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8327uz2)) {
            return false;
        }
        C8327uz2 c8327uz2 = (C8327uz2) obj;
        return AbstractC2894ag3.b(this.a, c8327uz2.a) && this.b == c8327uz2.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Running(pids=" + this.a + ", port=" + this.b + ")";
    }
}
