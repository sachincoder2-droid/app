package defpackage;

import android.content.Context;
import android.view.VelocityTracker;
import com.google.crypto.tink.shaded.protobuf.Reader;

/* JADX INFO: renamed from: a00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2707a00 {
    public final Context a;
    public final LS1 b;
    public final C2485Xx c;
    public final C2485Xx d;
    public VelocityTracker e;
    public float f;
    public int g;
    public int h;
    public int i;
    public final int[] j;

    public C2707a00(Context context, LS1 ls1) {
        C2485Xx c2485Xx = new C2485Xx();
        C2485Xx c2485Xx2 = new C2485Xx();
        this.g = -1;
        this.h = -1;
        this.i = -1;
        this.j = new int[]{Reader.READ_DONE, 0};
        this.a = context;
        this.b = ls1;
        this.c = c2485Xx;
        this.d = c2485Xx2;
    }
}
