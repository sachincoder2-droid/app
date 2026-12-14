package defpackage;

import androidx.compose.foundation.lazy.layout.a;
import java.util.List;

/* JADX INFO: renamed from: oJ0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6541oJ0 implements WJ0 {
    public final C5469kJ0 a;
    public final UJ0 b;
    public final int c;
    public final /* synthetic */ UJ0 d;
    public final /* synthetic */ DJ0 e;
    public final /* synthetic */ boolean f = true;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ int h;
    public final /* synthetic */ int i;
    public final /* synthetic */ long j;

    public C6541oJ0(C5469kJ0 c5469kJ0, UJ0 uj0, int i, DJ0 dj0, boolean z, int i2, int i3, long j) {
        this.d = uj0;
        this.e = dj0;
        this.g = z;
        this.h = i2;
        this.i = i3;
        this.j = j;
        this.a = c5469kJ0;
        this.b = uj0;
        this.c = i;
    }

    public final C7612sJ0 a(int i, int i2, int i3, int i4, long j) {
        int iJ;
        C5469kJ0 c5469kJ0 = this.a;
        Object key = c5469kJ0.getKey(i);
        Object objB = c5469kJ0.b.b(i);
        List listB = this.b.b(i, j);
        if (C5772lS.g(j)) {
            iJ = C5772lS.k(j);
        } else {
            if (!C5772lS.f(j)) {
                throw new IllegalArgumentException("does not have fixed height".toString());
            }
            iJ = C5772lS.j(j);
        }
        int i5 = iJ;
        EnumC8144uI0 layoutDirection = this.d.P.getLayoutDirection();
        a aVar = this.e.k;
        return new C7612sJ0(i, key, this.f, i5, i4, this.g, layoutDirection, this.h, this.i, listB, this.j, objB, aVar, j, i2, i3);
    }
}
