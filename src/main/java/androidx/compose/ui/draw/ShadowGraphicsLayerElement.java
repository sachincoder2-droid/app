package androidx.compose.ui.draw;

import defpackage.AbstractC0472En1;
import defpackage.AbstractC2894ag3;
import defpackage.AbstractC2902ai1;
import defpackage.AbstractC2951au1;
import defpackage.AbstractC4776hi1;
import defpackage.AbstractC7055qD2;
import defpackage.C1210Lq;
import defpackage.C8006tm1;
import defpackage.C8427vM;
import defpackage.E92;
import defpackage.K10;
import defpackage.PU1;
import defpackage.S03;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/draw/ShadowGraphicsLayerElement;", "Lhi1;", "LLq;", "ui_release"}, k = 1, mv = {1, 8, 0})
public final /* data */ class ShadowGraphicsLayerElement extends AbstractC4776hi1 {
    public final float b;
    public final E92 c;
    public final boolean d;
    public final long e;
    public final long f;

    public ShadowGraphicsLayerElement(float f, E92 e92, boolean z, long j, long j2) {
        this.b = f;
        this.c = e92;
        this.d = z;
        this.e = j;
        this.f = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShadowGraphicsLayerElement)) {
            return false;
        }
        ShadowGraphicsLayerElement shadowGraphicsLayerElement = (ShadowGraphicsLayerElement) obj;
        return K10.a(this.b, shadowGraphicsLayerElement.b) && AbstractC2894ag3.b(this.c, shadowGraphicsLayerElement.c) && this.d == shadowGraphicsLayerElement.d && C8427vM.c(this.e, shadowGraphicsLayerElement.e) && C8427vM.c(this.f, shadowGraphicsLayerElement.f);
    }

    public final int hashCode() {
        int i = AbstractC7055qD2.i((this.c.hashCode() + (Float.hashCode(this.b) * 31)) * 31, 31, this.d);
        int i2 = C8427vM.i;
        return Long.hashCode(this.f) + PU1.b(this.e, i, 31);
    }

    @Override // defpackage.AbstractC4776hi1
    public final AbstractC2902ai1 m() {
        return new C1210Lq(new C8006tm1(this, 26));
    }

    @Override // defpackage.AbstractC4776hi1
    public final void n(AbstractC2902ai1 abstractC2902ai1) {
        C1210Lq c1210Lq = (C1210Lq) abstractC2902ai1;
        c1210Lq.b0 = new C8006tm1(this, 26);
        AbstractC0472En1 abstractC0472En1 = S03.f(c1210Lq, 2).b0;
        if (abstractC0472En1 != null) {
            abstractC0472En1.v1(c1210Lq.b0, true);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShadowGraphicsLayerElement(elevation=");
        sb.append((Object) K10.b(this.b));
        sb.append(", shape=");
        sb.append(this.c);
        sb.append(", clip=");
        sb.append(this.d);
        sb.append(", ambientColor=");
        AbstractC2951au1.h(this.e, ", spotColor=", sb);
        sb.append((Object) C8427vM.i(this.f));
        sb.append(')');
        return sb.toString();
    }
}
