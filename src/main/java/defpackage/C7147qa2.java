package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: qa2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7147qa2 {
    public final long a;
    public final int b;
    public final C6879pa2 c;
    public final List d;
    public final List e;
    public final List f;
    public final List g;
    public final C7414ra2 h;
    public final boolean i;
    public final List j;

    public C7147qa2(long j, int i, C6879pa2 c6879pa2, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, C7414ra2 c7414ra2, boolean z, List list) {
        this.a = j;
        this.b = i;
        this.c = c6879pa2;
        this.d = arrayList;
        this.e = arrayList2;
        this.f = arrayList3;
        this.g = arrayList4;
        this.h = c7414ra2;
        this.i = z;
        this.j = list;
    }

    public final long a() {
        return ((long) this.d.size()) * ((long) 16);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7147qa2)) {
            return false;
        }
        C7147qa2 c7147qa2 = (C7147qa2) obj;
        return this.a == c7147qa2.a && this.b == c7147qa2.b && AbstractC2894ag3.b(this.c, c7147qa2.c) && AbstractC2894ag3.b(this.d, c7147qa2.d) && AbstractC2894ag3.b(this.e, c7147qa2.e) && AbstractC2894ag3.b(this.f, c7147qa2.f) && AbstractC2894ag3.b(this.g, c7147qa2.g) && AbstractC2894ag3.b(this.h, c7147qa2.h) && this.i == c7147qa2.i && AbstractC2894ag3.b(this.j, c7147qa2.j);
    }

    public final int hashCode() {
        return this.j.hashCode() + AbstractC7055qD2.i((this.h.hashCode() + AbstractC9355yo2.e(this.g, AbstractC9355yo2.e(this.f, AbstractC9355yo2.e(this.e, AbstractC9355yo2.e(this.d, (this.c.hashCode() + AbstractC0707Gu0.q(this.b, Long.hashCode(this.a) * 31, 31)) * 31, 31), 31), 31), 31)) * 31, 31, this.i);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShotAnim(id=");
        sb.append(this.a);
        sb.append(", seat=");
        sb.append(this.b);
        sb.append(", shot=");
        sb.append(this.c);
        sb.append(", frames=");
        sb.append(this.d);
        sb.append(", alive=");
        sb.append(this.e);
        sb.append(", pocketed=");
        sb.append(this.f);
        sb.append(", pocketStep=");
        sb.append(this.g);
        sb.append(", report=");
        sb.append(this.h);
        sb.append(", byMaya=");
        sb.append(this.i);
        sb.append(", hits=");
        return AbstractC3708dj.m(sb, this.j, ")");
    }
}
