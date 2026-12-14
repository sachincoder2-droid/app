package defpackage;

import java.util.List;

/* JADX INFO: renamed from: mz2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6184mz2 extends O93 {
    public final List a;

    public C6184mz2(List list) {
        this.a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6184mz2) && AbstractC2894ag3.b(this.a, ((C6184mz2) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC3708dj.m(new StringBuilder("Running(pids="), this.a, ")");
    }
}
