package defpackage;

import java.util.ArrayList;
import java.util.Comparator;

/* JADX INFO: renamed from: l32, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5668l32 {
    public final long a;
    public final long b;
    public final InterfaceC7876tI0 c;
    public final boolean d;
    public final R22 e;
    public final Comparator f;
    public final C1911Sj1 g;
    public final ArrayList h;
    public int i;
    public int j;
    public int k;

    public C5668l32(long j, long j2, InterfaceC7876tI0 interfaceC7876tI0, boolean z, R22 r22, G30 g30) {
        this.a = j;
        this.b = j2;
        this.c = interfaceC7876tI0;
        this.d = z;
        this.e = r22;
        this.f = g30;
        int i = AbstractC6037mR0.a;
        this.g = new C1911Sj1(6);
        this.h = new ArrayList();
        this.i = -1;
        this.j = -1;
        this.k = -1;
    }

    public final int a(int i, int i2, int i3) {
        if (i != -1) {
            return i;
        }
        int iC = AbstractC0094Ax.C(Lh3.e(i2, i3));
        if (iC == 0) {
            return this.k - 1;
        }
        if (iC == 1) {
            return this.k;
        }
        if (iC == 2) {
            return i;
        }
        throw new C6288nN();
    }
}
