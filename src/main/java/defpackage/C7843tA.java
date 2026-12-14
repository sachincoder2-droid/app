package defpackage;

import android.os.SystemClock;
import java.util.List;

/* JADX INFO: renamed from: tA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7843tA {
    public final int a;
    public final String b;
    public final String c;
    public volatile boolean f;
    public volatile long g;
    public volatile W90 d = new W90(SystemClock.elapsedRealtime());
    public volatile List e = Q50.O;
    public final C2544Yl2 h = U63.a(new CA());

    public C7843tA(String str, int i, String str2) {
        this.a = i;
        this.b = str;
        this.c = str2;
    }
}
