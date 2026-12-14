package defpackage;

/* JADX INFO: renamed from: Ha2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0733Ha2 extends AbstractC2902ai1 implements BI0 {
    public float b0;
    public float c0;
    public float d0;
    public float e0;
    public float f0;
    public float g0;
    public float h0;
    public float i0;
    public float j0;
    public float k0;
    public long l0;
    public E92 m0;
    public boolean n0;
    public NS1 o0;
    public long p0;
    public long q0;
    public int r0;
    public C8006tm1 s0;

    @Override // defpackage.AbstractC2902ai1
    public final boolean F0() {
        return false;
    }

    @Override // defpackage.BI0
    public final InterfaceC2877ad1 h(InterfaceC3145bd1 interfaceC3145bd1, InterfaceC2299Wc1 interfaceC2299Wc1, long j) {
        AbstractC4380gE1 abstractC4380gE1B = interfaceC2299Wc1.b(j);
        return interfaceC3145bd1.q(abstractC4380gE1B.O, abstractC4380gE1B.P, R50.O, new C5891lt1(18, abstractC4380gE1B, this));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SimpleGraphicsLayerModifier(scaleX=");
        sb.append(this.b0);
        sb.append(", scaleY=");
        sb.append(this.c0);
        sb.append(", alpha = ");
        sb.append(this.d0);
        sb.append(", translationX=");
        sb.append(this.e0);
        sb.append(", translationY=");
        sb.append(this.f0);
        sb.append(", shadowElevation=");
        sb.append(this.g0);
        sb.append(", rotationX=");
        sb.append(this.h0);
        sb.append(", rotationY=");
        sb.append(this.i0);
        sb.append(", rotationZ=");
        sb.append(this.j0);
        sb.append(", cameraDistance=");
        sb.append(this.k0);
        sb.append(", transformOrigin=");
        sb.append((Object) BE2.d(this.l0));
        sb.append(", shape=");
        sb.append(this.m0);
        sb.append(", clip=");
        sb.append(this.n0);
        sb.append(", renderEffect=");
        sb.append(this.o0);
        sb.append(", ambientShadowColor=");
        AbstractC2951au1.h(this.p0, ", spotShadowColor=", sb);
        AbstractC2951au1.h(this.q0, ", compositingStrategy=", sb);
        sb.append((Object) ("CompositingStrategy(value=" + this.r0 + ')'));
        sb.append(')');
        return sb.toString();
    }
}
