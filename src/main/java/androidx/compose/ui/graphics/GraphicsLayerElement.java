package androidx.compose.ui.graphics;

import defpackage.AbstractC0472En1;
import defpackage.AbstractC1258Mc0;
import defpackage.AbstractC2894ag3;
import defpackage.AbstractC2902ai1;
import defpackage.AbstractC2951au1;
import defpackage.AbstractC3707di3;
import defpackage.AbstractC4776hi1;
import defpackage.AbstractC7055qD2;
import defpackage.BE2;
import defpackage.C0733Ha2;
import defpackage.C8006tm1;
import defpackage.C8427vM;
import defpackage.E92;
import defpackage.NS1;
import defpackage.PU1;
import defpackage.S03;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/graphics/GraphicsLayerElement;", "Lhi1;", "LHa2;", "ui_release"}, k = 1, mv = {1, 8, 0})
final /* data */ class GraphicsLayerElement extends AbstractC4776hi1 {
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;
    public final float i;
    public final float j;
    public final float k;
    public final long l;
    public final E92 m;
    public final boolean n;
    public final NS1 o;
    public final long p;
    public final long q;
    public final int r;

    public GraphicsLayerElement(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, long j, E92 e92, boolean z, NS1 ns1, long j2, long j3, int i) {
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
        this.f = f5;
        this.g = f6;
        this.h = f7;
        this.i = f8;
        this.j = f9;
        this.k = f10;
        this.l = j;
        this.m = e92;
        this.n = z;
        this.o = ns1;
        this.p = j2;
        this.q = j3;
        this.r = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GraphicsLayerElement)) {
            return false;
        }
        GraphicsLayerElement graphicsLayerElement = (GraphicsLayerElement) obj;
        return Float.compare(this.b, graphicsLayerElement.b) == 0 && Float.compare(this.c, graphicsLayerElement.c) == 0 && Float.compare(this.d, graphicsLayerElement.d) == 0 && Float.compare(this.e, graphicsLayerElement.e) == 0 && Float.compare(this.f, graphicsLayerElement.f) == 0 && Float.compare(this.g, graphicsLayerElement.g) == 0 && Float.compare(this.h, graphicsLayerElement.h) == 0 && Float.compare(this.i, graphicsLayerElement.i) == 0 && Float.compare(this.j, graphicsLayerElement.j) == 0 && Float.compare(this.k, graphicsLayerElement.k) == 0 && BE2.a(this.l, graphicsLayerElement.l) && AbstractC2894ag3.b(this.m, graphicsLayerElement.m) && this.n == graphicsLayerElement.n && AbstractC2894ag3.b(this.o, graphicsLayerElement.o) && C8427vM.c(this.p, graphicsLayerElement.p) && C8427vM.c(this.q, graphicsLayerElement.q) && AbstractC3707di3.c(this.r, graphicsLayerElement.r);
    }

    public final int hashCode() {
        int iG = AbstractC1258Mc0.g(this.k, AbstractC1258Mc0.g(this.j, AbstractC1258Mc0.g(this.i, AbstractC1258Mc0.g(this.h, AbstractC1258Mc0.g(this.g, AbstractC1258Mc0.g(this.f, AbstractC1258Mc0.g(this.e, AbstractC1258Mc0.g(this.d, AbstractC1258Mc0.g(this.c, Float.hashCode(this.b) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31);
        int i = BE2.c;
        int i2 = AbstractC7055qD2.i((this.m.hashCode() + PU1.b(this.l, iG, 31)) * 31, 31, this.n);
        NS1 ns1 = this.o;
        int iHashCode = (i2 + (ns1 == null ? 0 : ns1.hashCode())) * 31;
        int i3 = C8427vM.i;
        return Integer.hashCode(this.r) + PU1.b(this.q, PU1.b(this.p, iHashCode, 31), 31);
    }

    @Override // defpackage.AbstractC4776hi1
    public final AbstractC2902ai1 m() {
        C0733Ha2 c0733Ha2 = new C0733Ha2();
        c0733Ha2.b0 = this.b;
        c0733Ha2.c0 = this.c;
        c0733Ha2.d0 = this.d;
        c0733Ha2.e0 = this.e;
        c0733Ha2.f0 = this.f;
        c0733Ha2.g0 = this.g;
        c0733Ha2.h0 = this.h;
        c0733Ha2.i0 = this.i;
        c0733Ha2.j0 = this.j;
        c0733Ha2.k0 = this.k;
        c0733Ha2.l0 = this.l;
        c0733Ha2.m0 = this.m;
        c0733Ha2.n0 = this.n;
        c0733Ha2.o0 = this.o;
        c0733Ha2.p0 = this.p;
        c0733Ha2.q0 = this.q;
        c0733Ha2.r0 = this.r;
        c0733Ha2.s0 = new C8006tm1(c0733Ha2, 28);
        return c0733Ha2;
    }

    @Override // defpackage.AbstractC4776hi1
    public final void n(AbstractC2902ai1 abstractC2902ai1) {
        C0733Ha2 c0733Ha2 = (C0733Ha2) abstractC2902ai1;
        c0733Ha2.b0 = this.b;
        c0733Ha2.c0 = this.c;
        c0733Ha2.d0 = this.d;
        c0733Ha2.e0 = this.e;
        c0733Ha2.f0 = this.f;
        c0733Ha2.g0 = this.g;
        c0733Ha2.h0 = this.h;
        c0733Ha2.i0 = this.i;
        c0733Ha2.j0 = this.j;
        c0733Ha2.k0 = this.k;
        c0733Ha2.l0 = this.l;
        c0733Ha2.m0 = this.m;
        c0733Ha2.n0 = this.n;
        c0733Ha2.o0 = this.o;
        c0733Ha2.p0 = this.p;
        c0733Ha2.q0 = this.q;
        c0733Ha2.r0 = this.r;
        AbstractC0472En1 abstractC0472En1 = S03.f(c0733Ha2, 2).b0;
        if (abstractC0472En1 != null) {
            abstractC0472En1.v1(c0733Ha2.s0, true);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GraphicsLayerElement(scaleX=");
        sb.append(this.b);
        sb.append(", scaleY=");
        sb.append(this.c);
        sb.append(", alpha=");
        sb.append(this.d);
        sb.append(", translationX=");
        sb.append(this.e);
        sb.append(", translationY=");
        sb.append(this.f);
        sb.append(", shadowElevation=");
        sb.append(this.g);
        sb.append(", rotationX=");
        sb.append(this.h);
        sb.append(", rotationY=");
        sb.append(this.i);
        sb.append(", rotationZ=");
        sb.append(this.j);
        sb.append(", cameraDistance=");
        sb.append(this.k);
        sb.append(", transformOrigin=");
        sb.append((Object) BE2.d(this.l));
        sb.append(", shape=");
        sb.append(this.m);
        sb.append(", clip=");
        sb.append(this.n);
        sb.append(", renderEffect=");
        sb.append(this.o);
        sb.append(", ambientShadowColor=");
        AbstractC2951au1.h(this.p, ", spotShadowColor=", sb);
        sb.append((Object) C8427vM.i(this.q));
        sb.append(", compositingStrategy=");
        sb.append((Object) ("CompositingStrategy(value=" + this.r + ')'));
        sb.append(')');
        return sb.toString();
    }
}
