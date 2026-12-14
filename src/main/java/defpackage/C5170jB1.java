package defpackage;

import java.util.HashSet;
import java.util.List;

/* JADX INFO: renamed from: jB1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5170jB1 {
    public final String a;
    public final String b;
    public final EnumC5192jH c;
    public final long d;
    public final long e;
    public final HashSet f;
    public final StringBuilder g = new StringBuilder();
    public volatile long h;
    public final HashSet i;

    public C5170jB1(String str, String str2, EnumC5192jH enumC5192jH, List list, long j, long j2) {
        this.a = str;
        this.b = str2;
        this.c = enumC5192jH;
        this.d = j;
        this.e = j2;
        this.f = new HashSet(list);
        this.i = new HashSet(list);
    }

    public final synchronized void a(String str, EnumC5996mH enumC5996mH, long j) {
        if (this.f.remove(str)) {
            if (enumC5996mH != EnumC5996mH.O || this.f.isEmpty()) {
                if (this.h == 0) {
                    this.h = j + 6000;
                }
            }
        }
    }
}
