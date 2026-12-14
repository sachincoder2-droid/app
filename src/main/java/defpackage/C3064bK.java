package defpackage;

import androidx.security.crypto.MasterKey;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: bK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3064bK {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final long f;
    public final long g;
    public final String h;
    public final String i;
    public final String j;
    public final String k;
    public final List l;
    public final List m;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C3064bK(long j, long j2, String str, String str2, String str3) {
        Q50 q50 = Q50.O;
        this(str, str2, str3, "web", "index.html", j, j2, "", "", "", "", q50, q50);
    }

    public static C3064bK a(C3064bK c3064bK, String str, String str2, String str3, long j, String str4, String str5, String str6, String str7, List list, ArrayList arrayList, int i) {
        String str8 = c3064bK.a;
        String str9 = (i & 2) != 0 ? c3064bK.b : str;
        String str10 = c3064bK.c;
        String str11 = (i & 8) != 0 ? c3064bK.d : str2;
        String str12 = (i & 16) != 0 ? c3064bK.e : str3;
        long j2 = c3064bK.f;
        long j3 = (i & 64) != 0 ? c3064bK.g : j;
        String str13 = (i & 128) != 0 ? c3064bK.h : str4;
        String str14 = (i & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? c3064bK.i : str5;
        String str15 = (i & 512) != 0 ? c3064bK.j : str6;
        String str16 = (i & 1024) != 0 ? c3064bK.k : str7;
        List list2 = (i & 2048) != 0 ? c3064bK.l : list;
        List list3 = (i & 4096) != 0 ? c3064bK.m : arrayList;
        c3064bK.getClass();
        return new C3064bK(str8, str9, str10, str11, str12, j2, j3, str13, str14, str15, str16, list2, list3);
    }

    public final String b() {
        return this.a;
    }

    public final boolean c() {
        return AbstractC2894ag3.b(this.d, "web");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3064bK)) {
            return false;
        }
        C3064bK c3064bK = (C3064bK) obj;
        return AbstractC2894ag3.b(this.a, c3064bK.a) && AbstractC2894ag3.b(this.b, c3064bK.b) && AbstractC2894ag3.b(this.c, c3064bK.c) && AbstractC2894ag3.b(this.d, c3064bK.d) && AbstractC2894ag3.b(this.e, c3064bK.e) && this.f == c3064bK.f && this.g == c3064bK.g && AbstractC2894ag3.b(this.h, c3064bK.h) && AbstractC2894ag3.b(this.i, c3064bK.i) && AbstractC2894ag3.b(this.j, c3064bK.j) && AbstractC2894ag3.b(this.k, c3064bK.k) && AbstractC2894ag3.b(this.l, c3064bK.l) && AbstractC2894ag3.b(this.m, c3064bK.m);
    }

    public final int hashCode() {
        return this.m.hashCode() + AbstractC9355yo2.e(this.l, AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(PU1.b(this.g, PU1.b(this.f, AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), this.c, 31), this.d, 31), this.e, 31), 31), 31), this.h, 31), this.i, 31), this.j, 31), this.k, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CodeProject(slug=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", brief=");
        sb.append(this.c);
        sb.append(", kind=");
        sb.append(this.d);
        sb.append(", entry=");
        sb.append(this.e);
        sb.append(", createdAt=");
        sb.append(this.f);
        sb.append(", updatedAt=");
        sb.append(this.g);
        sb.append(", githubRepo=");
        sb.append(this.h);
        sb.append(", githubUrl=");
        sb.append(this.i);
        sb.append(", siteName=");
        sb.append(this.j);
        sb.append(", siteUrl=");
        sb.append(this.k);
        sb.append(", revisions=");
        sb.append(this.l);
        sb.append(", feedback=");
        return AbstractC3708dj.m(sb, this.m, ")");
    }

    public C3064bK(String str, String str2, String str3, String str4, String str5, long j, long j2, String str6, String str7, String str8, String str9, List list, List list2) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = j;
        this.g = j2;
        this.h = str6;
        this.i = str7;
        this.j = str8;
        this.k = str9;
        this.l = list;
        this.m = list2;
    }
}
