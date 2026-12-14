package defpackage;

import java.util.List;

/* JADX INFO: renamed from: Ab1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0008Ab1 extends R03 {
    public final List b;

    public C0008Ab1(List list) {
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0008Ab1) && AbstractC2894ag3.b(this.b, ((C0008Ab1) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return AbstractC3708dj.m(new StringBuilder("Like(characteristics="), this.b, ")");
    }
}
