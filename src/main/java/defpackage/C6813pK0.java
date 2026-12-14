package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.List;

/* JADX INFO: renamed from: pK0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6813pK0 implements WJ0 {
    public final C6277nK0 a;
    public final UJ0 b;
    public final long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ UJ0 e;
    public final /* synthetic */ int f;
    public final /* synthetic */ int g;
    public final /* synthetic */ W8 h;
    public final /* synthetic */ C1309Mp i;
    public final /* synthetic */ boolean j;
    public final /* synthetic */ int k;
    public final /* synthetic */ int l;
    public final /* synthetic */ long m;
    public final /* synthetic */ C9224yK0 n;

    public C6813pK0(long j, boolean z, C6277nK0 c6277nK0, UJ0 uj0, int i, int i2, W8 w8, C1309Mp c1309Mp, boolean z2, int i3, int i4, long j2, C9224yK0 c9224yK0) {
        this.d = z;
        this.e = uj0;
        this.f = i;
        this.g = i2;
        this.h = w8;
        this.i = c1309Mp;
        this.j = z2;
        this.k = i3;
        this.l = i4;
        this.m = j2;
        this.n = c9224yK0;
        this.a = c6277nK0;
        this.b = uj0;
        this.c = AbstractC5848li3.b(z ? C5772lS.i(j) : Integer.MAX_VALUE, z ? Reader.READ_DONE : C5772lS.h(j), 5);
    }

    public final C7616sK0 a(int i, long j) {
        C6277nK0 c6277nK0 = this.a;
        Object key = c6277nK0.getKey(i);
        Object objB = c6277nK0.b.b(i);
        List listB = this.b.b(i, j);
        int i2 = i == this.f + (-1) ? 0 : this.g;
        return new C7616sK0(i, listB, this.d, this.h, this.i, this.e.P.getLayoutDirection(), this.j, this.k, this.l, i2, this.m, key, objB, this.n.n, j);
    }
}
