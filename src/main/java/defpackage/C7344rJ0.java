package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: rJ0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7344rJ0 implements InterfaceC2877ad1 {
    public final C7880tJ0 a;
    public int b;
    public boolean c;
    public float d;
    public final boolean e;
    public final InterfaceC0139Bi0 f;
    public final List g;
    public final int h;
    public final int i;
    public final int j;
    public final EnumC1855Rv1 k;
    public final int l;
    public final int m;
    public final /* synthetic */ InterfaceC2877ad1 n;

    public C7344rJ0(C7880tJ0 c7880tJ0, int i, boolean z, float f, InterfaceC2877ad1 interfaceC2877ad1, boolean z2, int i2, InterfaceC0139Bi0 interfaceC0139Bi0, List list, int i3, int i4, int i5, EnumC1855Rv1 enumC1855Rv1, int i6, int i7) {
        this.a = c7880tJ0;
        this.b = i;
        this.c = z;
        this.d = f;
        this.e = z2;
        this.f = interfaceC0139Bi0;
        this.g = list;
        this.h = i3;
        this.i = i4;
        this.j = i5;
        this.k = enumC1855Rv1;
        this.l = i6;
        this.m = i7;
        this.n = interfaceC2877ad1;
    }

    @Override // defpackage.InterfaceC2877ad1
    public final int a() {
        return this.n.a();
    }

    @Override // defpackage.InterfaceC2877ad1
    public final int b() {
        return this.n.b();
    }

    @Override // defpackage.InterfaceC2877ad1
    public final Map c() {
        return this.n.c();
    }

    @Override // defpackage.InterfaceC2877ad1
    public final void d() {
        this.n.d();
    }

    @Override // defpackage.InterfaceC2877ad1
    public final InterfaceC0139Bi0 e() {
        return this.n.e();
    }
}
